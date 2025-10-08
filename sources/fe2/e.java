package fe2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.eb;
import com.tencent.mm.plugin.finder.live.plugin.kb;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import wq4.ay1;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f228072e;

    public e(l5 l5Var, long j16) {
        this.f228071d = l5Var;
        this.f228072e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zS1;
        ay1 ay1VarC3;
        kb kbVar;
        oz ozVar;
        l5 l5Var = this.f228071d;
        td2.c cVar = l5Var.f389183c;
        ViewGroup viewGroup = (cVar == null || (ozVar = (oz) cVar.getPlugin(oz.class)) == null) ? null : ozVar.f3734d;
        td2.c cVar2 = l5Var.f389183c;
        if (cVar2 == null || (kbVar = (kb) cVar2.getPlugin(kb.class)) == null) {
            zS1 = false;
        } else {
            eb ebVar = eb.f106492d;
            ay1 ay1VarC32 = ((zd2.g0) l5Var.c(zd2.g0.class)).C3();
            zS1 = kb.s1(kbVar, ebVar, 1, ay1VarC32 != null ? ay1VarC32.getString(7) : null, false, 0L, viewGroup, 24, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "checkLiveCharge show promoteInfo delay:" + this.f228072e + ", result:" + zS1 + '!', null);
        if (!zS1 || (ay1VarC3 = ((zd2.g0) l5Var.c(zd2.g0.class)).C3()) == null) {
            return;
        }
        ay1VarC3.set(7, "");
    }
}
