package com.tencent.mm.chatroom.ui;

import android.content.ContentValues;

/* loaded from: classes7.dex */
public final class r5 {
    public r5(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String str) {
        if (str != null) {
            lt4.i0 i0Var = gl.o9.f251533o;
            ContentValues contentValues = new ContentValues();
            contentValues.put("read", (Integer) 1);
            lt4.h0 h0VarJ = gl.o9.f251535q.j(str);
            lt4.c1 c1VarJ = gl.o9.f251533o.j(contentValues);
            c1VarJ.b(h0VarJ);
            c1VarJ.a().f(rg0.j1.u().f345459f);
            ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().doNotify(str);
        }
    }
}
