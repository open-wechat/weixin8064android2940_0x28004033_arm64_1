package com.tencent.mm.plugin.sport.model;

import android.content.Context;
import android.hardware.SensorManager;
import android.net.Uri;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import nt0.kc;
import org.json.JSONObject;
import r53.i3;
import rg0.j1;
import tw4.d5;

/* loaded from: classes14.dex */
public abstract class c0 {

    /* renamed from: a */
    public static d5 f161885a;

    /* renamed from: b */
    public static final String[] f161886b = {"_id", "_begin_time", "_end_time", "_mode", "_steps"};

    /* renamed from: c */
    public static final Uri f161887c = Uri.parse("content://com.miui.providers.steps/item");

    public static boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (eo.h.a(19)) {
            m2.j("MicroMsg.Sport.SportKtUtil", "Not Support SDK VERSION", null);
            return false;
        }
        if (w.f161928a == null) {
            w.f161928a = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.sensor.stepcounter"));
        }
        Boolean bool = w.f161928a;
        Boolean bool2 = Boolean.TRUE;
        if (!kotlin.jvm.internal.o.b(bool, bool2)) {
            m2.j("MicroMsg.Sport.SportKtUtil", "Not Support FEATURE_SENSOR_STEP_COUNTER", null);
            return false;
        }
        try {
            if (w.f161929b == null) {
                Object systemService = a3.f181960a.getSystemService("sensor");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
                w.f161929b = Boolean.valueOf(((SensorManager) systemService).getDefaultSensor(19) != null);
            }
            if (!kotlin.jvm.internal.o.b(w.f161929b, bool2)) {
                m2.j("MicroMsg.Sport.SportKtUtil", "Not Support can not get sensor", null);
                return false;
            }
            if (t.c().optInt("deviceStepSwitch") == 1) {
                return true;
            }
            m2.j("MicroMsg.Sport.SportKtUtil", "Not Support deviceStepSwitch is off", null);
            return false;
        } catch (Exception unused) {
            m2.j("MicroMsg.Sport.SportKtUtil", "Not Support can not get sensor Exception", null);
            return false;
        }
    }

    public static boolean b() {
        if (t.c().optInt("extStepApiSwitch") == 1) {
            return true;
        }
        m2.j("MicroMsg.Sport.SportUtil", "Not Support extStepApiSwitch is off", null);
        return false;
    }

    public static boolean c(long j16, long j17) {
        if (j16 == 0 && j17 > 0) {
            return true;
        }
        int iOptInt = 500;
        try {
            JSONObject jSONObjectOptJSONObject = t.c().optJSONObject("stepCountUploadConfig");
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("backgroundStepCountInterval", 500);
            }
        } catch (Exception unused) {
        }
        return j17 - j16 >= ((long) iOptInt);
    }

    public static boolean d(long j16, long j17) {
        long jOptInt = 3600000;
        try {
            if (t.c().optJSONObject("stepCountUploadConfig") != null) {
                jOptInt = r2.optInt("backgroundTimeInterval", 60) * 60 * 1000;
            }
        } catch (Exception unused) {
        }
        return j17 - j16 >= jOptInt;
    }

    public static boolean e() {
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n("gh_43f2581f6fd6", true);
        boolean zU2 = d3VarN != null ? d3VarN.u2() : false;
        if (!zU2) {
            m2.j("MicroMsg.Sport.SportUtil", "checkUserInstallWeSportPlugin %b", Boolean.valueOf(zU2));
        }
        return zU2;
    }

    public static final String f(long j16) {
        return new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).format(new Date(j16));
    }

    public static long g() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(kc.c());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
