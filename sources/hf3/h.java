package hf3;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.modelimage.c1;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadDownloadCache;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import d30.c0;
import d30.g0;
import java.lang.ref.WeakReference;
import jp1.s;
import kotlin.jvm.internal.o;
import oh5.n;
import p53.k1;
import r53.i3;
import rg0.j1;
import xv.x;

/* loaded from: classes7.dex */
public final class h extends i implements u0, v0 {

    /* renamed from: h, reason: collision with root package name */
    public g0 f261267h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f261268i;

    /* renamed from: m, reason: collision with root package name */
    public String f261269m;

    /* renamed from: n, reason: collision with root package name */
    public long f261270n;

    /* renamed from: o, reason: collision with root package name */
    public final g f261271o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(jf3.a msgDbItem) {
        super(msgDbItem);
        o.g(msgDbItem, "msgDbItem");
        this.f261268i = oh5.h.a(new f(msgDbItem));
        this.f261269m = "";
        this.f261271o = new g(this, msgDbItem);
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        m2.j("MicroMsg.C2CImageMsgTask", "c2c mid image pre download onProgress, msgId:" + this.f261272e.getMsgId() + ", msgSvrId:" + this.f261273f + ", offset:" + j16 + ", totalLen:" + j17, null);
        this.f261274g = j16;
        f();
    }

    @Override // hf3.a
    public void a(int i16) {
        if (this.f261267h != null) {
            s1 s1VarD = j1.d();
            Object obj = this.f261267h;
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            s1VarD.d((n1) obj);
            i.e(this, i16, 0, 2, null);
            j1.d().s(109, this);
            m2.j("MicroMsg.C2CImageMsgTask", "c2c pre download mid image task cancel: msgSvrId:" + this.f261273f + ", msgId:" + this.f261272e.getMsgId(), null);
        }
    }

    @Override // hf3.a
    public void c() {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        jf3.a aVar = this.f261272e;
        String strF0 = aVar.F0();
        long j16 = this.f261273f;
        i8 i8VarH2 = k8VarKa.H2(strF0, j16);
        if (i8VarH2.getMsgId() <= 0) {
            m2.j("MicroMsg.C2CImageMsgTask", "msg delete, msgId:" + j16, null);
            i.e(this, 4, 0, 2, null);
            return;
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        e0 e0VarN2 = c2.ya().N2(i8VarH2.V0(), i8VarH2.P0());
        if (e0VarN2.f66876a <= 0) {
            m2.j("MicroMsg.C2CImageMsgTask", "img delete, msgId:" + j16, null);
            i.e(this, 4, 0, 2, null);
            return;
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        if (c2.ga().h(e0VarN2.f66876a, k1.a(i8VarH2), e0VarN2.f66883h)) {
            m2.j("MicroMsg.C2CImageMsgTask", "already in downloading, msgId:" + j16, null);
            i.e(this, 7, 0, 2, null);
            return;
        }
        if (e0VarN2.f66896u == 1) {
            m2.j("MicroMsg.C2CImageMsgTask", "Not In DownloadImgService Queue, Already Downloaded, Force Cancel curMsgId:" + i8VarH2.getMsgId(), null);
            i.e(this, 5, 0, 2, null);
            return;
        }
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Ta(new RepairerConfigC2CPreloadDownloadCache()) == 1) {
            on4.d dVar = new on4.d();
            String strJ = i8VarH2.j();
            o.f(strJ, "getContent(...)");
            dVar.fromXml(strJ);
            on4.a aVarO = dVar.o();
            dm.l lVar = new dm.l();
            lVar.field_mediaId = "adownimg_preload_" + aVar.J0();
            lVar.f214947d = "task_NetSceneGetMsgImg_1";
            lVar.field_supportFormats = new int[]{1, 2};
            lVar.field_fullpath = (String) ((n) this.f261268i).getValue();
            lVar.field_fileType = 2;
            lVar.field_totalLen = !x8.K0(aVarO.P()) ? aVarO.H() : aVarO.getLength();
            lVar.field_wxamTotalLen = (int) aVarO.x();
            lVar.field_aesKey = aVarO.k();
            lVar.field_fileId = aVarO.o();
            lVar.field_priority = 2;
            lVar.field_chattype = d3.E4(i8VarH2.V0()) ? 1 : 0;
            lVar.f214952i = aVar.E0() == 1 ? 1 : 2;
            lVar.field_autostart = true;
            lVar.field_filemd5 = aVarO.getMd5();
            String md52 = aVarO.getMd5();
            if (md52 == null) {
                md52 = "";
            }
            this.f261269m = md52;
            int i16 = lVar.field_wxamTotalLen;
            this.f261270n = i16 > 0 ? i16 : lVar.field_totalLen;
            if (!x8.K0(aVarO.P())) {
                lVar.field_fileType = 19;
                lVar.field_authKey = aVarO.C();
                lVar.f214975z = aVarO.P();
                lVar.field_fileId = "";
            }
            ((wv.f) ((x) n0.c(x.class))).ma(lVar, new WeakReference(this.f261271o));
        } else {
            c0 c0Var = (c0) n0.c(c0.class);
            long j17 = e0VarN2.f66876a;
            long msgId = i8VarH2.getMsgId();
            String strV0 = i8VarH2.V0();
            ((c30.i) c0Var).getClass();
            c1 c1Var = new c1(j17, msgId, strV0, 0, this);
            this.f261267h = c1Var;
            if (aVar.E0() == 1) {
                c1Var.B = 1;
            } else {
                c1Var.B = 2;
            }
            j1.d().a(109, this);
            j1.d().g(c1Var);
        }
        s sVar = (s) n0.c(s.class);
        long j18 = this.f261273f;
        String strF02 = aVar.F0();
        o.f(strF02, "getFromUser(...)");
        ((bf3.e) sVar).ma(1L, j18, strF02, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var != null && n1Var.getType() == 109 && o.b(n1Var, this.f261267h)) {
            j1.d().s(109, this);
            if (i16 != 0 || i17 != 0) {
                d(2, i17);
                return;
            }
            i.e(this, 1, 0, 2, null);
            s sVar = (s) n0.c(s.class);
            long j16 = this.f261273f;
            jf3.a aVar = this.f261272e;
            String strF0 = aVar.F0();
            o.f(strF0, "getFromUser(...)");
            ((bf3.e) sVar).ga(1L, j16, strF0, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
        }
    }
}
