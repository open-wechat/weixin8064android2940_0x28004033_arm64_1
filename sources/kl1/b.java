package kl1;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f291302a;

    /* renamed from: b, reason: collision with root package name */
    public final String f291303b;

    /* renamed from: c, reason: collision with root package name */
    public final String f291304c;

    /* renamed from: d, reason: collision with root package name */
    public final String f291305d;

    /* renamed from: e, reason: collision with root package name */
    public final int f291306e;

    /* renamed from: f, reason: collision with root package name */
    public int f291307f;

    /* renamed from: g, reason: collision with root package name */
    public int f291308g;

    /* renamed from: h, reason: collision with root package name */
    public final String f291309h;

    /* renamed from: i, reason: collision with root package name */
    public final String f291310i;

    /* renamed from: j, reason: collision with root package name */
    public final String f291311j;

    public b(String url, String appId, String title, String desc, String from, int i16, int i17, int i18, String str, String str2, String str3, int i19, i iVar) {
        from = (i19 & 16) != 0 ? "" : from;
        i16 = (i19 & 32) != 0 ? -1 : i16;
        i17 = (i19 & 64) != 0 ? -1 : i17;
        i18 = (i19 & 128) != 0 ? -1 : i18;
        Integer num = null;
        str = (i19 & 256) != 0 ? null : str;
        str2 = (i19 & 512) != 0 ? null : str2;
        str3 = (i19 & 1024) != 0 ? null : str3;
        o.g(url, "url");
        o.g(appId, "appId");
        o.g(title, "title");
        o.g(desc, "desc");
        o.g(from, "from");
        this.f291302a = url;
        this.f291303b = appId;
        this.f291304c = title;
        this.f291305d = desc;
        this.f291306e = i16;
        this.f291307f = i17;
        this.f291308g = i18;
        this.f291309h = str;
        this.f291310i = str2;
        this.f291311j = str3;
        if (vk4.i.j(url)) {
            num = 211;
        } else if (vk4.i.m(url)) {
            num = 213;
        } else if (vk4.i.n(url)) {
            num = 212;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            if (this.f291307f != num.intValue()) {
                this.f291308g = this.f291307f;
                this.f291307f = iIntValue;
            }
        }
    }
}
