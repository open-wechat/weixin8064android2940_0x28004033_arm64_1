package gm1;

import gl.u8;

/* loaded from: classes4.dex */
public class r0 extends u8 {

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f254509p = u8.initAutoDBInfo(r0.class);

    public boolean equals(Object obj) {
        return (obj instanceof r0) && this.field_cardUserId == ((r0) obj).field_cardUserId;
    }

    @Override // gl.u8, ht4.f0
    public ht4.e0 getDBInfo() {
        return f254509p;
    }

    public int hashCode() {
        String str = this.field_cardUserId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
