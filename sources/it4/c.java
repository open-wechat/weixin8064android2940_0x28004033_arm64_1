package it4;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public final class c {

    /* renamed from: a */
    public final f0 f272414a;

    /* renamed from: b */
    public final boolean f272415b;

    /* renamed from: c */
    public final kt4.c f272416c;

    /* renamed from: d */
    public final kt4.e f272417d;

    /* renamed from: e */
    public final String f272418e;

    public c(f0 item, boolean z16, kt4.c cVar, kt4.e eVar, String str) {
        o.g(item, "item");
        this.f272414a = item;
        this.f272415b = z16;
        this.f272416c = cVar;
        this.f272417d = eVar;
        this.f272418e = str;
    }

    public final long a(i0 i0Var) {
        kt4.c cVar;
        f0 f0Var = this.f272414a;
        e0 dBInfo = f0Var.getDBInfo();
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (!(contentValuesConvertTo.size() > 0)) {
            contentValuesConvertTo = null;
        }
        Object obj = contentValuesConvertTo != null ? contentValuesConvertTo.get(dBInfo.f264826b) : null;
        String str = this.f272418e;
        if (i0Var == null || contentValuesConvertTo == null) {
            m2.j(str != null ? str : "MicroMsg.Mvvm.InsertExecutor", "insert table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
            return -1L;
        }
        long jG = this.f272415b ? i0Var.g(f0Var.getTableName(), dBInfo.f264826b, contentValuesConvertTo) : i0Var.c(f0Var.getTableName(), dBInfo.f264826b, contentValuesConvertTo);
        if (jG > 0) {
            f0Var.systemRowid = jG;
            kt4.e eVar = this.f272417d;
            if (eVar != null && (cVar = this.f272416c) != null) {
                eVar.notifyAny(cVar);
            }
        }
        if (jG > 0) {
            if (!(str == null || n0.K(str))) {
                m2.j(str, "insert table:" + f0Var.getTableName() + " success primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
            }
        }
        if (jG <= 0) {
            m2.e(str != null ? str : "MicroMsg.Mvvm.InsertExecutor", "insert resultRowId" + jG + " table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
        }
        return jG;
    }
}
