package it4;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.f0;
import ht4.i0;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public final f0 f272410a;

    /* renamed from: b */
    public final kt4.c f272411b;

    /* renamed from: c */
    public final kt4.e f272412c;

    /* renamed from: d */
    public final String f272413d;

    public b(f0 item, kt4.c cVar, kt4.e eVar, String str) {
        o.g(item, "item");
        this.f272410a = item;
        this.f272411b = cVar;
        this.f272412c = eVar;
        this.f272413d = str;
    }

    public final int a(i0 i0Var) {
        kt4.e eVar;
        kt4.c cVar;
        f0 f0Var = this.f272410a;
        e0 dBInfo = f0Var.getDBInfo();
        Object primaryKeyValue = f0Var.getPrimaryKeyValue();
        String str = this.f272413d;
        if (i0Var == null || primaryKeyValue == null) {
            m2.j(str != null ? str : "MicroMsg.Mvvm.DeleteExecutor", "delete table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + primaryKeyValue, null);
            return -1;
        }
        int iDelete = i0Var.delete(f0Var.getTableName(), dBInfo.f264826b + " = ?", new String[]{primaryKeyValue.toString()});
        if (iDelete > 0 && (eVar = this.f272412c) != null && (cVar = this.f272411b) != null) {
            eVar.notifyAny(cVar);
        }
        if (iDelete > 0) {
            if (!(str == null || n0.K(str))) {
                m2.j(str, "delete table:" + f0Var.getTableName() + " success primaryKey:" + dBInfo.f264826b + " value:" + primaryKeyValue, null);
            }
        }
        if (iDelete <= 0) {
            m2.e(str != null ? str : "MicroMsg.Mvvm.DeleteExecutor", "delete effectRow:" + iDelete + " table:" + f0Var.getTableName() + " fail primaryKey:" + dBInfo.f264826b + " value:" + primaryKeyValue, null);
        }
        return iDelete;
    }
}
