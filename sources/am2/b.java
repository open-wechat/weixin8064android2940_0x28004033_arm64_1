package am2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f4439d;

    public b(c cVar) {
        this.f4439d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        fm2.a aVar;
        c cVar = this.f4439d;
        cVar.getClass();
        defpackage.t tVarA = defpackage.t.f360018f.a();
        ah0.c cVar2 = new ah0.c("getRecentAction");
        String str = tVarA.f360023e + " WHERE actionType = 1 and state == 1 ORDER BY postTime DESC limit 1";
        Cursor cursorA = tVarA.f360022d.a(str, null, 2);
        m2.j("MicroMsg.TextStatus.TextStatusActionStorage", "getRecentAction " + cVar2 + ' ' + str, null);
        try {
            if (cursorA.moveToFirst()) {
                do {
                    aVar = new fm2.a();
                    aVar.convertFrom(cursorA);
                } while (cursorA.moveToNext());
            } else {
                aVar = null;
            }
            ai5.b.a(cursorA, null);
            m2.j("MicroMsg.TextStatus.TextStatusActionStorage", "getRecentAction " + aVar, null);
            if (aVar != null) {
                cVar.f4441a.b(new d(aVar, aVar.M), new a(cVar));
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(cursorA, th6);
                throw th7;
            }
        }
    }
}
