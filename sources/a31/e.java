package a31;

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

/* loaded from: classes9.dex */
public class e extends s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g f877q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, t tVar) {
        super(tVar);
        this.f877q = gVar;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchWeAppTask";
    }

    @Override // fs2.c
    public int k() {
        return 21;
    }

    @Override // fs2.s
    public void p(u uVar) {
        t tVar = this.f233105n;
        uVar.f233129d = q.b(tVar.f233111c, true);
        uVar.f233130e = new ArrayList();
        HashSet hashSet = new HashSet();
        Cursor cursorE = this.f877q.f881f.E(uVar.f233129d, es2.d.f223657d, tVar.f233116h, null, true, true);
        while (cursorE.moveToNext()) {
            try {
                x xVar = new x();
                xVar.c(cursorE);
                if (!hashSet.contains(Long.valueOf(xVar.f233144d)) && !tVar.f233118j.contains(xVar.f233145e)) {
                    xVar.a();
                    uVar.f233130e.add(xVar);
                    hashSet.add(Long.valueOf(xVar.f233144d));
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    cursorE.close();
                    throw th7;
                }
            }
        }
        cursorE.close();
        Comparator comparator = tVar.f233120l;
        if (comparator != null) {
            Collections.sort(uVar.f233130e, comparator);
        }
    }
}
