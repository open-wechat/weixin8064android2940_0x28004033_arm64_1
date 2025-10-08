package um3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.sdk.platformtools.k2;

/* loaded from: classes10.dex */
public final class u implements com.tencent.mm.pluginsdk.ui.span.r {

    /* renamed from: a */
    public final /* synthetic */ RtosWatchLoginUI f374382a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.h0 f374383b;

    public u(RtosWatchLoginUI rtosWatchLoginUI, kotlin.jvm.internal.h0 h0Var) {
        this.f374382a = rtosWatchLoginUI;
        this.f374383b = h0Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.r
    public void a(View view, int i16, com.tencent.mm.pluginsdk.ui.span.s obj) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(obj, "obj");
        Object[] objArr = {k2.d(), this.f374383b.f292782d};
        RtosWatchLoginUI rtosWatchLoginUI = this.f374382a;
        c01.b.c(rtosWatchLoginUI, rtosWatchLoginUI.getString(R.string.l3e, objArr), 0, true);
    }
}
