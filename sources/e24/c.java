package e24;

import android.database.Cursor;
import gl.ua;
import ht4.e0;

/* loaded from: classes4.dex */
public final class c extends ua {

    /* renamed from: x */
    public static final e0 f218035x = ua.initAutoDBInfo(c.class);

    @Override // gl.ua, ht4.f0
    public void convertFrom(Cursor cu5) {
        kotlin.jvm.internal.o.g(cu5, "cu");
        super.convertFrom(cu5);
    }

    @Override // gl.ua, ht4.f0
    public e0 getDBInfo() {
        e0 info = f218035x;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public String toString() {
        return this.field_timeStamp + ", " + this.systemRowid + ", " + this.field_mixFlag;
    }
}
