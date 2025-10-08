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
public final class e extends i implements u0, v0 {

    /* renamed from: h, reason: collision with root package name */
    public g0 f261259h;

    /* renamed from: i, reason: collision with root package name */
    public long f261260i;

    /* renamed from: m, reason: collision with root package name */
    public long f261261m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f261262n;

    /* renamed from: o, reason: collision with root package name */
    public final d f261263o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(jf3.a msgDbItem) {
        super(msgDbItem);
        o.g(msgDbItem, "msgDbItem");
        this.f261262n = oh5.h.a(new c(msgDbItem));
        this.f261263o = new d(this, msgDbItem);
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        this.f261274g = j16;
        f();
        m2.j("MicroMsg.C2CImageMsgTask", "c2c large image pre download onProgress, msgId:" + this.f261272e.getMsgId() + ", msgSvrId:" + this.f261273f + ", offset:" + j16 + ", totalLen:" + j17, null);
    }

    @Override // hf3.a
    public void a(int i16) {
        if (this.f261259h != null) {
            s1 s1VarD = j1.d();
            Object obj = this.f261259h;
            o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.NetSceneBase");
            s1VarD.d((n1) obj);
            i.e(this, i16, 0, 2, null);
            j1.d().s(109, this);
            m2.j("MicroMsg.C2CImageMsgTask", "c2c pre download large image task cancel: msgSvrId:" + this.f261273f + ", msgId:" + this.f261272e.getMsgId(), null);
        }
    }

    @Override // hf3.a
    public void c() {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        jf3.a aVar = this.f261272e;
        i8 i8VarH2 = k8VarKa.H2(aVar.F0(), this.f261273f);
        if (i8VarH2.getMsgId() <= 0) {
            m2.j("MicroMsg.C2CImageMsgTask", "msg delete, msgId:" + aVar.getMsgId(), null);
            i.e(this, 4, 0, 2, null);
            return;
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        e0 e0VarN2 = c2.ya().N2(i8VarH2.V0(), i8VarH2.P0());
        if (e0VarN2.f66876a <= 0) {
            m2.j("MicroMsg.C2CImageMsgTask", "img delete, msgId:" + aVar.getMsgId(), null);
            i.e(this, 4, 0, 2, null);
            return;
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        if (c2.ga().h(e0VarN2.f66876a, k1.a(i8VarH2), 1)) {
            m2.j("MicroMsg.C2CImageMsgTask", "already in downloading, msgId:" + aVar.getMsgId(), null);
            i.e(this, 7, 0, 2, null);
            return;
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        e0 e0VarI2 = c2.ya().i2(Long.valueOf(e0VarN2.f66894s));
        if (e0VarI2.k()) {
            m2.j("MicroMsg.C2CImageMsgTask", "already downloaded, msgId:" + aVar.getMsgId(), null);
            i.e(this, 7, 0, 2, null);
            return;
        }
        this.f261260i = e0VarN2.f66876a;
        this.f261261m = e0VarI2.f66876a;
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
            lVar.field_fullpath = (String) ((n) this.f261262n).getValue();
            lVar.field_fileType = 1;
            lVar.field_totalLen = x8.K0(aVarO.P()) ? aVarO.D() : aVarO.w();
            lVar.field_aesKey = aVarO.k();
            lVar.field_fileId = aVarO.m();
            lVar.field_priority = 2;
            lVar.field_chattype = d3.E4(i8VarH2.V0()) ? 1 : 0;
            lVar.f214952i = aVar.E0() == 1 ? 1 : 2;
            lVar.field_autostart = true;
            lVar.field_filemd5 = aVarO.getMd5();
            aVarO.getMd5();
            if (!x8.K0(aVarO.P())) {
                lVar.field_fileType = 19;
                lVar.field_authKey = aVarO.C();
                lVar.f214975z = aVarO.E();
                lVar.field_fileId = "";
            }
            ((wv.f) ((x) n0.c(x.class))).ma(lVar, new WeakReference(this.f261263o));
        } else {
            c0 c0Var = (c0) n0.c(c0.class);
            long j16 = e0VarN2.f66876a;
            long msgId = i8VarH2.getMsgId();
            String strV0 = i8VarH2.V0();
            ((c30.i) c0Var).getClass();
            c1 c1Var = new c1(j16, msgId, strV0, 1, this);
            this.f261259h = c1Var;
            if (aVar.E0() == 1) {
                c1Var.B = 1;
            } else {
                c1Var.B = 2;
            }
            j1.d().a(109, this);
            j1.d().g(c1Var);
        }
        we3.n nVar = (we3.n) n0.c(we3.n.class);
        nVar.requireAccountInitialized();
        jf3.b bVar = nVar.A;
        String strJ0 = aVar.J0();
        o.f(strJ0, "getMsgItemId(...)");
        bVar.P3(strJ0, 2);
        s sVar = (s) n0.c(s.class);
        long j17 = this.f261273f;
        String strF0 = aVar.F0();
        o.f(strF0, "getFromUser(...)");
        ((bf3.e) sVar).ma(2L, j17, strF0, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var != null && n1Var.getType() == 109 && o.b(n1Var, this.f261259h)) {
            j1.d().s(109, this);
            if (i16 != 0 || i17 != 0) {
                d(2, i17);
                return;
            }
            we3.n nVar = (we3.n) n0.c(we3.n.class);
            nVar.requireAccountInitialized();
            jf3.a aVarM3 = nVar.A.M3(this.f261273f + "_1");
            boolean z16 = aVarM3 != null && aVarM3.P0() == 1;
            jf3.a aVar = this.f261272e;
            if (z16) {
                we3.n nVar2 = (we3.n) n0.c(we3.n.class);
                nVar2.requireAccountInitialized();
                jf3.b bVar = nVar2.A;
                String strJ0 = aVarM3.J0();
                o.f(strJ0, "getMsgItemId(...)");
                bVar.P3(strJ0, 3);
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                e0 e0VarI2 = c2.ya().i2(Long.valueOf(this.f261260i));
                ((c30.i) ((c0) n0.c(c0.class))).getClass();
                e0 e0VarI22 = c2.ya().i2(Long.valueOf(this.f261261m));
                if (e0VarI22.f66876a <= 0 || e0VarI2.f66876a <= 0) {
                    m2.j("MicroMsg.C2CImageMsgTask", "img delete, msgId:" + aVar.getMsgId(), null);
                } else {
                    e0VarI2.m(e0VarI22.f66880e);
                    e0VarI2.C(e0VarI22.f66882g);
                    e0VarI2.v(e0VarI22.f66881f);
                    e0VarI2.s(e0VarI22.f66885j);
                    e0VarI2.D(e0VarI22.f66879d);
                    e0VarI2.z(e0VarI2.f66879d);
                    e0VarI2.A(e0VarI22.f66888m);
                    ((c30.i) ((c0) n0.c(c0.class))).getClass();
                    c2.ya().a7(Long.valueOf(e0VarI2.f66876a), e0VarI2);
                }
            }
            i.e(this, 1, 0, 2, null);
            s sVar = (s) n0.c(s.class);
            long j16 = this.f261273f;
            String strF0 = aVar.F0();
            o.f(strF0, "getFromUser(...)");
            ((bf3.e) sVar).ga(2L, j16, strF0, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
        }
    }
}
