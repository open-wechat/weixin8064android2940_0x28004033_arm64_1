package com.tencent.mm.ui.report;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a */
    public static final a f196447a = new a();

    /* renamed from: b */
    public static final Set f196448b = new LinkedHashSet();

    public final void a(g73.a aVar, int i16, String str) {
        m2.j("MicroMsg.File.FilePreviewReportHelper", "reportFileBubbleSent: " + i16 + ", sendTaskId: " + str, null);
        Set set = f196448b;
        if (str != null) {
            if (set.contains(str + '_' + i16)) {
                return;
            }
        }
        if (aVar == null) {
            m2.e("MicroMsg.File.FilePreviewReportHelper", "reportFileBubbleSent msgIdTalker is null", null);
            return;
        }
        i8 i8VarK = sn0.g0.U0.k(aVar.a(), aVar.f236580a);
        if (i8VarK == null) {
            m2.e("MicroMsg.File.FilePreviewReportHelper", "reportFileBubbleSent msg is null", null);
            return;
        }
        String strA = dy4.a.f217018a.a(i8VarK);
        if (strA.length() == 0) {
            m2.e("MicroMsg.File.FilePreviewReportHelper", "reportFileBubbleSent fileExt is empty", null);
            return;
        }
        if (str != null) {
            set.add(str + '_' + i16);
        }
        k kVar = new k(i8VarK, strA, null, 4, null);
        j0.f196520e.getClass();
        j0 j0Var = (j0) ((LinkedHashMap) j0.f196521f).get(Integer.valueOf(i16));
        if (j0Var == null) {
            j0Var = j0.f196522g;
        }
        kVar.f196536l = j0Var;
        y.f196550a.c(l.f196537d, kVar);
        if (i16 != 3 || str == null) {
            return;
        }
        set.removeIf(new h0(str));
    }

    public final void b(i8 msgInfo, boolean z16) {
        o.g(msgInfo, "msgInfo");
        String strA = dy4.a.f217018a.a(msgInfo);
        if (strA.length() == 0) {
            m2.e("MicroMsg.File.FilePreviewReportHelper", "reportFilePreview fileExt is empty", null);
            return;
        }
        k kVar = new k(msgInfo, strA, null, 4, null);
        kVar.f196533i = z16 ? b.f196451g : b.f196450f;
        y.f196550a.c(l.f196546p, kVar);
    }
}
