package tq3;

import ah0.v;
import android.os.SystemClock;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.g0;
import ph5.h0;
import pw3.l0;
import pw3.p;
import pw3.x0;
import rg0.j1;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: c */
    public static boolean f366565c;

    /* renamed from: a */
    public static final e f366563a = new e();

    /* renamed from: b */
    public static final List f366564b = new ArrayList();

    /* renamed from: d */
    public static int f366566d = 50;

    public final synchronized void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("deleteRecord", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c();
        List list = f366564b;
        boolean zB0 = v.b0(list, new c(j16));
        m2.j("SnsAdSession.SnsAdPositionStorage", "deleteRecord, snsId=" + x0.t0(j16) + ", totalTime=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", count=" + list.size() + ", delRet=" + zB0, null);
        if (zB0) {
            e();
        }
        SnsMethodCalculate.markEndTimeMs("deleteRecord", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
    }

    public final synchronized b b(long j16) {
        Object next;
        b bVar;
        SnsMethodCalculate.markStartTimeMs("getRecord", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
        c();
        Iterator it = f366564b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (j16 == ((b) next).d()) {
                break;
            }
        }
        bVar = (b) next;
        SnsMethodCalculate.markEndTimeMs("getRecord", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
        return bVar;
    }

    public final synchronized void c() {
        long jElapsedRealtime;
        String string;
        int i16;
        b bVarA;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
        if (f366565c) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            return;
        }
        boolean z16 = true;
        f366565c = true;
        f366566d = l0.l0(c0.clicfg_ad_pull_session_storage_max_count, 50);
        try {
            boolean z17 = x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            SnsMethodCalculate.markStartTimeMs("getAccountAwareMMKV", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            r4 r4VarE = r4.E("sns_ad_local_records", j1.b().h(), 2);
            SnsMethodCalculate.markEndTimeMs("getAccountAwareMMKV", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            string = r4VarE.getString("key_ad_positions", "");
            if (string != null && string.length() != 0) {
                z16 = false;
            }
        } catch (Throwable th6) {
            p.c("SnsAdSession_storage_init", th6);
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            return;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        JSONArray jSONArray = new JSONArray(string);
        int length = jSONArray.length();
        for (i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null && (bVarA = b.f366551k.a(jSONObjectOptJSONObject)) != null) {
                ((ArrayList) f366564b).add(bVarA);
            }
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append("init, totalTime=");
        sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb6.append(", jsonTime=");
        sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime2);
        sb6.append(", mmkvTime=");
        sb6.append(jElapsedRealtime2 - jElapsedRealtime);
        sb6.append(", count=");
        sb6.append(((ArrayList) f366564b).size());
        sb6.append(", maxCount=");
        sb6.append(f366566d);
        sb6.append(", length=");
        sb6.append(string != null ? Integer.valueOf(string.length()) : null);
        sb6.append(", hash=");
        sb6.append(f366563a.hashCode());
        m2.j("SnsAdSession.SnsAdPositionStorage", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
    }

    public final synchronized void d() {
        SnsMethodCalculate.markStartTimeMs("onAccountRelease", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
        m2.s("SnsAdSession.SnsAdPositionStorage", "onAccountRelease, isInited=" + f366565c + ", hash=" + hashCode(), null);
        if (!f366565c) {
            SnsMethodCalculate.markEndTimeMs("onAccountRelease", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            return;
        }
        e();
        ((ArrayList) f366564b).clear();
        f366565c = false;
        SnsMethodCalculate.markEndTimeMs("onAccountRelease", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
    }

    public final synchronized void e() {
        SnsMethodCalculate.markStartTimeMs("save", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
        try {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((ArrayList) f366564b).iterator();
            while (it.hasNext()) {
                jSONArray.put(((b) it.next()).i());
            }
            String string = jSONArray.toString();
            o.f(string, "toString(...)");
            boolean z17 = x8.f182599a;
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            e eVar = f366563a;
            SnsMethodCalculate.markStartTimeMs("getAccountAwareMMKV", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            r4 r4VarE = r4.E("sns_ad_local_records", j1.b().h(), 2);
            SnsMethodCalculate.markEndTimeMs("getAccountAwareMMKV", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            r4VarE.putString("key_ad_positions", string);
            m2.j("SnsAdSession.SnsAdPositionStorage", "save, totalTime=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", jsonTime=" + (jElapsedRealtime2 - jElapsedRealtime) + ", mmkvTime=" + (SystemClock.elapsedRealtime() - jElapsedRealtime2) + ", count=" + ((ArrayList) f366564b).size() + ", length=" + string.length() + ", hash=" + eVar.hashCode(), null);
        } catch (Throwable th6) {
            p.c("SnsAdSession_storage_save", th6);
        }
        SnsMethodCalculate.markEndTimeMs("save", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
    }

    public final synchronized void f(b bVar) {
        Object next;
        boolean z16;
        boolean z17;
        boolean z18;
        SnsMethodCalculate.markStartTimeMs("updateRecord", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
        if (bVar == null) {
            SnsMethodCalculate.markEndTimeMs("updateRecord", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
            return;
        }
        boolean z19 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        c();
        String strA = bVar.a();
        boolean z26 = false;
        if (strA == null || strA.length() == 0) {
            m2.s("SnsAdSession.SnsAdPositionStorage", "updateRecord, aboveSnsId empty, snsId=" + x0.t0(bVar.d()), null);
        }
        String strB = bVar.b();
        if (strB == null || strB.length() == 0) {
            m2.s("SnsAdSession.SnsAdPositionStorage", "updateRecord, belowSnsId empty, snsId=" + x0.t0(bVar.d()), null);
        }
        Iterator it = ((ArrayList) f366564b).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((b) next).d() == bVar.d()) {
                    break;
                }
            }
        }
        b bVar2 = (b) next;
        if (bVar2 == null) {
            List list = f366564b;
            int size = ((ArrayList) list).size();
            if (size >= f366566d) {
                b bVar3 = (b) h0.D(list);
                StringBuilder sb6 = new StringBuilder();
                sb6.append("updateRecord, remove last, size=");
                sb6.append(size);
                sb6.append(", snsId=");
                sb6.append(bVar3 != null ? bVar3.e() : null);
                sb6.append(", time=");
                sb6.append(bVar3 != null ? Long.valueOf(bVar3.c()) : null);
                m2.s("SnsAdSession.SnsAdPositionStorage", sb6.toString(), null);
            }
            ((ArrayList) list).add(bVar);
            z17 = false;
            z18 = true;
            z26 = true;
        } else {
            if (o.b(bVar2.a(), bVar.a())) {
                z16 = false;
            } else {
                bVar2.f(bVar.a());
                z16 = true;
            }
            if (!o.b(bVar2.b(), bVar.b())) {
                bVar2.g(bVar.b());
                z16 = true;
            }
            if (bVar2.c() != bVar.c()) {
                long jC = bVar.c();
                SnsMethodCalculate.markStartTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
                bVar2.f366554c = jC;
                SnsMethodCalculate.markEndTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
                z18 = false;
                z17 = true;
                z26 = true;
            } else {
                z17 = z16;
                z18 = false;
            }
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        if (z26) {
            ArrayList arrayList = (ArrayList) f366564b;
            if (arrayList.size() > 1) {
                g0.t(arrayList, new d());
            }
        }
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        if (z18 || z17) {
            m2.j("SnsAdSession.SnsAdPositionStorage", "updateRecord, totalTime=" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + ", sort=" + z26 + ", new=" + z18 + ", changed=" + z17 + ", cache.size=" + ((ArrayList) f366564b).size() + ", sortTime=" + (jElapsedRealtime3 - jElapsedRealtime2) + ", record=" + bVar, null);
        }
        SnsMethodCalculate.markEndTimeMs("updateRecord", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage");
    }
}
