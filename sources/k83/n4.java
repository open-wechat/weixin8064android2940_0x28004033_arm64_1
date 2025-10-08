package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;

/* loaded from: classes13.dex */
public class n4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f287528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a5 f287529e;

    public n4(a5 a5Var, boolean z16) {
        this.f287529e = a5Var;
        this.f287528d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a5 a5Var = this.f287529e;
        MultiTalkControlIconLayout multiTalkControlIconLayout = a5Var.f287308z;
        boolean z16 = this.f287528d;
        multiTalkControlIconLayout.setChecked(!z16);
        com.tencent.mm.plugin.multitalk.model.j jVar = a5Var.f287292g;
        jVar.getClass();
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        j jVarG = jVar.g(strS);
        if (jVarG != null) {
            if (!(jVarG.f287450d != null)) {
                jVarG = null;
            }
            if (jVarG != null) {
                jVarG.n(z16 ? 0 : 8);
            }
        }
    }
}
