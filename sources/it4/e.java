package it4;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a */
    public final f0 f272423a;

    /* renamed from: b */
    public final kt4.c f272424b;

    /* renamed from: c */
    public final kt4.e f272425c;

    /* renamed from: d */
    public final String f272426d;

    public e(f0 item, kt4.c cVar, kt4.e eVar, String str) {
        o.g(item, "item");
        this.f272423a = item;
        this.f272424b = cVar;
        this.f272425c = eVar;
        this.f272426d = str;
    }

    public final int a(i0 i0Var) {
        kt4.e eVar;
        kt4.c cVar;
        f0 f0Var = this.f272423a;
        e0 dBInfo = f0Var.getDBInfo();
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (!(contentValuesConvertTo.size() > 0)) {
            contentValuesConvertTo = null;
        }
        Object obj = contentValuesConvertTo != null ? contentValuesConvertTo.get(dBInfo.f264826b) : null;
        String str = this.f272426d;
        if (i0Var == null || contentValuesConvertTo == null || obj == null) {
            m2.j(str != null ? str : "MicroMsg.Mvvm.UpdateExecutor", "update table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
            return 0;
        }
        int iE = i0Var.e(f0Var.getTableName(), contentValuesConvertTo, dBInfo.f264826b + " = ?", new String[]{obj.toString()});
        if (iE > 0 && (eVar = this.f272425c) != null && (cVar = this.f272424b) != null) {
            eVar.notifyAny(cVar);
        }
        if (iE > 0) {
            if (!(str == null || n0.K(str))) {
                m2.j(str, "update table:" + f0Var.getTableName() + " success primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
            }
        }
        if (iE <= 0) {
            m2.e(str != null ? str : "MicroMsg.Mvvm.UpdateExecutor", "update effectRow:" + iE + " table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
        }
        return iE;
    }
}
