package k83;

import com.tencent.mm.modeltalkroom.MultiTalkGroupMember;

/* loaded from: classes13.dex */
public class z4 implements Comparable {

    /* renamed from: d */
    public final MultiTalkGroupMember f287691d;

    /* renamed from: e */
    public final int f287692e;

    public z4(a5 a5Var, MultiTalkGroupMember multiTalkGroupMember, int i16) {
        this.f287691d = multiTalkGroupMember;
        this.f287692e = i16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return Integer.compare(this.f287692e, ((z4) obj).f287692e);
    }

    public String toString() {
        return this.f287691d + ":" + this.f287692e;
    }
}
