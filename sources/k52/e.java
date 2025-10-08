package k52;

import android.text.SpannableString;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final SpannableString f286322a;

    /* renamed from: b, reason: collision with root package name */
    public final String f286323b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderAuthInfo f286324c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f286325d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f286326e;

    /* renamed from: f, reason: collision with root package name */
    public final int f286327f;

    public e(SpannableString nickname, String timeString, FinderAuthInfo finderAuthInfo, boolean z16, boolean z17, int i16) {
        o.g(nickname, "nickname");
        o.g(timeString, "timeString");
        this.f286322a = nickname;
        this.f286323b = timeString;
        this.f286324c = finderAuthInfo;
        this.f286325d = z16;
        this.f286326e = z17;
        this.f286327f = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f286322a, eVar.f286322a) && o.b(this.f286323b, eVar.f286323b) && o.b(this.f286324c, eVar.f286324c) && this.f286325d == eVar.f286325d && this.f286326e == eVar.f286326e && this.f286327f == eVar.f286327f;
    }

    public int hashCode() {
        int iHashCode = ((this.f286322a.hashCode() * 31) + this.f286323b.hashCode()) * 31;
        FinderAuthInfo finderAuthInfo = this.f286324c;
        return ((((((iHashCode + (finderAuthInfo == null ? 0 : finderAuthInfo.hashCode())) * 31) + Boolean.hashCode(this.f286325d)) * 31) + Boolean.hashCode(this.f286326e)) * 31) + Integer.hashCode(this.f286327f);
    }

    public String toString() {
        return "FinderLiveMentionTitleData(nickname=" + ((Object) this.f286322a) + ", timeString=" + this.f286323b + ", authInfo=" + this.f286324c + ", showFinderLogo=" + this.f286325d + ", showFollowBtn=" + this.f286326e + ", mentionType=" + this.f286327f + ')';
    }
}
