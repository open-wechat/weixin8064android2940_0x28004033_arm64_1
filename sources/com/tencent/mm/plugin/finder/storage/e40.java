package com.tencent.mm.plugin.finder.storage;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class e40 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f119570e = {ht4.l0.getCreateSQLs(sf2.d3.f355311y1, "FinderMediaCacheInfoV4")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f119571d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e40(ht4.i0 db6) {
        super(db6, sf2.d3.f355311y1, "FinderMediaCacheInfoV4", gl.q4.I);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = sf2.d3.f355311y1;
        this.f119571d = db6;
    }

    public final sf2.d3 G0(String mediaId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        sf2.d3 d3Var = new sf2.d3();
        d3Var.field_mediaId = mediaId;
        Cursor cursorJ = this.f119571d.j("select *, rowid from FinderMediaCacheInfoV4  where mediaId = '" + mediaId + "' ", null);
        if (cursorJ != null) {
            try {
                if (cursorJ.moveToFirst()) {
                    d3Var.convertFrom(cursorJ);
                }
                ai5.b.a(cursorJ, null);
                f0Var = oh5.f0.f319900a;
            } finally {
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderMediaCacheStorage", "getByMediaId mediaId:" + mediaId + ", cursor is null.", null);
        }
        return d3Var;
    }

    public final LinkedList O0(String originMediaId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(originMediaId, "originMediaId");
        LinkedList linkedList = new LinkedList();
        Cursor cursorJ = this.f119571d.j("select *, rowid from FinderMediaCacheInfoV4  where originMediaId = '" + originMediaId + "' ", null);
        if (cursorJ != null) {
            try {
                cursorJ.moveToFirst();
                while (!cursorJ.isAfterLast()) {
                    sf2.d3 d3Var = new sf2.d3();
                    d3Var.convertFrom(cursorJ);
                    linkedList.add(d3Var);
                    cursorJ.moveToNext();
                }
                ai5.b.a(cursorJ, null);
            } finally {
            }
        }
        return linkedList;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public boolean insert(sf2.d3 item) {
        kotlin.jvm.internal.o.g(item, "item");
        return super.insert(item);
    }

    public final boolean S0(String mediaId) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        Cursor cursorJ = this.f119571d.j("select *, rowid from FinderMediaCacheInfoV4  where mediaId = '" + mediaId + "' ", null);
        if (cursorJ != null) {
            try {
                z = cursorJ.getCount() > 0;
                ai5.b.a(cursorJ, null);
            } finally {
            }
        }
        return z;
    }

    public final boolean d1(sf2.d3 item) {
        kotlin.jvm.internal.o.g(item, "item");
        ContentValues contentValuesConvertTo = item.convertTo();
        contentValuesConvertTo.remove("rowid");
        String tableName = getTableName();
        String[] strArr = new String[1];
        String asString = contentValuesConvertTo.getAsString("mediaId");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (asString == null) {
            asString = "";
        }
        strArr[0] = asString;
        boolean z17 = this.f119571d.e(tableName, contentValuesConvertTo, "mediaId = ?", strArr) > 0;
        if (z17) {
            doNotify();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderMediaCacheStorage", "[update] failure. " + item.field_mediaId, null);
        }
        return z17;
    }

    public final LinkedList x0(long j16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        LinkedList linkedList = new LinkedList();
        Cursor cursorJ = this.f119571d.j("select *, rowid from FinderMediaCacheInfoV4  where feedId = '" + j16 + "' ", null);
        if (cursorJ != null) {
            try {
                cursorJ.moveToFirst();
                while (!cursorJ.isAfterLast()) {
                    sf2.d3 d3Var = new sf2.d3();
                    d3Var.convertFrom(cursorJ);
                    linkedList.add(d3Var);
                    cursorJ.moveToNext();
                }
                ai5.b.a(cursorJ, null);
            } finally {
            }
        }
        return linkedList;
    }
}
