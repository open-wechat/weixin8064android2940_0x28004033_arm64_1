package bc3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import qp4.m1;
import wq4.dk4;
import wq4.nk2;
import wq4.sj4;

/* loaded from: classes9.dex */
public final class a implements k0 {

    /* renamed from: d */
    public final /* synthetic */ g f14156d;

    public a(g gVar) {
        this.f14156d = gVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        f0 f0Var;
        nk2 nk2Var;
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo;
        FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo2;
        j9 j9Var = (j9) obj;
        ra raVar = j9Var.f99559c;
        g gVar = this.f14156d;
        if (raVar != null) {
            sj4 sj4Var = new sj4();
            sj4Var.set(3, Boolean.valueOf(j9Var.f99557a));
            sj4Var.set(4, j9Var.f99561e);
            ra raVar2 = j9Var.f99559c;
            if (raVar2 == null || (str = raVar2.field_tips_uuid) == null) {
                str = "";
            }
            sj4Var.set(5, str);
            dk4 dk4Var = new dk4();
            dk4Var.set(0, Long.valueOf((raVar2 == null || (finderTipsShowEntranceExtInfo2 = raVar2.field_tipsShowEntranceExtInfo) == null) ? 0L : finderTipsShowEntranceExtInfo2.getLong(0)));
            dk4Var.set(1, (raVar2 == null || (finderTipsShowEntranceExtInfo = raVar2.field_tipsShowEntranceExtInfo) == null) ? null : finderTipsShowEntranceExtInfo.getByteString(6));
            StringBuilder sb6 = new StringBuilder("[newLifeEntrance] reddot, uuid:");
            sb6.append(sj4Var.getString(5));
            sb6.append(" result: ");
            sb6.append(j9Var);
            sb6.append(" updateTime:");
            sb6.append(m1.e(((raVar2 == null || (nk2Var = raVar2.N) == null) ? 0 : nk2Var.getInteger(5)) * 1000));
            String string = sb6.toString();
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.NewLife.NewLifeRedDotCtrlInfoFSC", string, null);
            ft4.f fVarDa = gVar.f372752d.da();
            if (fVarDa != null) {
                fVarDa.v(new g60.i(sj4Var, raVar.V0(false) == 4, dk4Var, "RedDotNotifier.Entrance"));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var != null) {
                return;
            }
        }
        int i17 = uk.b.f373543a;
        m2.j("MicroMsg.NewLife.NewLifeRedDotCtrlInfoFSC", "[newLifeEntrance] reddot ctrl change to null", null);
        ft4.f fVarDa2 = gVar.f372752d.da();
        if (fVarDa2 != null) {
            fVarDa2.v(new g60.i(null, false, null, "ctrlInfo is null", 7, null));
        }
    }
}
