package xh3;

import android.content.ContentValues;
import android.database.Cursor;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class h extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f423861e;

    /* renamed from: f, reason: collision with root package name */
    public static final String f423862f;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f423863d;

    static {
        ht4.e0 e0Var = g.f423860y0;
        String str = g.f423858l1;
        f423861e = new String[]{l0.getCreateSQLs(e0Var, str)};
        f423862f = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i0 db6) {
        super(db6, g.f423860y0, g.f423858l1, g.f423859p1);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = g.f423860y0;
        this.f423863d = db6;
    }

    public final int G0(String taskId, g editorData) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(editorData, "editorData");
        ContentValues contentValuesConvertTo = editorData.convertTo();
        contentValuesConvertTo.remove("rowid");
        return this.f423863d.e(f423862f, contentValuesConvertTo, "taskId=?", new String[]{taskId});
    }

    public final g x0(String taskId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        String str = String.format("select * from %s where %s=\"%s\"", Arrays.copyOf(new Object[]{f423862f, "taskId", taskId}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        if (cursorRawQuery != null) {
            try {
                if (cursorRawQuery.moveToFirst()) {
                    g gVar = new g();
                    gVar.convertFrom(cursorRawQuery);
                    ai5.b.a(cursorRawQuery, null);
                    return gVar;
                }
                ai5.b.a(cursorRawQuery, null);
            } finally {
            }
        }
        return null;
    }
}
