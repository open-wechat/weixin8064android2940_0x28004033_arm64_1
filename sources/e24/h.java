package e24;

import gl.r7;
import ht4.e0;

/* loaded from: classes4.dex */
public final class h extends r7 {

    /* renamed from: q */
    public static final e0 f218046q = r7.initAutoDBInfo(j.class);

    /* renamed from: p */
    public j f218047p = new j();

    @Override // gl.r7, ht4.f0
    public e0 getDBInfo() {
        e0 info = f218046q;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("StoryHistoryInfo[localId:");
        j jVar = this.f218047p;
        sb6.append(jVar != null ? Integer.valueOf((int) jVar.systemRowid) : null);
        sb6.append(" date:");
        sb6.append(y0());
        sb6.append(" count:");
        sb6.append(this.field_count);
        sb6.append(']');
        return sb6.toString();
    }

    public final String y0() {
        String field_date = this.field_date;
        kotlin.jvm.internal.o.f(field_date, "field_date");
        return field_date;
    }
}
