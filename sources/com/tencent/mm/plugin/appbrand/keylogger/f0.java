package com.tencent.mm.plugin.appbrand.keylogger;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import rd5.t0;
import rg0.j1;

/* loaded from: classes6.dex */
public final class f0 implements y81.f {

    /* renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f79281a = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);

    /* renamed from: b, reason: collision with root package name */
    public static final Map f79282b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static String f79283c;

    public static String c() {
        String strConcat;
        if (!x8.K0(f79283c)) {
            return f79283c;
        }
        if (!a3.q()) {
            IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(a3.f181961b, new IPCVoid(), e0.class);
            strConcat = iPCString == null ? null : iPCString.f64406d;
        } else if (j1.a()) {
            strConcat = j1.u().h();
        } else {
            m2.s("MicroMsg.DefaultKeyStepLogger", "doGetAccPath not accHasReady", null);
        }
        if (x8.K0(strConcat)) {
            return null;
        }
        if (!strConcat.endsWith("/")) {
            strConcat = strConcat.concat("/");
        }
        String str = String.format("%skeystep/", strConcat);
        f79283c = str;
        return str;
    }

    public static long e(String str) {
        if (str == null) {
            return 0L;
        }
        String[] strArrSplit = str.split("-", -1);
        if (strArrSplit == null || strArrSplit.length != 3) {
            m2.s("MicroMsg.DefaultKeyStepLogger", "getTimeFromDateFormatStr invalid date:%s", str);
            return 0L;
        }
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.set(x8.O(strArrSplit[0], 0), x8.O(strArrSplit[1], 0), x8.O(strArrSplit[2], 0));
            return calendar.getTimeInMillis();
        } catch (Exception e16) {
            m2.s("MicroMsg.DefaultKeyStepLogger", "getTimeFromDateFormatStr exp:%s", e16);
            return 0L;
        }
    }

    @Override // y81.f
    public List a(String str, long j16) {
        r6[] r6VarArrE;
        ArrayList arrayList = new ArrayList();
        String strD = d(j16);
        if (x8.K0(strD)) {
            return arrayList;
        }
        r6 r6Var = new r6(strD);
        if (!r6Var.w() || (r6VarArrE = r6Var.E()) == null) {
            return arrayList;
        }
        m2.j("MicroMsg.DefaultKeyStepLogger", "collectLogPathsByProcessAndDate : %s", str);
        for (int i16 = 0; i16 < r6VarArrE.length; i16++) {
            if (r6VarArrE[i16].getName().startsWith(str)) {
                arrayList.add(r6VarArrE[i16].o());
            }
        }
        return arrayList;
    }

    @Override // y81.f
    public void b(String str, String str2, Object... objArr) {
        ((t0) t0.f344539d).h(new c0(this, str2, objArr, str), "MMTempKeyStepLogger");
    }

    public final String d(long j16) {
        Map map = f79282b;
        if (((HashMap) map).containsKey(Long.valueOf(j16))) {
            return (String) ((HashMap) map).get(Long.valueOf(j16));
        }
        if (x8.K0(c())) {
            return null;
        }
        String str = String.format("%s%s/", c(), f79281a.format(Long.valueOf(j16)));
        w6.v(str);
        ((HashMap) map).put(Long.valueOf(j16), str);
        return str;
    }
}
