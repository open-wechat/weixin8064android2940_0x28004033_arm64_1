package rn0;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.ha5;

/* loaded from: classes10.dex */
public class j extends h {
    public String A;
    public String B;
    public String C;
    public int D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: b, reason: collision with root package name */
    public String f347311b;

    /* renamed from: c, reason: collision with root package name */
    public String f347312c;

    /* renamed from: d, reason: collision with root package name */
    public String f347313d;

    /* renamed from: e, reason: collision with root package name */
    public String f347314e;

    /* renamed from: f, reason: collision with root package name */
    public String f347315f;

    /* renamed from: g, reason: collision with root package name */
    public String f347316g;

    /* renamed from: h, reason: collision with root package name */
    public String f347317h;

    /* renamed from: i, reason: collision with root package name */
    public String f347318i;

    /* renamed from: j, reason: collision with root package name */
    public String f347319j;

    /* renamed from: k, reason: collision with root package name */
    public String f347320k;

    /* renamed from: l, reason: collision with root package name */
    public int f347321l;

    /* renamed from: m, reason: collision with root package name */
    public String f347322m;

    /* renamed from: n, reason: collision with root package name */
    public String f347323n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f347324o;

    /* renamed from: p, reason: collision with root package name */
    public int f347325p;

    /* renamed from: q, reason: collision with root package name */
    public String f347326q;

    /* renamed from: r, reason: collision with root package name */
    public String f347327r;

    /* renamed from: s, reason: collision with root package name */
    public String f347328s;

    /* renamed from: t, reason: collision with root package name */
    public String f347329t;

    /* renamed from: u, reason: collision with root package name */
    public String f347330u;

    /* renamed from: v, reason: collision with root package name */
    public String f347331v;

    /* renamed from: w, reason: collision with root package name */
    public int f347332w;

    /* renamed from: x, reason: collision with root package name */
    public String f347333x;

    /* renamed from: y, reason: collision with root package name */
    public String f347334y;

    /* renamed from: z, reason: collision with root package name */
    public String f347335z;

    @Override // rn0.h
    public h a() {
        return new j();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        String str = (String) map.get(".msg.appmsg.wcpayinfo.coverinfo");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        ha5 ha5Var = new ha5();
        try {
            if (!x8.K0(str)) {
                ha5Var.parseFrom(Base64.decode(str, 0));
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppContentRedPacketCoverInfoPiece", e16, "", new Object[0]);
        }
        this.f347311b = ha5Var.f400667d;
        this.f347312c = ha5Var.f400668e;
        this.f347313d = ha5Var.f400669f;
        this.f347314e = ha5Var.f400670g;
        this.f347315f = ha5Var.f400671h;
        this.f347316g = ha5Var.f400672i;
        this.f347317h = ha5Var.f400673m;
        this.f347318i = ha5Var.f400674n;
        this.f347319j = ha5Var.f400675o;
        this.f347320k = ha5Var.f400676p;
        this.f347321l = ha5Var.f400677q;
        this.f347322m = ha5Var.f400678r;
        this.f347323n = ha5Var.f400679s;
        this.f347324o = ha5Var.f400680t;
        this.f347325p = ha5Var.f400681u;
        this.f347326q = ha5Var.f400682v;
        this.f347327r = ha5Var.f400683w;
        this.f347328s = ha5Var.f400684x;
        this.f347329t = ha5Var.f400685y;
        this.f347330u = ha5Var.f400686z;
        this.f347331v = ha5Var.A;
        this.f347332w = ha5Var.B;
        com.tencent.mm.protobuf.g gVar = ha5Var.C;
        if (gVar != null) {
            try {
                byte[] bArr = gVar.f181696a;
                if (bArr != null && bArr.length > 0) {
                    this.f347333x = Base64.encodeToString(bArr, 2);
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.AppContentRedPacketCoverInfoPiece", th6, "[parseContent] Fail to encodeToString", new Object[0]);
            }
        }
        this.f347334y = ha5Var.D;
        this.f347335z = ha5Var.M;
        this.A = ha5Var.E;
        this.B = ha5Var.H;
        this.C = ha5Var.I;
        this.D = ha5Var.L;
        this.E = ha5Var.f400666J;
        this.F = ha5Var.K;
        if (x8.K0(ha5Var.R)) {
            this.G = ha5Var.N;
        } else {
            this.G = ha5Var.R;
        }
        if (x8.K0(ha5Var.S)) {
            this.H = ha5Var.P;
        } else {
            this.H = ha5Var.S;
        }
        if (x8.K0(ha5Var.T)) {
            this.I = ha5Var.Q;
        } else {
            this.I = ha5Var.T;
        }
    }
}
