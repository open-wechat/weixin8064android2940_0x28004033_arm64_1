package it4;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a */
    public final f0 f272419a;

    /* renamed from: b */
    public final kt4.c f272420b;

    /* renamed from: c */
    public final kt4.e f272421c;

    /* renamed from: d */
    public final String f272422d;

    public d(f0 item, kt4.c cVar, kt4.e eVar, String str) {
        o.g(item, "item");
        this.f272419a = item;
        this.f272420b = cVar;
        this.f272421c = eVar;
        this.f272422d = str;
    }

    public final long a(i0 i0Var) {
        kt4.e eVar;
        kt4.c cVar;
        f0 f0Var = this.f272419a;
        e0 dBInfo = f0Var.getDBInfo();
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (!(contentValuesConvertTo.size() > 0)) {
            contentValuesConvertTo = null;
        }
        Object obj = contentValuesConvertTo != null ? contentValuesConvertTo.get(dBInfo.f264826b) : null;
        String str = this.f272422d;
        if (i0Var == null || contentValuesConvertTo == null || obj == null) {
            m2.j(str != null ? str : "MicroMsg.Mvvm.ReplaceExecutor", "replace table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
            return -1L;
        }
        long jD = i0Var.d(f0Var.getTableName(), dBInfo.f264826b, contentValuesConvertTo);
        if (jD > 0 && (eVar = this.f272421c) != null && (cVar = this.f272420b) != null) {
            eVar.notifyAny(cVar);
        }
        if (jD > 0) {
            if (!(str == null || n0.K(str))) {
                m2.j(str, "replace table:" + f0Var.getTableName() + " success primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
            }
        }
        if (jD <= 0) {
            m2.e(str != null ? str : "MicroMsg.Mvvm.ReplaceExecutor", "replace effectRow:" + jD + " table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + obj, null);
        }
        return jD;
    }
}
