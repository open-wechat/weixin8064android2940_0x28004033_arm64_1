package com.tencent.mm.plugin.shake.ui;

import android.database.Cursor;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.n8;

/* loaded from: classes9.dex */
public abstract class f1 {
    public static String a() {
        eq3.u uVarSa = eq3.h0.sa();
        uVarSa.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = uVarSa.f223181d.a("SELECT * FROM " + uVarSa.getTableName() + " where status != 1", null, 2);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                eq3.t tVar = new eq3.t();
                tVar.convertFrom(cursorA);
                arrayList.add(tVar);
            }
            cursorA.close();
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb6.append(((eq3.t) it.next()).field_reserved1);
            sb6.append("|");
        }
        return sb6.toString();
    }

    public static void b(ImageView imageView, String str, int i16, boolean z16) {
        String str2;
        if (imageView == null) {
            return;
        }
        imageView.setImageBitmap(null);
        if (x8.K0(str)) {
            return;
        }
        wu0.f fVar = new wu0.f();
        if (rg0.j1.a()) {
            if (eq3.h0.f223130q == null) {
                r6 r6Var = new r6(n8.b().g());
                eq3.h0.f223130q = r6Var;
                r6Var.H();
            }
            str2 = String.format("%s/Sk_%s", n8.b().g(), rj.k.g(str.getBytes()));
        } else {
            str2 = "";
        }
        fVar.f417285f = str2;
        fVar.f417281b = true;
        fVar.f417298s = true;
        fVar.f417299t = z16;
        if (i16 != 0) {
            fVar.f417296q = i16;
        }
        vu0.a.b().h(str, imageView, fVar.a());
    }
}
