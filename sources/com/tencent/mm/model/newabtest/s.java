package com.tencent.mm.model.newabtest;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.database.SQLiteException;
import ht4.o0;
import rg0.j1;

@cv4.b
/* loaded from: classes8.dex */
public final class s extends bv4.w {

    /* renamed from: e */
    public static final o0 f66303e = new o();

    /* renamed from: d */
    public final oh5.g f66304d = oh5.h.a(q.f66302d);

    public final r4 aa() {
        String string = new rj.v(((r) ((oh5.n) this.f66304d).getValue()).a()).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return r4.H(string.concat("_PluginABTest_NewABTestMMKV"));
    }

    public final void da(com.tencent.mm.storage.e storage) {
        kotlin.jvm.internal.o.g(storage, "storage");
        r4 r4VarAa = aa();
        r4VarAa.clear();
        Cursor all = storage.getAll();
        if (all != null) {
            try {
                if (!all.moveToFirst()) {
                    ai5.b.a(all, null);
                    return;
                }
                com.tencent.mm.storage.c cVar = new com.tencent.mm.storage.c();
                do {
                    try {
                        cVar.convertFrom(all);
                        String str = cVar.field_layerId;
                        if (!(str == null || str.length() == 0)) {
                            fa(cVar, r4VarAa);
                        }
                    } catch (SQLiteException e16) {
                        m2.e("MicroMsg.PluginABTest.NewABTestMMKV", "resetAllExp, convertFrom cursor get exception:" + e16, null);
                    }
                } while (all.moveToNext());
                ai5.b.a(all, null);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    ai5.b.a(all, th6);
                    throw th7;
                }
            }
        }
    }

    public final void fa(com.tencent.mm.storage.c cVar, r4 r4Var) {
        String str = "layer_" + cVar.field_layerId;
        r4Var.putString(str + "_rawXML", cVar.field_rawXML);
        r4Var.putLong(str + "_startTime", cVar.field_startTime);
        r4Var.putLong(str + "_endTime", cVar.field_endTime);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        StringBuilder sb6 = new StringBuilder("onAccountInitialized uin[");
        String string = new rj.v(j1.b().h()).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(']');
        m2.j("MicroMsg.PluginABTest.NewABTestMMKV", sb6.toString(), null);
        com.tencent.mm.storage.e eVarDa = a0.da();
        kotlin.jvm.internal.o.f(eVarDa, "getABTestStorage(...)");
        da(eVarDa);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }
}
