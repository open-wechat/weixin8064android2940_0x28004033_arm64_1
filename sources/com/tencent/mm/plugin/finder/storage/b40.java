package com.tencent.mm.plugin.finder.storage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class b40 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f119382e = {ht4.l0.getCreateSQLs(a40.f119333x, "FinderLocalOperation")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f119383d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b40(ht4.i0 db6) {
        super(db6, a40.f119333x, "FinderLocalOperation", gl.o4.f251452n);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = a40.f119333x;
        this.f119383d = db6;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        a40 item = (a40) f0Var;
        kotlin.jvm.internal.o.g(item, "item");
        boolean zInsert = super.insert(item);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLocalOperationStorage", "insert " + item.field_localId + ", ret:" + zInsert, null);
        return zInsert;
    }

    public final List x0() {
        ArrayList arrayList = new ArrayList();
        Cursor cursorJ = this.f119383d.j("select * from FinderLocalOperation", null);
        if (cursorJ != null) {
            while (cursorJ.moveToNext()) {
                a40 a40Var = new a40();
                a40Var.convertFrom(cursorJ);
                arrayList.add(a40Var);
            }
            cursorJ.close();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLocalOperationStorage", "getAllData size:" + arrayList.size(), null);
        return arrayList;
    }
}
