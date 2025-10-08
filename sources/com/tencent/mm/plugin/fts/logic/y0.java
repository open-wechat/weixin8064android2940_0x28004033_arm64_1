package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class y0 extends fs2.s {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ z0 f129507q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var, fs2.t tVar, FTS5SearchFeatureLogic$1 fTS5SearchFeatureLogic$1) {
        super(tVar);
        this.f129507q = z0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "SearchFeatureTask";
    }

    @Override // fs2.c
    public int k() {
        return 12;
    }

    @Override // fs2.s
    public void p(fs2.u uVar) {
        fs2.t tVar = this.f233105n;
        boolean zMoveToFirst = true;
        uVar.f233129d = fs2.q.b(tVar.f233111c, true);
        uVar.f233130e = new ArrayList();
        boolean z16 = uVar.f233129d.f233100b.getBytes(StandardCharsets.UTF_8).length >= 4;
        z0 z0Var = this.f129507q;
        if (z16 && tVar.f233110b == 97) {
            Cursor cursorE = z0Var.f129518g.E(uVar.f233129d, es2.d.f223656c, null, String.valueOf(39), false, false);
            try {
                zMoveToFirst = true ^ cursorE.moveToFirst();
            } finally {
                cursorE.close();
            }
        }
        if (zMoveToFirst) {
            HashSet hashSet = new HashSet();
            Cursor cursorE2 = z0Var.f129518g.E(uVar.f233129d, es2.d.f223656c, tVar.f233116h, null, true, true);
            while (cursorE2.moveToNext()) {
                fs2.x xVar = new fs2.x();
                xVar.c(cursorE2);
                if (!hashSet.contains(Long.valueOf(xVar.f233144d)) && !tVar.f233118j.contains(xVar.f233145e)) {
                    xVar.a();
                    uVar.f233130e.add(xVar);
                    hashSet.add(Long.valueOf(xVar.f233144d));
                }
            }
            cursorE2.close();
            Comparator comparator = tVar.f233120l;
            if (comparator != null) {
                Collections.sort(uVar.f233130e, comparator);
            }
            for (fs2.w wVar : uVar.f233130e) {
                wVar.f233155o = z0Var.f129518g.J((int) wVar.f233144d);
            }
        }
    }
}
