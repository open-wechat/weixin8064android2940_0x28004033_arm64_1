package p20;

import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.s2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class w extends com.tencent.mm.sdk.event.n {

    /* renamed from: d */
    public static long f323741d;

    public w() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Class, java.lang.Class<rw.r>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        long jCurrentTimeMillis;
        Class cls = rw.r.class;
        s2 s2Var = ((CheckResUpdateCacheFileEvent) iEvent).f51400g;
        boolean z16 = false;
        if (s2Var.f214046a != 200) {
            return false;
        }
        long j16 = f323741d;
        if (j16 > 0) {
            boolean z17 = x8.f182599a;
            jCurrentTimeMillis = System.currentTimeMillis() - j16;
            if (jCurrentTimeMillis < 50) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 2);
            } else if (jCurrentTimeMillis < 100) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 3);
            } else if (jCurrentTimeMillis < 500) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 4);
            } else if (jCurrentTimeMillis < 1000) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 5);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 6);
            }
        } else {
            jCurrentTimeMillis = -1;
        }
        try {
            try {
                String str = s2Var.f214048c;
                m2.j("MicroMsg.WxPayGetA8KeyResUpdateListener", "get update res type:%d subType:%d useTime:%d filePatch:%s", Integer.valueOf(s2Var.f214046a), Integer.valueOf(s2Var.f214047b), Long.valueOf(jCurrentTimeMillis), str);
                if (x8.K0(str) || !w6.k(str)) {
                    m2.s("MicroMsg.WxPayGetA8KeyResUpdateListener", "file:%s not exits", str);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 1);
                    ql3.f.INSTANCE.c(31531, 0, 101);
                } else {
                    String strN = w6.N(str);
                    if (x8.K0(strN)) {
                        m2.s("MicroMsg.WxPayGetA8KeyResUpdateListener", "file:%s content is empty", str);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 1);
                        ql3.f.INSTANCE.c(31531, 0, 101);
                    } else {
                        r4.H("mmkv.wallet").putString("MMKV_KEY_GETA8KEY_CONFIG_FILE", str);
                        ql3.f.INSTANCE.c(31531, Integer.valueOf(new JSONObject(strN).getInt(ProviderConstants.API_COLNAME_FEATURE_VERSION)), 0);
                    }
                }
            } catch (JSONException e16) {
                m2.n("MicroMsg.WxPayGetA8KeyResUpdateListener", e16, "", new Object[0]);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 7);
                ql3.f.INSTANCE.c(31531, 0, 102);
            } catch (Exception e17) {
                m2.n("MicroMsg.WxPayGetA8KeyResUpdateListener", e17, "", new Object[0]);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2049, 1);
                ql3.f.INSTANCE.c(31531, 0, 103);
            }
            rw.r rVar = (rw.r) n0.c(cls);
            int i16 = s2Var.f214046a;
            cls = s2Var.f214047b;
            ((qw.a) rVar).ya(i16, cls, s2Var.f214049d, false);
            z16 = true;
            return true;
        } catch (Throwable th6) {
            ((qw.a) ((rw.r) n0.c(cls))).ya(s2Var.f214046a, s2Var.f214047b, s2Var.f214049d, z16);
            throw th6;
        }
    }
}
