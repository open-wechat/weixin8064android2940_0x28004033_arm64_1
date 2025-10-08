package fz4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.n8;
import rn0.q;
import s53.e0;

/* loaded from: classes7.dex */
public final class j implements n {

    /* renamed from: a, reason: collision with root package name */
    public final String f234439a;

    /* renamed from: b, reason: collision with root package name */
    public final int f234440b;

    /* renamed from: c, reason: collision with root package name */
    public final int f234441c;

    /* renamed from: d, reason: collision with root package name */
    public final String f234442d;

    /* renamed from: e, reason: collision with root package name */
    public Cursor f234443e;

    /* renamed from: f, reason: collision with root package name */
    public final long f234444f;

    public j(String talker, int i16, int i17, String templateId) {
        o.g(talker, "talker");
        o.g(templateId, "templateId");
        this.f234439a = talker;
        this.f234440b = i16;
        this.f234441c = i17;
        this.f234442d = templateId;
        boolean z16 = x8.f182599a;
        this.f234444f = System.currentTimeMillis() - 31536000000L;
    }

    @Override // fz4.n
    public int a() {
        return this.f234441c;
    }

    @Override // fz4.n
    public void b(hy4.n nVar) {
        e0 e0VarV = n8.b().v();
        Cursor cursorG4 = ((k8) e0VarV).G4(this.f234439a, this.f234440b, this.f234444f);
        o.f(cursorG4, "getInitCursor(...)");
        this.f234443e = cursorG4;
        if (nVar != null) {
            nVar.next();
        }
    }

    @Override // fz4.n
    public void c(List list, m success) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o.g(success, "success");
        Cursor cursor = this.f234443e;
        if (cursor == null) {
            o.o("cursor");
            throw null;
        }
        try {
            if (cursor == null) {
                o.o("cursor");
                throw null;
            }
            cursor.moveToFirst();
            while (true) {
                Cursor cursor2 = this.f234443e;
                if (cursor2 == null) {
                    o.o("cursor");
                    throw null;
                }
                if (cursor2.isAfterLast()) {
                    ai5.b.a(cursor, null);
                    ((hy4.e) success).a();
                    return;
                }
                i8 i8Var = new i8();
                Cursor cursor3 = this.f234443e;
                if (cursor3 == null) {
                    o.o("cursor");
                    throw null;
                }
                i8Var.convertFrom(cursor3);
                boolean z16 = false;
                if (i8Var.Z2()) {
                    q qVarU = q.u(i8Var.j());
                    if (o.b(qVarU != null ? qVarU.G0 : null, this.f234442d)) {
                        z16 = true;
                    }
                }
                if (z16 && list != null) {
                    list.add(i8Var);
                }
                Cursor cursor4 = this.f234443e;
                if (cursor4 == null) {
                    o.o("cursor");
                    throw null;
                }
                cursor4.moveToNext();
            }
        } finally {
        }
    }

    @Override // fz4.n
    public void close() {
        Cursor cursor = this.f234443e;
        if (cursor != null) {
            cursor.close();
        } else {
            o.o("cursor");
            throw null;
        }
    }

    @Override // fz4.n
    public long d() {
        return 0L;
    }
}
