package jk3;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f280639a;

    /* renamed from: b, reason: collision with root package name */
    public int f280640b;

    /* renamed from: c, reason: collision with root package name */
    public int f280641c;

    /* renamed from: d, reason: collision with root package name */
    public int f280642d;

    /* renamed from: e, reason: collision with root package name */
    public int f280643e;

    public d(int i16, int i17, int i18, int i19, int i26, int i27, kotlin.jvm.internal.i iVar) {
        i16 = (i27 & 1) != 0 ? R.raw.icons_filled_done : i16;
        i17 = (i27 & 2) != 0 ? is4.a.h(a3.f181960a, R.dimen.f36518cz) : i17;
        i18 = (i27 & 4) != 0 ? is4.a.h(a3.f181960a, R.dimen.f36511cs) : i18;
        i19 = (i27 & 8) != 0 ? is4.a.d(a3.f181960a, R.color.Brand_100) : i19;
        i26 = (i27 & 16) != 0 ? is4.a.d(a3.f181960a, R.color.f35705jj) : i26;
        this.f280639a = i16;
        this.f280640b = i17;
        this.f280641c = i18;
        this.f280642d = i19;
        this.f280643e = i26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f280639a == dVar.f280639a && this.f280640b == dVar.f280640b && this.f280641c == dVar.f280641c && this.f280642d == dVar.f280642d && this.f280643e == dVar.f280643e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f280639a) * 31) + Integer.hashCode(this.f280640b)) * 31) + Integer.hashCode(this.f280641c)) * 31) + Integer.hashCode(this.f280642d)) * 31) + Integer.hashCode(this.f280643e);
    }

    public String toString() {
        return "BehaviorStatusViewConfig(successImgRes=" + this.f280639a + ", successImgSize=" + this.f280640b + ", progressViewSize=" + this.f280641c + ", successImgColor=" + this.f280642d + ", progressViewColor=" + this.f280643e + ')';
    }
}
