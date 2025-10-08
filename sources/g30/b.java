package g30;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final c f235331a;

    /* renamed from: b, reason: collision with root package name */
    public long f235332b;

    /* renamed from: c, reason: collision with root package name */
    public String f235333c;

    /* renamed from: d, reason: collision with root package name */
    public int f235334d;

    public b(c resultType, a params) {
        o.g(resultType, "resultType");
        o.g(params, "params");
        this.f235331a = resultType;
        this.f235333c = "";
    }

    public String toString() {
        return "MsgImgLocalInsertResult(resultType=" + this.f235331a + ", msgLocalId=" + this.f235332b + ", msgTalker='" + this.f235333c + "', dbRet=" + this.f235334d + ')';
    }
}
