package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultiTalkAvatarLayout;

/* loaded from: classes12.dex */
public final class b2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ g3 f287312d;

    public b2(g3 g3Var) {
        this.f287312d = g3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            MultiTalkAvatarLayout multiTalkAvatarLayoutD = this.f287312d.d();
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            multiTalkAvatarLayoutD.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkAvatarLayout", "selectUser: ".concat(strS), null);
            l83.p pVar = (l83.p) multiTalkAvatarLayoutD.f141554d.get(strS);
            if (pVar != null) {
                l83.p pVar2 = pVar.f296661i != multiTalkAvatarLayoutD.f141558h ? pVar : null;
                if (pVar2 != null) {
                    multiTalkAvatarLayoutD.b(pVar2);
                }
            }
        }
    }
}
