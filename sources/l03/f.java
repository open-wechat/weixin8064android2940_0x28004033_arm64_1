package l03;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f295018a;

    /* renamed from: b, reason: collision with root package name */
    public final long f295019b;

    /* renamed from: c, reason: collision with root package name */
    public String f295020c;

    public f(String str, long j16) {
        m2.j("MicroMsg.LiteAppRecorderHelper", "LiteAppRecorderHelper create appId:%s, appUuid:%d", str, Long.valueOf(j16));
        this.f295018a = str;
        this.f295019b = j16;
    }

    public String a() {
        m2.j("MicroMsg.LiteAppRecorderHelper", "LiteAppRecorderHelper stopRecord", null);
        return this.f295019b != v.g().f295051j ? v.g().i(this.f295020c, "recorder has been stopped", false) : v.g().k();
    }
}
