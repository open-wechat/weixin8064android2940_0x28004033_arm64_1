package vq1;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f385468d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar) {
        super(0);
        this.f385468d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        q3 q3Var = new q3("SDK_Cgi_Router_Report", new o(this.f385468d));
        q3Var.setLogging(false);
        return q3Var;
    }
}
