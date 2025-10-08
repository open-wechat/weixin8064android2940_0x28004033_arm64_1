package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.w6;
import nt0.kc;
import wq4.al2;

/* loaded from: classes2.dex */
public final class o3 {

    /* renamed from: a */
    public static final o3 f230525a = new o3();

    public static void a(o3 o3Var, al2 al2Var, int i16, long j16, int i17, int i18, String wording, Integer num, String str, int i19, Object obj) {
        Integer num2 = (i19 & 64) != 0 ? null : num;
        String str2 = (i19 & 128) != 0 ? "" : str;
        o3Var.getClass();
        kotlin.jvm.internal.o.g(wording, "wording");
        if (al2Var != null) {
            boolean zXe = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Xe();
            StringBuilder sb6 = new StringBuilder("FinderShareReporter.report21673, sessionId = ");
            sb6.append(al2Var.getString(0));
            sb6.append(", clickTabContextId = ");
            sb6.append(al2Var.getString(2));
            sb6.append(", contextId = ");
            sb6.append(al2Var.getString(1));
            sb6.append(", commentScene = ");
            sb6.append(al2Var.getInteger(5));
            sb6.append(", eventCode = ");
            sb6.append(i16);
            sb6.append(", eventTime = ");
            sb6.append(j16);
            sb6.append(", index = ");
            sb6.append(i17);
            sb6.append(", jumpType=");
            sb6.append(i18);
            sb6.append(", entranceStatus=");
            sb6.append(zXe ? 1 : 0);
            sb6.append(", wording=");
            sb6.append(wording);
            sb6.append(", frilikecnt=");
            sb6.append(num2 == null ? "null" : num2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareReporter", sb6.toString(), null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21673, al2Var.getString(0), al2Var.getString(2), al2Var.getString(1), Integer.valueOf(al2Var.getInteger(5)), Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(zXe ? 1 : 0), wording, num2, str2);
        }
    }

    public static void b(o3 o3Var, Context context, int i16, String str, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            str = "";
        }
        String position = str;
        o3Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(position, "position");
        long jC = kc.c();
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareReporter", "FinderShareReporter.report21856, sessionId = " + al2VarJ3.getString(0) + ", clickTabContextId = " + al2VarJ3.getString(2) + ", contextId = " + al2VarJ3.getString(1) + ", commentScene = " + al2VarJ3.getInteger(5) + ", eventCode = " + i16 + ", eventTime = " + jC + ", position = " + position, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21856, al2VarJ3.getString(0), al2VarJ3.getString(2), al2VarJ3.getString(1), Integer.valueOf(al2VarJ3.getInteger(5)), Integer.valueOf(i16), Long.valueOf(jC), position);
    }
}
