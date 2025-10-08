package ch0;

import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public final class j extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final String f23796d;

    /* renamed from: e, reason: collision with root package name */
    public final int f23797e;

    /* renamed from: f, reason: collision with root package name */
    public final int f23798f;

    /* renamed from: g, reason: collision with root package name */
    public final String f23799g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.protobuf.f f23800h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String uri, int i16, int i17, String str, com.tencent.mm.protobuf.f resp) {
        super("CGI[" + n0.l0(uri, "/", "") + "] returns error: errorType=" + i16 + ", errorCode=" + i17 + ", resMsg=" + str);
        o.g(uri, "uri");
        o.g(resp, "resp");
        this.f23796d = uri;
        this.f23797e = i16;
        this.f23798f = i17;
        this.f23799g = str;
        this.f23800h = resp;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "uri:" + this.f23796d + ", errorType: " + this.f23797e + " errorCode: " + this.f23798f + " msg: " + this.f23799g;
    }
}
