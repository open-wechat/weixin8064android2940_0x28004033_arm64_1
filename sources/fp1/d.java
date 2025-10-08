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
import rg0.j1;
import wq4.st;
import wq4.tt;

/* loaded from: classes10.dex */
public class d extends c {

    /* renamed from: m */
    public final o f232565m;

    /* renamed from: n */
    public tt f232566n;

    /* renamed from: o */
    public u0 f232567o;

    /* renamed from: p */
    public final boolean f232568p;

    public d(boolean z16) {
        l lVar = new l();
        lVar.f66574a = new st();
        lVar.f66575b = new tt();
        lVar.f66577d = 1323;
        lVar.f66576c = "/cgi-bin/mmpay-bin/getrewardqrcode";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        o oVarA = lVar.a();
        this.f232565m = oVarA;
        ((st) oVarA.f66620a.f66594a).f410151d = z16;
        this.f232568p = z16;
    }

    @Override // fp1.c
    public void L(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneQrRewardGetCode", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        tt ttVar = (tt) ((o) v0Var).f66621b.f66604a;
        this.f232566n = ttVar;
        m2.j("MicroMsg.NetSceneQrRewardGetCode", "retcode: %s, retmsg: %s", Integer.valueOf(ttVar.f411017d), this.f232566n.f411018e);
        boolean z16 = this.f232563h;
        if (!z16 && this.f232566n.f411017d != 0) {
            this.f232564i = true;
        }
        if (!z16 && !this.f232564i) {
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_PHOTO_WIDTH_INT_SYNC, Integer.valueOf(this.f232566n.f411030t));
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_ICON_WIDTH_INT_SYNC, Integer.valueOf(this.f232566n.f411023m));
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_DESC_STRING_SYNC, this.f232566n.f411024n);
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_WORD_STRING_SYNC, this.f232566n.f411022i);
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_MAX_AMT_INT_SYNC, Integer.valueOf(this.f232566n.f411029s));
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_BOTTOM_STR_STRING_SYNC, this.f232566n.f411028r);
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_BOTTOM_URL_STRING_SYNC, this.f232566n.f411027q);
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_LAST_PHOTO_URL_STRING_SYNC, this.f232566n.f411020g);
            if (!x8.K0(this.f232566n.f411033w)) {
                j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_LAST_PHOTO_URL_V2_STRING_SYNC, this.f232566n.f411033w);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f232566n.f411026p.iterator();
            while (it.hasNext()) {
                arrayList.add("" + ((Integer) it.next()).intValue());
            }
            j1.u().d().x(y2.USERINFO_WALLET_QR_REWARD_AMT_LIST_STRING_SYNC, x8.c1(arrayList, ","));
            g0.INSTANCE.idkeyStat(724L, 2L, 1L, false);
        } else if (z16) {
            g0.INSTANCE.idkeyStat(724L, 4L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(724L, 3L, 1L, false);
        }
        u0 u0Var = this.f232567o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f232567o = u0Var;
        return dispatch(sVar, this.f232565m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1323;
    }
}
