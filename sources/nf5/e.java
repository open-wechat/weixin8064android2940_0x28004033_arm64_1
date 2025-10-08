package nf5;

import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f310970a;

    /* renamed from: b, reason: collision with root package name */
    public final String f310971b;

    /* renamed from: c, reason: collision with root package name */
    public final int f310972c;

    /* renamed from: d, reason: collision with root package name */
    public final String f310973d;

    public e(String appId, String UUID, int i16, String versionName) {
        o.g(appId, "appId");
        o.g(UUID, "UUID");
        o.g(versionName, "versionName");
        this.f310970a = appId;
        this.f310971b = UUID;
        this.f310972c = i16;
        this.f310973d = versionName;
    }

    public final boolean a() {
        if (this.f310970a.length() == 0) {
            if ((this.f310971b.length() == 0) && this.f310972c == 0) {
                if (this.f310973d.length() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f310970a, eVar.f310970a) && o.b(this.f310971b, eVar.f310971b) && this.f310972c == eVar.f310972c && o.b(this.f310973d, eVar.f310973d);
    }

    public int hashCode() {
        return (((((this.f310970a.hashCode() * 31) + this.f310971b.hashCode()) * 31) + Integer.hashCode(this.f310972c)) * 31) + this.f310973d.hashCode();
    }

    public String toString() {
        return "WVAAppInfo(appId=" + this.f310970a + ", UUID=" + this.f310971b + ", versionCode=" + this.f310972c + ", versionName=" + this.f310973d + ')';
    }
}
