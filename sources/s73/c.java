package s73;

import android.view.View;
import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final MultiTalkGroupMember f353541a;

    /* renamed from: b, reason: collision with root package name */
    public final View.OnClickListener f353542b;

    /* renamed from: c, reason: collision with root package name */
    public final int f353543c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f353544d;

    /* renamed from: e, reason: collision with root package name */
    public final String f353545e;

    public c(MultiTalkGroupMember member, View.OnClickListener listener, int i16, boolean z16, String nickName) {
        o.g(member, "member");
        o.g(listener, "listener");
        o.g(nickName, "nickName");
        this.f353541a = member;
        this.f353542b = listener;
        this.f353543c = i16;
        this.f353544d = z16;
        this.f353545e = nickName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f353541a, cVar.f353541a) && o.b(this.f353542b, cVar.f353542b) && this.f353543c == cVar.f353543c && this.f353544d == cVar.f353544d && o.b(this.f353545e, cVar.f353545e);
    }

    public int hashCode() {
        return (((((((this.f353541a.hashCode() * 31) + this.f353542b.hashCode()) * 31) + Integer.hashCode(this.f353543c)) * 31) + Boolean.hashCode(this.f353544d)) * 31) + this.f353545e.hashCode();
    }

    public String toString() {
        return "MultitalkAvatarViewData(member=" + this.f353541a + ", listener=" + this.f353542b + ", index=" + this.f353543c + ", isRenderVideo=" + this.f353544d + ", nickName=" + this.f353545e + ')';
    }
}
