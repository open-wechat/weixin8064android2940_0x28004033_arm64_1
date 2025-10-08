package du1;

import bv4.n0;
import com.tencent.mm.feature.emoji.api.r6;
import com.tencent.mm.feature.emoji.z3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.i8;
import ht4.e0;
import java.io.IOException;
import java.util.LinkedList;
import lw.f0;
import nt0.s9;
import org.chromium.net.NetError;
import r53.i3;
import r53.q3;
import rg0.j1;
import sn0.g0;
import ti1.d1;
import wq4.jf0;
import wq4.kf0;
import wq4.nh5;
import wq4.wg6;
import wq4.xg6;
import yt.u2;
import yy0.o1;

/* loaded from: classes7.dex */
public class y extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216160d;

    /* renamed from: e */
    public u0 f216161e;

    /* renamed from: f */
    public final EmojiInfo f216162f;

    /* renamed from: g */
    public boolean f216163g = true;

    /* renamed from: h */
    public boolean f216164h = false;

    /* renamed from: i */
    public final long f216165i;

    /* renamed from: m */
    public final String f216166m;

    public y(String str, String str2, EmojiInfo emojiInfo, long j16) {
        this.f216165i = 0L;
        this.f216166m = "";
        nh5.a.g(null, (str2 == null || str2.length() <= 0 || emojiInfo == null) ? false : true);
        this.f216165i = j16;
        this.f216166m = str2;
        this.f216162f = emojiInfo;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wg6();
        lVar.f66575b = new xg6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendemoji";
        lVar.f66577d = 175;
        lVar.f66578e = 68;
        lVar.f66579f = 1000000068;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f216160d = oVarA;
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().X3(a3.f181960a, emojiInfo);
        wg6 wg6Var = (wg6) oVarA.f66620a.f66594a;
        jf0 jf0Var = new jf0();
        m2.j("MicroMsg.emoji.NetSceneUploadEmoji", "NetSceneUploadEmoji: md5 %s, size %s", emojiInfo.getMd5(), Integer.valueOf(emojiInfo.field_size));
        jf0Var.f402324d = emojiInfo.getMd5();
        jf0Var.f402332o = str;
        jf0Var.f402329i = str2;
        jf0Var.f402326f = emojiInfo.field_size;
        jf0Var.f402330m = emojiInfo.j();
        jf0Var.f402328h = emojiInfo.field_type;
        jf0Var.f402333p = s9.n();
        jf0Var.f402334q = 0;
        if (((PluginMessengerFoundation) ((q3) n0.c(q3.class))).fa(str2)) {
            jf0Var.f402335r = ((u1) ((i3) j1.s(i3.class))).fa().X(str2);
        }
        int i16 = d3.E4(str2) ? 2 : 1;
        int i17 = emojiInfo.field_catalog;
        e0 e0Var = EmojiInfo.f183366z2;
        if (i17 == 50) {
            jf0Var.f402331n = "56,2," + i16;
        } else if (i17 == 49) {
            jf0Var.f402331n = "56,1," + i16;
        }
        try {
            i8 i8VarCh = g0.ch(str2, j16);
            if (i8VarCh != null) {
                wn4.b bVar = new wn4.b();
                bVar.fromXml(i8VarCh.j(), "msg");
                if (bVar.k() != null) {
                    jf0Var.f402336s = bVar.toXml();
                }
            }
        } catch (Exception e16) {
            m2.o("MicroMsg.emoji.NetSceneUploadEmoji", "", e16);
        }
        wg6Var.f413383e.add(jf0Var);
        wg6Var.f413382d = wg6Var.f413383e.size();
        r6 r6Var = (r6) n0.c(r6.class);
        String md52 = emojiInfo.getMd5();
        z3 z3Var = (z3) r6Var;
        z3Var.getClass();
        kotlin.jvm.internal.o.g(md52, "md5");
        synchronized (z3Var.da()) {
            z3Var.da().remove(md52);
            z3Var.da().addFirst(md52);
            while (z3Var.da().size() >= 12) {
                z3Var.da().removeLast();
            }
            z3Var.fa(z3Var.da());
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) throws IOException {
        byte[] bArrJ0;
        this.f216161e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216160d;
        jf0 jf0Var = (jf0) ((wg6) oVar.f66620a.f66594a).f413383e.get(0);
        if (this.f216163g) {
            m2.j("MicroMsg.emoji.NetSceneUploadEmoji", "dispatcher, firstSend. md5=" + jf0Var.f402324d, null);
            jf0Var.f402327g = new nh5();
            jf0Var.f402325e = 0;
            return dispatch(sVar, oVar, this);
        }
        EmojiInfo emojiInfo = this.f216162f;
        int i16 = emojiInfo.field_size;
        int i17 = emojiInfo.field_start;
        int i18 = i16 - i17;
        if (i18 > 8192) {
            i18 = 8192;
        }
        if ((emojiInfo.field_reserved4 & 1) == 1) {
            byte[] bArrZ = ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).z(emojiInfo);
            if (x8.M0(bArrZ)) {
                m2.s("MicroMsg.emoji.NetSceneUploadEmoji", "buffer is null.", null);
                bArrJ0 = new byte[0];
            } else {
                bArrJ0 = new byte[i18];
                int length = bArrZ.length;
                System.arraycopy(bArrZ, emojiInfo.field_start, bArrJ0, 0, i18);
            }
        } else {
            bArrJ0 = emojiInfo.J0(i17, i18);
        }
        if (ru1.m.h(bArrJ0) == -1 && this.f216163g) {
            m2.e("MicroMsg.emoji.NetSceneUploadEmoji", "Bitmap type error. delete emoji file.", null);
            emojiInfo.S();
            return -1;
        }
        if (bArrJ0 == null || bArrJ0.length <= 0) {
            m2.e("MicroMsg.emoji.NetSceneUploadEmoji", "readFromFile is null.", null);
            return -1;
        }
        int length2 = bArrJ0.length;
        jf0Var.f402325e = emojiInfo.field_start;
        nh5 nh5Var = new nh5();
        nh5Var.c(com.tencent.mm.protobuf.g.b(bArrJ0));
        jf0Var.f402327g = nh5Var;
        u2 u2Var = (u2) n0.c(u2.class);
        String str = jf0Var.f402329i;
        ((xt.o) u2Var).getClass();
        if (bu0.z.f(str)) {
            jf0Var.f402333p = ((d1) on.a.f321068a).a(g0.ch(this.f216166m, this.f216165i));
        }
        m2.j("MicroMsg.emoji.NetSceneUploadEmoji", "dispatcher, start:" + emojiInfo.field_start + ", total:" + emojiInfo.field_size + ", len:" + length2, null);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, v0 v0Var, l0 l0Var) {
        return dv0.d1.a(new g73.a(this.f216165i, this.f216166m), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 175;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        int i19;
        int i26;
        m2.j("MicroMsg.emoji.NetSceneUploadEmoji", "onGYNetEnd errtype:" + i17 + " errcode:" + i18, null);
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        wg6 wg6Var = (wg6) oVar.f66620a.f66594a;
        xg6 xg6Var = (xg6) oVar.f66621b.f66604a;
        if (xg6Var != null && (i17 == 4 || (i17 == 0 && i18 == 0))) {
            ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).ga(xg6Var.f414324f);
        }
        if (i17 != 0 || i18 != 0) {
            this.f216161e.onSceneEnd(i17, i18, str, this);
            return;
        }
        int size = wg6Var.f413383e.size();
        int size2 = xg6Var.f414323e.size();
        LinkedList linkedList = wg6Var.f413383e;
        LinkedList linkedList2 = xg6Var.f414323e;
        if (size != size2) {
            m2.e("MicroMsg.emoji.NetSceneUploadEmoji", "onGYNetEnd failed. RequestSize not equal RespSize. req size:" + linkedList2.size() + ", resp size:" + linkedList.size(), null);
            this.f216161e.onSceneEnd(i17, i18, str, this);
            return;
        }
        kf0 kf0Var = (kf0) linkedList2.get(0);
        String str2 = kf0Var.f403081g;
        EmojiInfo emojiInfo = this.f216162f;
        if (str2 == null || !str2.equals(emojiInfo.getMd5()) || (i19 = kf0Var.f403079e) < emojiInfo.field_start) {
            m2.e("MicroMsg.emoji.NetSceneUploadEmoji", "invalid server return value; start=" + kf0Var.f403079e + ", size=" + emojiInfo.field_size, null);
            this.f216161e.onSceneEnd(4, -2, "", this);
            emojiInfo.field_start = 0;
            ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().P3(emojiInfo);
            return;
        }
        int i27 = xg6Var.BaseResponse.f403044d;
        if (i27 != 0) {
            m2.e("MicroMsg.emoji.NetSceneUploadEmoji", "onGYNetEnd failed. resp.BaseResponse.Ret:%d", Integer.valueOf(i27));
            this.f216161e.onSceneEnd(4, -2, "", this);
            return;
        }
        int i28 = kf0Var.f403078d;
        if (i28 != 0) {
            m2.e("MicroMsg.emoji.NetSceneUploadEmoji", "onGYNetEnd: respInfo Ret %s", Integer.valueOf(i28));
            this.f216161e.onSceneEnd(4, -2, "", this);
            return;
        }
        if (i19 < kf0Var.f403080f) {
            if (this.f216164h) {
                this.f216161e.onSceneEnd(4, -2, "", this);
                return;
            } else {
                new kq.q(emojiInfo, false, new x(this));
                return;
            }
        }
        m2.j("MicroMsg.emoji.NetSceneUploadEmoji", "respInfo.getMsgID() " + kf0Var.f403082h, null);
        String str3 = this.f216166m;
        long j16 = this.f216165i;
        i8 i8VarCh = g0.ch(str3, j16);
        m2.j("MicroMsg.emoji.NetSceneUploadEmoji", "dkmsgid  set svrmsgid %d -> %d", Long.valueOf(kf0Var.f403083i), Integer.valueOf(o1.f440468r));
        if (10007 == o1.f440467q && (i26 = o1.f440468r) != 0) {
            kf0Var.f403082h = i26;
            o1.f440468r = 0;
        }
        if (i8VarCh == null) {
            return;
        }
        i8VarCh.v1(kf0Var.f403083i);
        ((u1) ((i3) j1.s(i3.class))).Ka().vb(j16, i8VarCh, true);
        EmojiInfo emojiInfoX1 = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().X1(emojiInfo.field_md5);
        if (emojiInfoX1 != null) {
            emojiInfo = emojiInfoX1;
        }
        emojiInfo.field_start = 0;
        emojiInfo.field_lastUseTime = System.currentTimeMillis();
        emojiInfo.field_state = 3;
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().P3(emojiInfo);
        if (i8VarCh.n2()) {
            j50.v vVar = (j50.v) n0.c(j50.v.class);
            int iA = rn0.u.a(i8VarCh);
            ((i50.a) vVar).getClass();
            com.tencent.mm.modelstat.h.f67379f.e(i8VarCh, iA);
        } else {
            ((i50.a) ((j50.v) n0.c(j50.v.class))).getClass();
            com.tencent.mm.modelstat.h.f67379f.f(i8VarCh);
        }
        if (!linkedList.isEmpty() && !x8.K0(((jf0) linkedList.get(0)).f402336s)) {
            wn4.b bVar = new wn4.b();
            bVar.fromXml(((jf0) linkedList.get(0)).f402336s);
            ((l73.q) ((f0) n0.c(f0.class))).Ba(bVar, i8VarCh);
        }
        this.f216161e.onSceneEnd(i17, i18, "", this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 256;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
