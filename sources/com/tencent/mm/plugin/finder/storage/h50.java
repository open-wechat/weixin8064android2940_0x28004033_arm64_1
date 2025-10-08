package com.tencent.mm.plugin.finder.storage;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class h50 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f119751e = {ht4.l0.getCreateSQLs(sf2.f4.f355351p, "FinderOrAliasDeletingInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f119752d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h50(ht4.i0 db6) {
        super(db6, sf2.f4.f355351p, "FinderOrAliasDeletingInfo", gl.s4.f252416g);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = sf2.f4.f355351p;
        this.f119752d = db6;
    }

    public final LinkedList x0() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOrAliasDeletingInfoStorage", "getAllDeletingInfo", null);
        LinkedList linkedList = new LinkedList();
        Cursor cursorJ = this.f119752d.j("select * , rowid from FinderOrAliasDeletingInfo", null);
        while (cursorJ.moveToNext()) {
            try {
                sf2.f4 f4Var = new sf2.f4();
                f4Var.convertFrom(cursorJ);
                linkedList.add(f4Var);
            } finally {
            }
        }
        ai5.b.a(cursorJ, null);
        return linkedList;
    }
}
