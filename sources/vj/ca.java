package vj;

import android.app.Activity;
import android.view.View;
import gf5.qz;

/* loaded from: classes2.dex */
public final class ca {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f382986a;

    /* renamed from: b, reason: collision with root package name */
    public final qz f382987b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f382988c;

    /* renamed from: d, reason: collision with root package name */
    public final String f382989d;

    /* renamed from: e, reason: collision with root package name */
    public final View.OnClickListener f382990e;

    public ca(Activity context, qz listenLikeRequest, boolean z16, String str, View.OnClickListener onClickListener, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? false : z16;
        str = (i16 & 8) != 0 ? null : str;
        onClickListener = (i16 & 16) != 0 ? null : onClickListener;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(listenLikeRequest, "listenLikeRequest");
        this.f382986a = context;
        this.f382987b = listenLikeRequest;
        this.f382988c = z16;
        this.f382989d = str;
        this.f382990e = onClickListener;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca)) {
            return false;
        }
        ca caVar = (ca) obj;
        return kotlin.jvm.internal.o.b(this.f382986a, caVar.f382986a) && kotlin.jvm.internal.o.b(this.f382987b, caVar.f382987b) && this.f382988c == caVar.f382988c && kotlin.jvm.internal.o.b(this.f382989d, caVar.f382989d) && kotlin.jvm.internal.o.b(this.f382990e, caVar.f382990e);
    }

    public int hashCode() {
        int iHashCode = ((((this.f382986a.hashCode() * 31) + this.f382987b.hashCode()) * 31) + Boolean.hashCode(this.f382988c)) * 31;
        String str = this.f382989d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        View.OnClickListener onClickListener = this.f382990e;
        return iHashCode2 + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public String toString() {
        return "TingLikeMusicRequest(context=" + this.f382986a + ", listenLikeRequest=" + this.f382987b + ", showSuccessToast=" + this.f382988c + ", successToastWording=" + this.f382989d + ", sucessToastJumpDetailClickListener=" + this.f382990e + ')';
    }
}
