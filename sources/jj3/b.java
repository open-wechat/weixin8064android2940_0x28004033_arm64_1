package jj3;

import ei3.k;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final a f280427a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f280428b;

    /* renamed from: c, reason: collision with root package name */
    public final k f280429c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f280430d;

    public b(a createInfo, boolean z16, k editorConfig, boolean z17) {
        o.g(createInfo, "createInfo");
        o.g(editorConfig, "editorConfig");
        this.f280427a = createInfo;
        this.f280428b = z16;
        this.f280429c = editorConfig;
        this.f280430d = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f280427a, bVar.f280427a) && this.f280428b == bVar.f280428b && o.b(this.f280429c, bVar.f280429c) && this.f280430d == bVar.f280430d;
    }

    public int hashCode() {
        return (((((this.f280427a.hashCode() * 31) + Boolean.hashCode(this.f280428b)) * 31) + this.f280429c.hashCode()) * 31) + Boolean.hashCode(this.f280430d);
    }

    public String toString() {
        return "MusicPickerSetupInfo(createInfo=" + this.f280427a + ", isPhotoToVideo=" + this.f280428b + ", editorConfig=" + this.f280429c + ", disableRecommendMusic=" + this.f280430d + ')';
    }
}
