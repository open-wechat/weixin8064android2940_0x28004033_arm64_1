package com.tencent.mm.ipcinvoker.wx_extension;

/* loaded from: classes15.dex */
public final class d extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final int f64423d;

    /* renamed from: e, reason: collision with root package name */
    public final int f64424e;

    /* renamed from: f, reason: collision with root package name */
    public final String f64425f;

    /* renamed from: g, reason: collision with root package name */
    public final c f64426g;

    public d(int i16, int i17, String str, c cgi) {
        kotlin.jvm.internal.o.g(cgi, "cgi");
        StringBuilder sb6 = new StringBuilder("CgiException(errType:");
        sb6.append(i16);
        sb6.append(", errCode:");
        sb6.append(i17);
        sb6.append(", errMsg:");
        sb6.append(str == null ? "" : str);
        sb6.append(')');
        super(sb6.toString());
        this.f64423d = i16;
        this.f64424e = i17;
        this.f64425f = str;
        this.f64426g = cgi;
    }
}
