package am2;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f4449d;

    public g(h hVar) {
        this.f4449d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        fm2.c cVar;
        h hVar = this.f4449d;
        hVar.getClass();
        fm2.h hVarA = fm2.h.f231783f.a();
        ah0.c cVar2 = new ah0.c("getRecentAction");
        String str = hVarA.f231788e + " WHERE actionType = 1 and state == 1 ORDER BY postTime DESC limit 1";
        Cursor cursorA = hVarA.f231787d.a(str, null, 2);
        m2.j("MicroMsg.MusicUni.UniActionStorage", "getRecentAction " + cVar2 + ' ' + str, null);
        try {
            if (cursorA.moveToFirst()) {
                do {
                    cVar = new fm2.c();
                    cVar.convertFrom(cursorA);
                } while (cursorA.moveToNext());
            } else {
                cVar = null;
            }
            ai5.b.a(cursorA, null);
            m2.j("MicroMsg.MusicUni.UniActionStorage", "getRecentAction " + cVar, null);
            if (cVar != null) {
                hVar.f4451a.b(new i(cVar, cVar.P), new f(hVar));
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
