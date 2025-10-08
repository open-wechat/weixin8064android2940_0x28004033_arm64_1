package ia3;

import android.database.Cursor;
import ht4.i0;
import ht4.l0;
import mn0.i;
import on0.f;
import rj.j;

/* loaded from: classes6.dex */
public class d extends l0 {

    /* renamed from: d */
    public final j f268931d;

    /* renamed from: e */
    public final i0 f268932e;

    public d(i0 i0Var) {
        super(i0Var, c.f268930z, "PieceMusicInfo", null);
        this.f268932e = i0Var;
        this.f268931d = new i(20);
    }

    public c x0(String str) {
        j jVar = this.f268931d;
        if (((f) jVar).get(str) != null) {
            return (c) ((f) jVar).get(str);
        }
        Cursor cursorA = this.f268932e.a(String.format("Select * From PieceMusicInfo Where musicId=?", new Object[0]), new String[]{str}, 2);
        if (cursorA == null || !cursorA.moveToFirst()) {
            if (cursorA == null) {
                return null;
            }
            cursorA.close();
            return null;
        }
        c cVar = new c();
        cVar.convertFrom(cursorA);
        cursorA.close();
        ((f) jVar).put(str, cVar);
        return cVar;
    }
}
