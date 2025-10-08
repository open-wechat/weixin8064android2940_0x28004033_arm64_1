package com.tencent.mm.plugin.finder.extension.reddot;

import android.util.Pair;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.wcdb.core.Table;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import wq4.bn3;

/* loaded from: classes9.dex */
public final class d6 {

    /* renamed from: a */
    public static final d6 f99655a = new d6();

    /* renamed from: b */
    public static final List f99656b = ph5.b0.c(new Pair("FinderRedDotHistoryRecordTable", zc0.a.f443467b));

    /* renamed from: c */
    public static final oh5.g f99657c = oh5.h.a(b6.f99613d);

    /* renamed from: d */
    public static final oh5.g f99658d = oh5.h.a(c6.f99633d);

    public final List a() {
        boolean z16;
        try {
            List<T> allObjects = ((Table) ((oh5.n) f99658d).getValue()).getAllObjects();
            kotlin.jvm.internal.o.f(allObjects, "getAllObjects(...)");
            boolean z17 = false;
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append("getAll: ");
                ArrayList arrayList = new ArrayList(ph5.d0.q(allObjects, 10));
                for (T t16 : allObjects) {
                    d6 d6Var = f99655a;
                    kotlin.jvm.internal.o.d(t16);
                    bn3 bn3VarB = d6Var.b(t16);
                    arrayList.add(bn3VarB != null ? z9.e(bn3VarB) : null);
                }
                sb6.append(arrayList);
                com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotHistoryRecordProvider", sb6.toString(), null);
            }
            return allObjects;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotHistoryRecordProvider", "[getAll] e:" + e16.getMessage(), null);
            return ph5.p0.f327427d;
        }
    }

    public final bn3 b(zc0.b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        try {
            if (bVar.f443473c != null) {
                bn3 bn3Var = new bn3();
                bn3Var.parseFrom(bVar.f443473c);
                return bn3Var;
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("toHistoryRecord", e16.toString(), null);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(bn3 historyRecord, int i16) {
        zc0.b bVar;
        boolean z16;
        boolean z17;
        boolean z18;
        oh5.g gVar = f99658d;
        kotlin.jvm.internal.o.g(historyRecord, "historyRecord");
        boolean z19 = false;
        int integer = historyRecord.getInteger(0);
        try {
            bVar = (zc0.b) ((Table) ((oh5.n) gVar).getValue()).getFirstObject(zc0.a.f443468c.eq(integer));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotHistoryRecordProvider", "[get] by businessType:" + integer + ", e:" + e16.getMessage(), null);
            bVar = null;
        }
        if (bVar == null) {
            bVar = new zc0.b();
            bVar.f443471a = historyRecord.getInteger(0);
        }
        bVar.f443472b = i16;
        try {
            bVar.f443473c = historyRecord.toByteArray();
        } catch (IOException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotHistoryRecordProvider", e17.toString(), null);
        }
        try {
            if (bVar.f443471a > 0) {
                if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                    z17 = true;
                } else {
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z17 = false;
                }
                if (z17 || vs4.c.a()) {
                    z18 = true;
                } else {
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    z18 = false;
                }
                if (z18) {
                    StringBuilder sb6 = new StringBuilder("insertOrUpdateHistoryRecord: businessType=");
                    sb6.append(bVar.f443471a);
                    sb6.append(' ');
                    bn3 bn3VarB = b(bVar);
                    sb6.append(bn3VarB != null ? z9.e(bn3VarB) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotHistoryRecordProvider", sb6.toString(), null);
                }
                ((Table) ((oh5.n) gVar).getValue()).insertOrReplaceObject(bVar);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotHistoryRecordProvider", "[insert] invalid, record = " + bVar, null);
            }
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderRedDotHistoryRecordProvider", "[insert] businessType:" + Integer.valueOf(bVar.f443471a) + ", e:" + e18.getMessage(), null);
        }
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z19 = true;
        } else {
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (z19) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderRedDotHistoryRecordProvider", "update: businessType=" + bVar.f443471a + " updateTime=" + i16 + ' ' + z9.e(historyRecord), null);
        }
    }
}
