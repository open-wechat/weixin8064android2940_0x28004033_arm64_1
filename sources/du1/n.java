package du1;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import java.io.IOException;
import wq4.a53;
import wq4.b53;
import wq4.nh5;
import yy0.j1;

/* loaded from: classes4.dex */
public class n extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216112d;

    /* renamed from: e */
    public u0 f216113e;

    /* renamed from: f */
    public final int f216114f;

    /* renamed from: g */
    public final int f216115g;

    /* renamed from: h */
    public byte[] f216116h;

    /* renamed from: i */
    public final int f216117i;

    /* renamed from: m */
    public final String f216118m;

    /* renamed from: n */
    public final int f216119n;

    public n(int i16, int i17, int i18, String str, int i19, byte[] bArr) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new a53();
        lVar.f66575b = new b53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmgetdesigneremojilist";
        lVar.f66577d = c61.h.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216112d = lVar.a();
        this.f216114f = i16;
        this.f216115g = i17;
        this.f216117i = i18;
        this.f216118m = str;
        this.f216116h = bArr;
        this.f216119n = i19;
    }

    public b53 K() {
        com.tencent.mm.modelbase.o oVar = this.f216112d;
        if (oVar == null) {
            return null;
        }
        return (b53) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216113e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216112d;
        a53 a53Var = (a53) oVar.f66620a.f66594a;
        byte[] bArr = this.f216116h;
        if (bArr != null) {
            a53Var.f394446f = j1.a(bArr);
        } else {
            a53Var.f394446f = new nh5();
        }
        nh5 nh5Var = a53Var.f394446f;
        if (nh5Var != null) {
            nh5Var.toString();
        }
        a53Var.f394445e = this.f216115g;
        a53Var.f394444d = this.f216114f;
        a53Var.f394447g = this.f216117i;
        a53Var.f394448h = this.f216118m;
        a53Var.f394449i = this.f216119n;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return c61.h.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        byte[] bArr2;
        int i19;
        uu4.r rVar;
        if (((i17 == 0 && i18 == 0) || (i17 == 4 && (i18 == 2 || i18 == 3))) && (((bArr2 = this.f216116h) == null || bArr2.length <= 0) && this.f216114f != 3 && (i19 = this.f216115g) != 0)) {
            r4 r4VarDa = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da();
            synchronized (r4VarDa.f183736a) {
                rVar = r4VarDa.f183745j;
            }
            String str2 = i19 + "";
            b53 b53VarK = K();
            rVar.getClass();
            if (x8.K0(str2) || b53VarK == null) {
                m2.s("MicroMsg.emoji.EmotionDesignerInfo", "saveDesignerEmojiListResponseByUIN failed. designerID or response is null.", null);
            } else {
                try {
                    uu4.q qVar = new uu4.q();
                    qVar.field_designerIDAndType = str2 + 2;
                    qVar.field_content = b53VarK.toByteArray();
                    if (rVar.f376148d.d("EmotionDesignerInfo", "designerIDAndType", qVar.convertTo()) > 0) {
                        m2.j("MicroMsg.emoji.EmotionDesignerInfo", "savePersonalDesignerResponseByUIN success. designerID:%s", str2);
                    } else {
                        m2.j("MicroMsg.emoji.EmotionDesignerInfo", "savePersonalDesignerResponseByUIN failed. designerID:%s", str2);
                    }
                } catch (IOException e16) {
                    m2.e("MicroMsg.emoji.EmotionDesignerInfo", "saveDesignerSimpleInfoResponseByID exception:%s", c4.c(e16));
                }
            }
        }
        nh5 nh5Var = ((b53) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a).f395315e;
        if (nh5Var != null) {
            this.f216116h = j1.d(nh5Var);
        }
        this.f216113e.onSceneEnd(i17, i18, str, this);
    }
}
