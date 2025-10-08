package gz2;

import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.pluginsdk.ui.span.x0;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oq4.l;
import xp4.l3;

/* loaded from: classes4.dex */
public abstract class b extends x0 {

    /* renamed from: d, reason: collision with root package name */
    public long f257147d;

    public b(int i16, l3 l3Var) {
        super(i16, l3Var);
        this.f257147d = -1L;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/kidswatch/model/KidsWatchAvoidDuplicatedPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        long j16 = this.f257147d;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 > 1000) {
            super.onClick(widget);
            int i16 = KidsWatchRegGetInfoUI.f134664u;
            KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = ((iz2.h) this).f275212e;
            kidsWatchRegGetInfoUI.getClass();
            m2.j("MicroMsg.KidsWatchRegGetInfoUI", "click law link", null);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", kidsWatchRegGetInfoUI.getString(R.string.gb_, k2.d()));
            l.j(kidsWatchRegGetInfoUI, "webview", ".ui.tools.WebViewUI", intent, null);
        } else {
            m2.s("MicroMsg.AvoidDuplicatedPressableSpan", "hy: too often click", null);
            setIsPressed(false);
        }
        this.f257147d = SystemClock.elapsedRealtime();
        ie0.a.h(this, "com/tencent/mm/plugin/kidswatch/model/KidsWatchAvoidDuplicatedPressableSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
