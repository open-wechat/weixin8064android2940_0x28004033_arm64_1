package hw2;

import android.database.Cursor;
import gl.g5;
import ht4.i0;
import ht4.l0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public final class a0 extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f265400e = {l0.getCreateSQLs(m.C, "GameLifeContact")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f265401d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(i0 storage) {
        super(storage, m.C, "GameLifeContact", g5.f249631p);
        kotlin.jvm.internal.o.g(storage, "storage");
        ht4.e0 e0Var = m.C;
        this.f265401d = storage;
    }

    public final m x0(String username) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m mVar;
        kotlin.jvm.internal.o.g(username, "username");
        Cursor cursorA = this.f265401d.a("SELECT *, rowid FROM GameLifeContact WHERE username = " + xu4.a0.q(username), null, 2);
        boolean z16 = false;
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    z16 = true;
                }
            } finally {
            }
        }
        if (z16) {
            mVar = new m();
            mVar.convertFrom(cursorA);
        } else {
            mVar = null;
        }
        ai5.b.a(cursorA, null);
        return mVar;
    }
}
