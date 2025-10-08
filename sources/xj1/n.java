package xj1;

import android.database.Cursor;
import gl.d1;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class n extends l0 {

    /* renamed from: g */
    public static final m f424079g = new m(null);

    /* renamed from: h */
    public static final String[] f424080h;

    /* renamed from: d */
    public final i0 f424081d;

    /* renamed from: e */
    public final ConcurrentHashMap f424082e;

    /* renamed from: f */
    public final ConcurrentHashMap f424083f;

    static {
        e0 e0Var = l.f424078v;
        f424080h = new String[]{l0.getCreateSQLs(l.f424078v, "BizFansSessionInfo")};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i0 db6) {
        super(db6, l.f424078v, "BizFansSessionInfo", d1.f248843m);
        kotlin.jvm.internal.o.g(db6, "db");
        e0 e0Var = l.f424078v;
        this.f424081d = db6;
        this.f424082e = new ConcurrentHashMap();
        this.f424083f = new ConcurrentHashMap();
    }

    public String G0(String str) {
        String str2 = x0(str).field_talker;
        return str2 == null ? "" : str2;
    }

    public l x0(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (str == null || str.length() == 0) {
            return new l();
        }
        ConcurrentHashMap concurrentHashMap = this.f424083f;
        l lVar = (l) concurrentHashMap.get(str);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l();
        Cursor cursorJ = this.f424081d.j("select * , rowid from BizFansSessionInfo where sessionId = '" + str + "' ", null);
        try {
            if (cursorJ.moveToFirst()) {
                lVar2.convertFrom(cursorJ);
            }
            ai5.b.a(cursorJ, null);
            if (lVar2.systemRowid > 0) {
                concurrentHashMap.put(str, lVar2);
                this.f424082e.put(lVar2.field_talker + '_' + lVar2.field_senderUserName, lVar2);
            }
            return lVar2;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(cursorJ, th6);
                throw th7;
            }
        }
    }
}
