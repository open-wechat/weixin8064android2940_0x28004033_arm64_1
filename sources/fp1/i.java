package fp1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.yu;
import wq4.zu;

/* loaded from: classes10.dex */
public class i extends c {

    /* renamed from: m */
    public final o f232579m;

    /* renamed from: n */
    public zu f232580n;

    /* renamed from: o */
    public u0 f232581o;

    public i(LinkedList linkedList, String str, boolean z16, boolean z17) {
        l lVar = new l();
        lVar.f66574a = new yu();
        lVar.f66575b = new zu();
        lVar.f66577d = 1562;
        lVar.f66576c = "/cgi-bin/mmpay-bin/setrewardqrcode";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f232579m = oVarA;
        yu yuVar = (yu) oVarA.f66620a.f66594a;
        yuVar.f415532d = linkedList;
        yuVar.f415533e = str;
        yuVar.f415534f = z16;
        yuVar.f415535g = z17;
        m2.j("MicroMsg.NetSceneQrRewardSetCode", "desc: %s, flag: %s, default: %s", str, Boolean.valueOf(z16), Boolean.valueOf(z17));
    }

    @Override // fp1.c
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQrRewardSetCode", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        zu zuVar = (zu) ((o) v0Var).f66621b.f66604a;
        this.f232580n = zuVar;
        m2.j("MicroMsg.NetSceneQrRewardSetCode", "retcode: %s, retmsg: %s", Integer.valueOf(zuVar.f416384d), this.f232580n.f416385e);
        boolean z16 = this.f232563h;
        if (!z16 && this.f232580n.f416384d != 0) {
            this.f232564i = true;
        }
        if (!z16 && !this.f232564i) {
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_PHOTO_WIDTH_INT_SYNC, Integer.valueOf(this.f232580n.f416391n));
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_ICON_WIDTH_INT_SYNC, Integer.valueOf(this.f232580n.f416388h));
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_DESC_STRING_SYNC, this.f232580n.f416390m);
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_LAST_PHOTO_URL_STRING_SYNC, this.f232580n.f416386f);
            if (!x8.K0(this.f232580n.f416392o)) {
                j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_LAST_PHOTO_URL_V2_STRING_SYNC, this.f232580n.f416392o);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f232580n.f416389i.iterator();
            while (it.hasNext()) {
                arrayList.add("" + ((Integer) it.next()).intValue());
            }
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_AMT_LIST_STRING_SYNC, x8.c1(arrayList, ","));
            g0.INSTANCE.idkeyStat(724L, 5L, 1L, false);
        } else if (z16) {
            g0.INSTANCE.idkeyStat(724L, 7L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(724L, 6L, 1L, false);
        }
        u0 u0Var = this.f232581o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f232581o = u0Var;
        return dispatch(sVar, this.f232579m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1562;
    }
}
