package e24;

import android.database.Cursor;
import com.tencent.mm.storage.y2;
import gl.va;
import ht4.e0;
import nt0.kc;
import rg0.j1;
import v14.v;
import v14.w;

/* loaded from: classes4.dex */
public final class f extends va {
    public static final e0 W = va.initAutoDBInfo(f.class);
    public static final di5.p X = e.f218037d;

    public f() {
        this.field_userName = "";
    }

    @Override // gl.va, ht4.f0
    public void convertFrom(Cursor cu5) {
        kotlin.jvm.internal.o.g(cu5, "cu");
        super.convertFrom(cu5);
    }

    @Override // gl.va, ht4.f0
    public e0 getDBInfo() {
        e0 info = W;
        kotlin.jvm.internal.o.f(info, "info");
        return info;
    }

    public final String getUserName() {
        String field_userName = this.field_userName;
        kotlin.jvm.internal.o.f(field_userName, "field_userName");
        return field_userName;
    }

    public final boolean isValid() {
        if (this.field_syncId != 0) {
            int i16 = this.field_storyPostTime;
            v14.n.f377868a.a();
            if (i16 + 86400 >= kc.e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean y0() {
        if (isValid()) {
            di5.p pVar = X;
            if (((Boolean) ((e) pVar).invoke(Long.valueOf(this.field_readId), Long.valueOf(this.field_syncId))).booleanValue()) {
                v vVar = w.f377876t;
                if (w.f377878v == -1) {
                    w.f377878v = j1.u().d().t(y2.USERINFO_STORY_SNS_ALL_READ_TIME_LONG, 0L);
                }
                if (((Boolean) ((e) pVar).invoke(Long.valueOf(w.f377878v), Long.valueOf(this.field_updateTime))).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }
}
