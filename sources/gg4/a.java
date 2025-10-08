package gg4;

import com.tencent.mm.minigame.download.mmdownloader.d;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.wallet_core.model.d1;
import wq4.lv4;
import wq4.mv4;

/* loaded from: classes4.dex */
public class a extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f246887d;

    /* renamed from: e, reason: collision with root package name */
    public final o f246888e;

    /* renamed from: f, reason: collision with root package name */
    public String f246889f;

    /* renamed from: g, reason: collision with root package name */
    public String f246890g;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i16) {
        l lVar = new l();
        lVar.f66574a = new lv4();
        lVar.f66575b = new mv4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payugenprepay";
        lVar.f66577d = d.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f246888e = oVarA;
        lv4 lv4Var = (lv4) oVarA.f66620a.f66594a;
        lv4Var.f404442d = str;
        lv4Var.f404445g = str4;
        lv4Var.f404443e = str3;
        lv4Var.f404446h = str5;
        lv4Var.f404447i = str2;
        lv4Var.f404444f = str6;
        lv4Var.f404448m = str7;
        lv4Var.f404449n = str8;
        lv4Var.f404450o = i16;
        String.format("appid:%s,packageExt:%s,nonceStr:%s,paySignature:%s,signtype:%s,timeStamp:%s,url:%s,bizUsername:%s,", str, str4, str3, str5, str2, str6, str7, str8);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f246887d = u0Var;
        return dispatch(sVar, this.f246888e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return d.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        mv4 mv4Var = (mv4) ((o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            this.f246889f = mv4Var.f405200d;
            this.f246890g = mv4Var.f405201e;
        }
        this.f246887d.onSceneEnd(i17, i18, mv4Var.f405203g, this);
    }
}
