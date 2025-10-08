package dl2;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.finder.storage.i50;
import com.tencent.mm.plugin.finder.storage.nd0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import gl.w3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;
import lt4.i0;
import wq4.ag2;
import wq4.ew0;
import wq4.nu0;

/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: a */
    public static final d0 f214826a = new d0();

    /* renamed from: b */
    public static final ConcurrentHashMap f214827b = new ConcurrentHashMap();

    public final int a(long j16) {
        f214827b.remove(Long.valueOf(j16));
        i50 i50Var = (i50) ((oh5.n) ((w6) n0.c(w6.class)).G).getValue();
        lt4.h0 h0VarI = w3.f253288h.i(Long.valueOf(j16));
        i0 i0Var = w3.f253287g;
        i0Var.getClass();
        if (i0Var instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        lt4.e eVar = (lt4.e) h0VarI;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        String table = i0Var.f300486a;
        kotlin.jvm.internal.o.g(table, "table");
        ht4.i0 i0Var2 = i50Var.f119807d;
        if (i0Var2 != null) {
            return i0Var2.delete(table, strC, strArrE);
        }
        return -1;
    }

    public final nd0 b(long j16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (j16 == 0) {
            return null;
        }
        Cursor cursorRawQuery = ((i50) ((oh5.n) ((w6) n0.c(w6.class)).G).getValue()).rawQuery("SELECT rowid, * FROM FinderCourseInfo WHERE topic_id = " + j16, new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToNext()) {
                    nd0 nd0Var = new nd0();
                    nd0Var.convertFrom(cursorRawQuery);
                    ai5.b.a(cursorRawQuery, null);
                    return nd0Var;
                }
                ai5.b.a(cursorRawQuery, null);
            } finally {
            }
        }
        return null;
    }

    public final boolean c(nd0 paidCollectionInfo) {
        kotlin.jvm.internal.o.g(paidCollectionInfo, "paidCollectionInfo");
        f214827b.remove(Long.valueOf(paidCollectionInfo.field_topic_id));
        boolean zReplace = ((i50) ((oh5.n) ((w6) n0.c(w6.class)).G).getValue()).replace(paidCollectionInfo);
        m2.j("Finder.FinderPaidCollectionLogic", "replaceCollection:new course id=" + paidCollectionInfo.field_topic_id + " success=" + zReplace, null);
        return zReplace;
    }

    public final qi2.m d(nu0 courseInfo) {
        kotlin.jvm.internal.o.g(courseInfo, "courseInfo");
        ag2 ag2Var = new ag2();
        ag2Var.set(0, courseInfo);
        return new qi2.m(ag2Var);
    }

    public final nd0 e(nu0 courseInfo) {
        kotlin.jvm.internal.o.g(courseInfo, "courseInfo");
        nd0 nd0Var = new nd0();
        nd0Var.field_topic_id = courseInfo.getLong(0);
        nd0Var.field_courseInfo = courseInfo;
        nd0Var.field_dramaInfo = new ew0();
        return nd0Var;
    }
}
