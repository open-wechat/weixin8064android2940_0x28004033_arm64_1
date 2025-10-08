package com.tencent.mm.plugin.finder.storage;

import java.util.List;

/* loaded from: classes6.dex */
public final class g20 {

    /* renamed from: a */
    public static final g20 f119691a = new g20();

    /* renamed from: b */
    public static final oh5.g f119692b = oh5.h.a(f20.f119615d);

    /* renamed from: c */
    public static final boolean f119693c;

    /* renamed from: d */
    public static final oh5.g f119694d;

    /* renamed from: e */
    public static r20 f119695e;

    /* renamed from: f */
    public static final oh5.g f119696f;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f119693c = vs4.c.a();
        f119694d = oh5.h.a(e20.f119567d);
        f119696f = oh5.h.a(d20.f119511d);
    }

    public static /* synthetic */ Object f(g20 g20Var, a20 a20Var, String str, iw1.b0 b0Var, Object obj, boolean z16, di5.a aVar, int i16, Object obj2) {
        if ((i16 & 8) != 0) {
            z16 = true;
        }
        return g20Var.e(a20Var, str, b0Var, obj, z16, aVar);
    }

    public final Object a(a20 a20Var, String title, String dyConfigKey, Object obj, di5.a aVar) {
        s20 s20Var;
        Object objC;
        kotlin.jvm.internal.o.g(a20Var, "<this>");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(dyConfigKey, "dyConfigKey");
        boolean z16 = f119693c;
        if (z16) {
            s20Var = aVar != null ? (s20) aVar.invoke() : null;
            o32.g gVarA = k30.f119902a.a(title, obj, s20Var);
            if (gVarA != null) {
                gVarA.b(dyConfigKey);
            }
            objC = c(title, obj, s20Var);
        } else {
            s20Var = null;
            objC = null;
        }
        if (objC == null) {
            FinderConfigDynamicData finderConfigDynamicData = (FinderConfigDynamicData) ((oh5.n) f119696f).getValue();
            finderConfigDynamicData.getClass();
            Object objE = finderConfigDynamicData.d().get(dyConfigKey);
            if (objE == null) {
                objE = finderConfigDynamicData.e(dyConfigKey, obj);
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (vs4.c.a()) {
                    com.tencent.mm.sdk.platformtools.m2.j(finderConfigDynamicData.f118927d, "dynamic config " + dyConfigKey + " cache result=" + objE, null);
                }
            }
            if (objE == null) {
                objE = null;
            }
            objC = objE == null ? obj : objE;
            if (z16) {
                StringBuilder sb6 = new StringBuilder("valueFromDynamicConfig ");
                sb6.append(title);
                sb6.append(' ');
                sb6.append(s20Var != null ? s20Var.f120371a : null);
                sb6.append(" config from server value=");
                sb6.append(objC);
                com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", sb6.toString(), null);
            }
        } else if (z16) {
            StringBuilder sb7 = new StringBuilder("valueFromDynamicConfig ");
            sb7.append(title);
            sb7.append(' ');
            sb7.append(s20Var != null ? s20Var.f120371a : null);
            sb7.append(" config from local value=");
            sb7.append(objC);
            com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", sb7.toString(), null);
        }
        return objC == null ? obj : objC;
    }

    public final Object b(a20 a20Var, String title, int i16, String exptKey, Object obj, di5.a localSettingParamsCall) {
        s20 s20Var;
        Object objD;
        kotlin.jvm.internal.o.g(a20Var, "<this>");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(exptKey, "exptKey");
        kotlin.jvm.internal.o.g(localSettingParamsCall, "localSettingParamsCall");
        boolean z16 = f119693c;
        if (z16) {
            s20Var = (s20) localSettingParamsCall.invoke();
            o32.g gVarA = k30.f119902a.a(title, obj, s20Var);
            if (gVarA != null) {
                gVarA.g(i16, exptKey);
            }
            objD = c(title, obj, s20Var);
        } else {
            s20Var = null;
            objD = null;
        }
        if (objD == null) {
            if (f119695e == null) {
                synchronized (a20Var) {
                    if (f119695e == null) {
                        f119695e = new r20();
                    }
                }
            }
            r20 r20Var = f119695e;
            if (r20Var != null) {
                n20 n20Var = (n20) r20Var.c().get(exptKey);
                objD = n20Var != null ? n20Var.f120071c : null;
                if (objD == null) {
                    objD = r20Var.d(i16, exptKey, obj);
                } else if (((Boolean) ((oh5.n) r20Var.f120316a).getValue()).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderConfigInitExptData", "cmdId=" + i16 + " (" + exptKey + ") cache result=" + objD, null);
                }
                if (objD == null) {
                    objD = null;
                }
                if (objD == null) {
                    objD = obj;
                }
            } else {
                objD = null;
            }
            if (z16) {
                StringBuilder sb6 = new StringBuilder("valueFromFinderInitExpt ");
                sb6.append(title);
                sb6.append(' ');
                sb6.append(s20Var != null ? s20Var.f120371a : null);
                sb6.append(" config from server value=");
                sb6.append(objD);
                com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", sb6.toString(), null);
            }
        } else if (z16) {
            StringBuilder sb7 = new StringBuilder("valueFromFinderInitExpt ");
            sb7.append(title);
            sb7.append(' ');
            sb7.append(s20Var != null ? s20Var.f120371a : null);
            sb7.append(" config from local value=");
            sb7.append(objD);
            com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", sb7.toString(), null);
        }
        return objD == null ? obj : objD;
    }

    public final Object c(String str, Object obj, s20 s20Var) {
        String str2;
        String str3;
        if (!f119693c) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.r4 r4Var = (com.tencent.mm.sdk.platformtools.r4) ((oh5.n) f119692b).getValue();
        String str4 = "";
        if (s20Var == null || (str2 = s20Var.f120371a) == null) {
            str2 = "";
        }
        int i16 = r4Var.getInt(str2, -1);
        List list = s20Var != null ? s20Var.f120372b : null;
        Object obj2 = (list == null || i16 < 0 || i16 >= list.size()) ? null : list.get(i16);
        StringBuilder sb6 = new StringBuilder();
        if (s20Var != null && (str3 = s20Var.f120375e) != null) {
            str4 = str3;
        }
        sb6.append(str4);
        sb6.append(" valueFromLocalSetting ");
        sb6.append(str);
        sb6.append(" mmkvKey ");
        sb6.append(s20Var != null ? s20Var.f120371a : null);
        sb6.append(" index ");
        sb6.append(i16);
        sb6.append(" result=");
        sb6.append(obj2);
        sb6.append(" defValue:");
        sb6.append(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", sb6.toString(), null);
        return obj2;
    }

    public final Object d(a20 a20Var, String title, Object obj, s20 localSettingParams) {
        kotlin.jvm.internal.o.g(a20Var, "<this>");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(localSettingParams, "localSettingParams");
        Object objC = c(title, obj, localSettingParams);
        if (objC == null) {
            objC = obj;
        }
        if (f119693c) {
            k30.f119902a.a(title, obj, localSettingParams);
            com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", "valueFromSetting " + title + ' ' + localSettingParams.f120371a + " config value=" + objC, null);
        }
        return objC;
    }

    public final Object e(a20 a20Var, String title, iw1.b0 xLabKey, Object obj, boolean z16, di5.a localSettingParamsCall) {
        s20 s20Var;
        Object objC;
        kotlin.jvm.internal.o.g(a20Var, "<this>");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(xLabKey, "xLabKey");
        kotlin.jvm.internal.o.g(localSettingParamsCall, "localSettingParamsCall");
        boolean z17 = f119693c;
        if (z17) {
            s20Var = (s20) localSettingParamsCall.invoke();
            o32.g gVarA = k30.f119902a.a(title, obj, s20Var);
            if (gVarA != null) {
                gVarA.c(xLabKey, z16);
            }
            objC = c(title, obj, s20Var);
        } else {
            s20Var = null;
            objC = null;
        }
        if (objC == null) {
            FinderConfigXLabData finderConfigXLabData = (FinderConfigXLabData) ((oh5.n) f119694d).getValue();
            finderConfigXLabData.getClass();
            t20 t20Var = (t20) finderConfigXLabData.d().get(xLabKey.name());
            Object objE = t20Var != null ? t20Var.f120428b : null;
            if (objE == null) {
                objE = finderConfigXLabData.e(xLabKey, obj, z16);
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                if (vs4.c.a()) {
                    com.tencent.mm.sdk.platformtools.m2.j(finderConfigXLabData.f118929d, xLabKey + " cache result=" + objE, null);
                }
            }
            if (objE == null) {
                objE = null;
            }
            objC = objE == null ? obj : objE;
            if (z17) {
                StringBuilder sb6 = new StringBuilder("valueFromXLab ");
                sb6.append(title);
                sb6.append('(');
                sb6.append(s20Var != null ? s20Var.f120371a : null);
                sb6.append(") config from server value=");
                sb6.append(objC);
                com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", sb6.toString(), null);
            }
        } else if (z17) {
            StringBuilder sb7 = new StringBuilder("valueFromXLab ");
            sb7.append(title);
            sb7.append('(');
            sb7.append(s20Var != null ? s20Var.f120371a : null);
            sb7.append(")  config from local value=");
            sb7.append(objC);
            com.tencent.mm.sdk.platformtools.m2.j("FinderConfigExtension", sb7.toString(), null);
        }
        return objC == null ? obj : objC;
    }
}
