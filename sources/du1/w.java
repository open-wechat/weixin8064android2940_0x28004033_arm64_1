package du1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.yc4;
import wq4.zc4;

/* loaded from: classes2.dex */
public class w extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216155d;

    /* renamed from: e */
    public u0 f216156e;

    /* renamed from: f */
    public final String f216157f;

    /* renamed from: g */
    public final int f216158g;

    public w(String str, int i16) {
        this.f216157f = str;
        if (!x8.K0(str) && str.equals(String.valueOf(17))) {
            this.f216157f = "com.tencent.xin.emoticon.tusiji";
        }
        this.f216158g = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yc4();
        lVar.f66575b = new zc4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/modemotionpack";
        lVar.f66577d = 413;
        lVar.f66578e = 212;
        lVar.f66579f = 1000000212;
        this.f216155d = lVar.a();
        m2.j("MicroMsg.emoji.NetSceneModEmotionPack", "NetSceneModEmotionPack: %s, %s", str, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216156e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216155d;
        yc4 yc4Var = (yc4) oVar.f66620a.f66594a;
        yc4Var.f415104d = this.f216157f;
        yc4Var.f415105e = this.f216158g;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 413;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        int i19 = this.f216158g;
        if (i17 == 0 && i18 == 0) {
            if (i19 == 1) {
                g0.INSTANCE.idkeyStat(165L, 2L, 1L, false);
            } else {
                g0.INSTANCE.idkeyStat(165L, 4L, 1L, false);
            }
            this.f216156e.onSceneEnd(i17, i18, str, this);
            return;
        }
        this.f216156e.onSceneEnd(i17, i18, str, this);
        if (i19 == 1) {
            g0.INSTANCE.idkeyStat(165L, 3L, 1L, false);
            m2.j("MicroMsg.emoji.NetSceneModEmotionPack", "del tukiz failed  ", null);
        } else {
            g0.INSTANCE.idkeyStat(165L, 5L, 1L, false);
            m2.j("MicroMsg.emoji.NetSceneModEmotionPack", "del emoji failed md5:%s", this.f216157f);
        }
    }
}
