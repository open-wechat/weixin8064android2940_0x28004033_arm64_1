package m44;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import xp4.l3;

/* loaded from: classes4.dex */
public abstract class m1 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public long f302533d;

    public m1(int i16, l3 l3Var) {
        super(i16, l3Var);
        this.f302533d = -1L;
    }

    public abstract void a(View view);

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/model/TeenModeAvoidDuplicatedPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        long j16 = this.f302533d;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 > 1000) {
            super.onClick(view);
            a(view);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AvoidDuplicatedPressableSpan", "hy: too often click", null);
            setIsPressed(false);
        }
        this.f302533d = SystemClock.elapsedRealtime();
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/model/TeenModeAvoidDuplicatedPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
