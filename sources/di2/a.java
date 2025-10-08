package di2;

import bi2.z;
import kotlin.jvm.internal.o;
import wq4.m50;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f211697a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211698b;

    /* renamed from: c, reason: collision with root package name */
    public final String f211699c;

    /* renamed from: d, reason: collision with root package name */
    public final String f211700d;

    /* renamed from: e, reason: collision with root package name */
    public final int f211701e;

    /* renamed from: f, reason: collision with root package name */
    public final int f211702f;

    /* renamed from: g, reason: collision with root package name */
    public final m50 f211703g;

    /* renamed from: h, reason: collision with root package name */
    public final z f211704h;

    /* renamed from: i, reason: collision with root package name */
    public final int f211705i;

    /* renamed from: j, reason: collision with root package name */
    public final int f211706j;

    public a(int i16, String themeId, String themeTag, String themeTagText, int i17, int i18, m50 containerContext, z outSideHook, int i19, int i26) {
        o.g(themeId, "themeId");
        o.g(themeTag, "themeTag");
        o.g(themeTagText, "themeTagText");
        o.g(containerContext, "containerContext");
        o.g(outSideHook, "outSideHook");
        this.f211697a = i16;
        this.f211698b = themeId;
        this.f211699c = themeTag;
        this.f211700d = themeTagText;
        this.f211701e = i17;
        this.f211702f = i18;
        this.f211703g = containerContext;
        this.f211704h = outSideHook;
        this.f211705i = i19;
        this.f211706j = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f211697a == aVar.f211697a && o.b(this.f211698b, aVar.f211698b) && o.b(this.f211699c, aVar.f211699c) && o.b(this.f211700d, aVar.f211700d) && this.f211701e == aVar.f211701e && this.f211702f == aVar.f211702f && o.b(this.f211703g, aVar.f211703g) && o.b(this.f211704h, aVar.f211704h) && this.f211705i == aVar.f211705i && this.f211706j == aVar.f211706j;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.f211697a) * 31) + this.f211698b.hashCode()) * 31) + this.f211699c.hashCode()) * 31) + this.f211700d.hashCode()) * 31) + Integer.hashCode(this.f211701e)) * 31) + Integer.hashCode(this.f211702f)) * 31) + this.f211703g.hashCode()) * 31) + this.f211704h.hashCode()) * 31) + Integer.hashCode(this.f211705i)) * 31) + Integer.hashCode(this.f211706j);
    }

    public String toString() {
        return "LiveThemeTagParams(pos=" + this.f211697a + ", themeId=" + this.f211698b + ", themeTag=" + this.f211699c + ", themeTagText=" + this.f211700d + ", containerType=" + this.f211701e + ", containerId=" + this.f211702f + ", containerContext=" + this.f211703g + ", outSideHook=" + this.f211704h + ", cardType=" + this.f211705i + ", playTogetherLiveType=" + this.f211706j + ')';
    }
}
