package com.tencent.mm.ui.contact;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LinkedList f193696d;

    /* renamed from: e */
    public final /* synthetic */ e f193697e;

    public c(e eVar, LinkedList linkedList) {
        this.f193697e = eVar;
        this.f193696d = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
        e eVar = this.f193697e;
        Cursor cursorA = ((com.tencent.mm.storage.o3) h7VarR).A(eVar.f193745w, eVar.f193746x, eVar.f193747y, this.f193696d, eVar.C(), eVar.K);
        if (cursorA != null) {
            try {
                if (cursorA instanceof yu4.g) {
                    ArrayList arrayList = new ArrayList();
                    yu4.e eVar2 = ((yu4.g) cursorA).f439815f[0];
                    int position = eVar2.getPosition();
                    while (eVar2.moveToNext()) {
                        com.tencent.mm.storage.g gVar = new com.tencent.mm.storage.g();
                        gVar.a(eVar2);
                        arrayList.add(gVar.e());
                    }
                    eVar2.moveToPosition(position);
                    ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
                    List list = v14.i.f377854a;
                    ot4.d.b(v14.h.f377852d, "FavourUserChecker_StoryStateChecker");
                }
            } finally {
                cursorA.close();
            }
        }
        if (cursorA != null) {
        }
    }
}
