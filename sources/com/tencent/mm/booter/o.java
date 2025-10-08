package com.tencent.mm.booter;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class o {
    public static r4 a() {
        return r4.H("service_launch_way");
    }

    public static boolean b(Context context) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return f(context);
    }

    public static boolean c() {
        if (!eo.h.c(26) || !qt4.b.d()) {
            return true;
        }
        String lowerCase = vn.w0.m().toLowerCase();
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "model:%s startServiceHuaweiInfo:%s", lowerCase, "ELE,VOG,HMA,LYA,EVR,MRD,JAT,AMN,KSA,AMZ,NLE,STK,HLK,LRA,ART,AQM,ASK,TAS,LIO,WLZ,OXF,WIN,ORE,JNY,RIS,MOA,MED,FRO,NEY,YSL,PCT,TNY,YAL,ALP,BLA,VCE,EML,CLT,COL,BKL,COR,PAR,RVL,NEO,POT,HRY,MAR,SNE,JSN,TEL,FRL,AKA,MXW,DVC,NNJ,NNR,HNB,HUS,JEF,JER,BMH,CDY,ANA,ELS,HNB,BMH,EBG,FIN,TAH,DRA,OTX,KKG,MWXM,DVCM,TNNH");
        try {
            if (x8.K0("ELE,VOG,HMA,LYA,EVR,MRD,JAT,AMN,KSA,AMZ,NLE,STK,HLK,LRA,ART,AQM,ASK,TAS,LIO,WLZ,OXF,WIN,ORE,JNY,RIS,MOA,MED,FRO,NEY,YSL,PCT,TNY,YAL,ALP,BLA,VCE,EML,CLT,COL,BKL,COR,PAR,RVL,NEO,POT,HRY,MAR,SNE,JSN,TEL,FRL,AKA,MXW,DVC,NNJ,NNR,HNB,HUS,JEF,JER,BMH,CDY,ANA,ELS,HNB,BMH,EBG,FIN,TAH,DRA,OTX,KKG,MWXM,DVCM,TNNH")) {
                return false;
            }
            for (String str : "ELE,VOG,HMA,LYA,EVR,MRD,JAT,AMN,KSA,AMZ,NLE,STK,HLK,LRA,ART,AQM,ASK,TAS,LIO,WLZ,OXF,WIN,ORE,JNY,RIS,MOA,MED,FRO,NEY,YSL,PCT,TNY,YAL,ALP,BLA,VCE,EML,CLT,COL,BKL,COR,PAR,RVL,NEO,POT,HRY,MAR,SNE,JSN,TEL,FRL,AKA,MXW,DVC,NNJ,NNR,HNB,HUS,JEF,JER,BMH,CDY,ANA,ELS,HNB,BMH,EBG,FIN,TAH,DRA,OTX,KKG,MWXM,DVCM,TNNH".split(",")) {
                if (lowerCase.startsWith(str.toLowerCase())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "startServiceHuaweiInfo Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean] */
    public static boolean d() {
        ?? r36 = -1;
        if (eo.h.c(26) && qt4.b.d()) {
            boolean zA = qt4.a.f340144a.a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ifUseOnlyBindToCoreService() isHonor:%s", Boolean.valueOf(zA));
            int i16 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("service_launch_way", 4).getInt("huawei_switch", -1);
            int iC = i16;
            if (i16 == -1) {
                iC = c();
            }
            boolean zStartsWith = qt4.b.a().startsWith("emotionui_1");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ifUseOnlyBindToCoreService() isHonor:%s huaweiEnable:%s isNotBelowEmui10:%s", Boolean.valueOf(zA), Integer.valueOf(iC), Boolean.valueOf(zStartsWith));
            if (zStartsWith || zA) {
                return false;
            }
            if (iC == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ifUseOnlyBindToCoreService() true (huawei)", null);
                return true;
            }
        }
        if (eo.h.c(26)) {
            r4 r4VarA = a();
            if (r4VarA.contains("target26_start_service")) {
                boolean z16 = r4VarA.getBoolean("target26_start_service", false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ifTarget26StartService() result:%s", Boolean.valueOf(z16));
                r36 = z16;
            }
            if (r36 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ifUseOnlyBindToCoreService() true", null);
                return true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ifUseOnlyBindToCoreService() false", null);
        return false;
    }

    public static void e() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Intent className = new Intent().setClassName(context, "com.tencent.mm.pluginsdk.permission.PermissionActivity");
        className.setFlags(268435456);
        className.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/booter/CoreServiceUtil", "ignoreBatteryOptimizations", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/booter/CoreServiceUtil", "ignoreBatteryOptimizations", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "ignoreBatteryOptimizations()", null);
    }

    public static boolean f(Context context) {
        boolean zIsIgnoringBatteryOptimizations = ((PowerManager) context.getSystemService("power")).isIgnoringBatteryOptimizations(context.getPackageName());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "isIgnoringBatteryOptimizations() result=%s", Boolean.valueOf(zIsIgnoringBatteryOptimizations));
        return zIsIgnoringBatteryOptimizations;
    }

    public static void g() {
        try {
            String lowerCase = Build.BRAND.toLowerCase();
            int i16 = qt4.a.f340144a.a() ? 46 : (lowerCase.contains("xiaomi") || lowerCase.contains("redmi")) ? 41 : (lowerCase.contains("huawei") || lowerCase.contains("honor")) ? 40 : lowerCase.contains("vivo") ? 43 : lowerCase.contains("oppo") ? 42 : lowerCase.contains("samsung") ? 44 : 45;
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(954L, i16, 1L, false);
            fVar.c(20661, 0);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CoreServiceUtil", th6, "", new Object[0]);
        }
    }

    public static void h(boolean z16) {
        r4 r4VarA = a();
        r4VarA.getClass();
        r4VarA.putBoolean("target26_start_service", z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceUtil", "setTarget26StartService() enable: %s", Boolean.valueOf(z16));
    }
}
