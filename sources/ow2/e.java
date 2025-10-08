package ow2;

import dw2.c0;
import gl.i5;
import ht4.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e extends i5 implements c0 {

    /* renamed from: t */
    public static final e0 f322745t = i5.initAutoDBInfo(e.class);

    public String D0() {
        String field_sessionId = this.field_sessionId;
        o.f(field_sessionId, "field_sessionId");
        return field_sessionId;
    }

    public String E0() {
        String field_talker = this.field_talker;
        o.f(field_talker, "field_talker");
        return field_talker;
    }

    @Override // gl.i5, ht4.f0
    public e0 getDBInfo() {
        return f322745t;
    }

    public String toString() {
        return "GameLifeSessionInfo(self:" + this.field_selfUserName + " talker:" + this.field_talker + " sessionId:" + this.field_sessionId + ')';
    }

    public String y0() {
        String field_selfUserName = this.field_selfUserName;
        o.f(field_selfUserName, "field_selfUserName");
        return field_selfUserName;
    }
}
