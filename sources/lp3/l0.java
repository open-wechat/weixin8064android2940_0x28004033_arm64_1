package lp3;

import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import xp4.l3;

/* loaded from: classes4.dex */
public abstract class l0 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public long f299126d;

    public l0(int i16, l3 l3Var) {
        super(i16, l3Var);
        this.f299126d = -1L;
    }

    public abstract void a(View view);

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/model/SettingsAvoidDuplicatedPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        long j16 = this.f299126d;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 > 1000) {
            super.onClick(widget);
            a(widget);
        } else {
            m2.s("MicroMsg.SettingsAvoidDuplicatedPressableSpan", "hy: too often click", null);
            setIsPressed(false);
        }
        this.f299126d = SystemClock.elapsedRealtime();
        ie0.a.h(this, "com/tencent/mm/plugin/setting/model/SettingsAvoidDuplicatedPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
