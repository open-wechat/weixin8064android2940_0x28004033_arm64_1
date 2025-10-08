package nu1;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final long f314740a;

    /* renamed from: b, reason: collision with root package name */
    public final String f314741b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f314742c;

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f314743d;

    public l(long j16, String setName, int i16, int i17, StringBuilder md5String, StringBuilder indexString, int i18, kotlin.jvm.internal.i iVar) {
        j16 = (i18 & 1) != 0 ? 0L : j16;
        setName = (i18 & 2) != 0 ? "" : setName;
        md5String = (i18 & 16) != 0 ? new StringBuilder() : md5String;
        indexString = (i18 & 32) != 0 ? new StringBuilder() : indexString;
        o.g(setName, "setName");
        o.g(md5String, "md5String");
        o.g(indexString, "indexString");
        this.f314740a = j16;
        this.f314741b = setName;
        this.f314742c = md5String;
        this.f314743d = indexString;
    }
}
