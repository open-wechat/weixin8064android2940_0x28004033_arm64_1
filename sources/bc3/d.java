package bc3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.sj4;

/* loaded from: classes9.dex */
public final class d implements k0 {

    /* renamed from: d */
    public final /* synthetic */ g f14159d;

    public d(g gVar) {
        this.f14159d = gVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        j9 j9Var = (j9) obj;
        sj4 sj4Var = new sj4();
        sj4Var.set(4, j9Var.f99561e);
        sj4Var.set(3, Boolean.valueOf(j9Var.f99557a));
        ra raVar = j9Var.f99559c;
        if (raVar == null || (str = raVar.field_tips_uuid) == null) {
            str = "";
        }
        sj4Var.set(5, str);
        String str2 = "[newLifeMentionEntranceObserver] reddot, uuid:" + sj4Var.getString(5) + " result: " + j9Var;
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.NewLife.NewLifeRedDotCtrlInfoFSC", str2, null);
        ft4.f fVarDa = this.f14159d.f372752d.da();
        if (fVarDa != null) {
            fVarDa.v(new g60.i(sj4Var, false, null, "RedDotNotifier." + j9Var.f99561e, 6, null));
        }
    }
}
