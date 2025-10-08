package iw2;

import gl.h5;
import ht4.e0;

/* loaded from: classes9.dex */
public final class i extends h5 {
    public static final e0 I = h5.initAutoDBInfo(i.class);
    public hw2.m F;
    public CharSequence G;
    public String H;

    public final boolean D0() {
        return kotlin.jvm.internal.o.b(this.field_sessionId, "@gamelifehistory");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.gamelife.conversation.GameLifeConversation");
        return kotlin.jvm.internal.o.b(this.field_sessionId, ((i) obj).field_sessionId);
    }

    @Override // gl.h5, ht4.f0
    public e0 getDBInfo() {
        return I;
    }

    public int hashCode() {
        String str = this.field_sessionId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "GameLifeConversation(talker:" + this.field_talker + " sessionId:" + this.field_sessionId + " self:" + this.field_selfUserName + " nickname:" + this.H + ')';
    }

    public final long y0() {
        return D0() ? 103L : 101L;
    }
}
