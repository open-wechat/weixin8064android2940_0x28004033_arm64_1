package im4;

import android.database.Cursor;
import fs2.q;
import fs2.s;
import fs2.t;
import fs2.u;
import fs2.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b extends s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c f271069q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, t tVar) {
        super(tVar);
        this.f271069q = cVar;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchWeShopTask";
    }

    @Override // fs2.c
    public int k() {
        return 49;
    }

    @Override // fs2.s
    public void p(u ftsResult) {
        o.g(ftsResult, "ftsResult");
        t tVar = this.f233105n;
        ftsResult.f233129d = q.b(tVar.f233111c, true);
        ftsResult.f233130e = new ArrayList();
        HashSet hashSet = new HashSet();
        i iVar = this.f271069q.f271071f;
        Cursor cursorE = iVar != null ? iVar.E(ftsResult.f233129d, es2.d.f223660g, tVar.f233116h, null, true, true) : null;
        if (cursorE != null) {
            while (cursorE.moveToNext()) {
                try {
                    x xVar = new x();
                    xVar.c(cursorE);
                    if (!hashSet.contains(Long.valueOf(xVar.f233144d)) && !tVar.f233118j.contains(xVar.f233145e)) {
                        xVar.a();
                        ftsResult.f233130e.add(xVar);
                        hashSet.add(Long.valueOf(xVar.f233144d));
                    }
                } finally {
                    cursorE.close();
                }
            }
        }
        if (cursorE != null) {
        }
        Comparator comparator = tVar.f233120l;
        if (comparator != null) {
            Collections.sort(ftsResult.f233130e, comparator);
        }
    }
}
