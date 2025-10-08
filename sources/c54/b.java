package c54;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.List;
import kotlin.jvm.internal.o;
import lt4.d0;
import ph5.b0;
import y44.e;

/* loaded from: classes9.dex */
public final class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f19698e = {l0.getCreateSQLs(e.P, "TextStatusGreetingItem")};

    /* renamed from: f, reason: collision with root package name */
    public static final String f19699f = "markUnread";

    /* renamed from: d, reason: collision with root package name */
    public final i0 f19700d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(i0 db6) {
        super(db6, e.P, "TextStatusGreetingItem", null);
        o.g(db6, "db");
        e0 e0Var = e.P;
        this.f19700d = db6;
    }

    public static int x0(b bVar, int i16, int i17, Object obj) {
        Cursor cursorJ = bVar.f19700d.j("select count(rowid) from TextStatusGreetingItem where Read != 1 ", null);
        o.f(cursorJ, "rawQuery(...)");
        int i18 = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
        cursorJ.close();
        return i18;
    }

    public final e G0() {
        lt4.i0 TABLE = g64.d.f236329t;
        o.f(TABLE, "TABLE");
        d0 d0VarI = TABLE.i();
        d0VarI.f300467f = b0.c(g64.d.f236330u.u());
        d0VarI.c(1, 0);
        return (e) d0VarI.a().o(this.f19700d, e.class);
    }

    public final List y9(int i16, int i17) {
        m2.j("MicroMsg.TextStatus.TextStatusGreetingItemStorage", "query() called with: offset = " + i16 + ", nextCount = " + i17, null);
        d0 d0VarI = g64.d.f236329t.i();
        d0VarI.f300467f = b0.c(g64.d.f236330u.u());
        d0VarI.c(i17, i16);
        return d0VarI.a().k(this.f19700d, e.class);
    }
}
