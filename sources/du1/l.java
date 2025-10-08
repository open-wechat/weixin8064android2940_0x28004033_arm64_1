package du1;

import bv4.n0;
import com.tencent.mm.autogen.events.EmojiSyncTaskEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wxmm.v2helper;
import dl.q4;
import hu0.x1;
import wq4.ph0;
import wq4.qh0;
import wq4.tf0;
import yy0.j1;

/* loaded from: classes10.dex */
public class l extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216097d;

    /* renamed from: e */
    public u0 f216098e;

    /* renamed from: f */
    public final String f216099f;

    /* renamed from: g */
    public final String f216100g;

    /* renamed from: h */
    public final String f216101h;

    /* renamed from: i */
    public final String f216102i;

    /* renamed from: m */
    public final String f216103m;

    /* renamed from: n */
    public final int f216104n;

    /* renamed from: o */
    public final int f216105o;

    /* renamed from: p */
    public final int f216106p;

    /* renamed from: q */
    public final String f216107q;

    /* renamed from: r */
    public String f216108r;

    /* renamed from: s */
    public boolean f216109s;

    /* renamed from: t */
    public final dm.j f216110t;

    /* renamed from: u */
    public final EmojiGroupInfo f216111u;

    public l(String str, String str2, String str3, String str4, String str5, EmojiGroupInfo emojiGroupInfo, int i16, int i17, int i18, String str6) {
        this.f216108r = "";
        this.f216110t = new k(this);
        this.f216099f = str;
        this.f216100g = str3;
        this.f216101h = str2;
        this.f216102i = str4;
        this.f216103m = str5;
        this.f216111u = emojiGroupInfo;
        this.f216104n = i16;
        this.f216105o = i17;
        this.f216106p = i18;
        this.f216107q = str6;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ph0();
        lVar.f66575b = new qh0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/exchangeemotionpack";
        lVar.f66577d = v2helper.EMethodSetNgStrength;
        lVar.f66578e = 213;
        lVar.f66579f = 1000000213;
        this.f216097d = lVar.a();
    }

    public static void K(l lVar, String str, boolean z16) {
        lVar.getClass();
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.emoji.NetSceneExchangeEmotionPack", "[cpan] publicStoreEmojiDownLoadTaskEvent productId:%s success:%b", str, Boolean.valueOf(z16));
        EmojiSyncTaskEvent emojiSyncTaskEvent = new EmojiSyncTaskEvent();
        q4 q4Var = emojiSyncTaskEvent.f51450g;
        q4Var.f213899b = str;
        q4Var.f213898a = 2;
        q4Var.f213900c = z16;
        emojiSyncTaskEvent.e();
    }

    public final void L(String str, int i16, int i17, String str2) {
        ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).sa().a(str, i16, i17, str2);
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        super.cancel();
        this.f216109s = true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216098e = u0Var;
        String str = this.f216099f;
        int i16 = this.f216105o;
        if (i16 == 0) {
            L(str, 6, 0, this.f216108r);
        }
        com.tencent.mm.modelbase.o oVar = this.f216097d;
        ph0 ph0Var = (ph0) oVar.f66620a.f66594a;
        ph0Var.f407371d = str;
        ph0Var.f407372e = this.f216101h;
        ph0Var.f407373f = this.f216104n;
        ph0Var.f407374g = i16;
        ph0Var.f407375h = this.f216106p;
        ph0Var.f407376i = j1.h(this.f216107q, false);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodSetNgStrength;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        String str2 = this.f216099f;
        if (i17 != 0 || i18 != 0) {
            this.f216098e.onSceneEnd(i17, i18, str, this);
            if (i18 == 4) {
                return;
            }
            L(str2, -1, 0, this.f216108r);
            return;
        }
        lq.u.a(str2);
        if (this.f216105o == 0) {
            z7 z7VarA = z7.a(vj0.b.t());
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                if (z2VarO2.a()) {
                    z2VarO2.f199952a.t(z2VarO2.f199953b);
                }
            }
            String strB = x1.b("downzip", System.currentTimeMillis(), rg0.j1.b().h() + "", "emoji");
            this.f216108r = strB;
            tf0 tf0Var = ((qh0) this.f216097d.f66621b.f66604a).f408271d;
            dm.l lVar = new dm.l();
            lVar.f214947d = "task_NetSceneExchangeEmotionPack";
            lVar.field_mediaId = strB;
            lVar.field_fullpath = vj0.b.t() + str2;
            lVar.field_fileType = 5;
            lVar.field_totalLen = (long) tf0Var.f410728f;
            lVar.field_aesKey = tf0Var.f410727e;
            lVar.field_fileId = tf0Var.f410726d;
            lVar.field_priority = 2;
            lVar.f214949f = this.f216110t;
            lVar.field_needStorage = true;
            this.f216109s = false;
            if (!((wv.l) ((xv.z) n0.c(xv.z.class))).aa(lVar)) {
                m2.e("MicroMsg.emoji.NetSceneExchangeEmotionPack", "add task failed:", null);
            }
        } else {
            m2.j("MicroMsg.emoji.NetSceneExchangeEmotionPack", "add custom emoji.need no download pack", null);
        }
        this.f216098e.onSceneEnd(i17, i18, str, this);
        rg0.j1.n().f345592b.g(new p(str2));
    }

    public l(String str, String str2, String str3, String str4) {
        this(str, str2, str3, null, null, null, 0, 0, !x8.K0(str4) ? 1 : 0, str4);
    }

    public l(String str) {
        this(str, null, "", null, null, null, 1, 0, 0, null);
    }

    public l(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, null, 0, 0, 0, null);
    }
}
