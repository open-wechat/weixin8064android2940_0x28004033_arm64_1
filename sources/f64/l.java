package f64;

import com.tencent.mm.sdk.platformtools.m2;
import e64.h2;
import gl.t9;
import oh5.f0;
import rd5.t0;

/* loaded from: classes10.dex */
public final class l implements qo3.q {

    /* renamed from: a */
    public final /* synthetic */ String f226124a;

    /* renamed from: b */
    public final /* synthetic */ Long f226125b;

    /* renamed from: c */
    public final /* synthetic */ String f226126c;

    /* renamed from: d */
    public final /* synthetic */ String f226127d;

    public l(String str, Long l16, String str2, String str3) {
        this.f226124a = str;
        this.f226125b = l16;
        this.f226126c = str2;
        this.f226127d = str3;
    }

    @Override // qo3.q
    public void a(int i16, boolean z16, t9 t9Var, com.tencent.mm.protobuf.f fVar) {
        f0 f0Var;
        h2 h2Var = (h2) fVar;
        m2.j("MicroMsg.TextStatus.tsReport", "postReport onActionDone " + i16 + ' ' + z16 + ' ' + this.f226124a, null);
        if (h2Var != null) {
            ((t0) t0.f344539d).g(new n(h2Var, this.f226125b, this.f226126c, this.f226127d));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.TextStatus.tsReport", "postReport: postData is null, " + this.f226124a + ", " + this.f226125b, null);
        }
    }
}
