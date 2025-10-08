package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes15.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f80873a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f80874b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static boolean f80875c = false;

    public static void a(String str) {
        l lVar;
        IListener iListener;
        m2.j("MicroMsg.Record.AppBrandRecordClientService", "onDestroy destroyAppId:%s", str);
        ArrayList arrayList = f80874b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2.equalsIgnoreCase(str) && (iListener = (IListener) ((HashMap) f80873a).remove(str2)) != null) {
                iListener.dead();
            }
        }
        arrayList.remove(str);
        a0 a0VarG = a0.g();
        RecordParam recordParam = a0VarG.f80846d;
        String str3 = (recordParam == null || x8.K0(recordParam.f80900p)) ? "" : a0VarG.f80846d.f80900p;
        m2.j("MicroMsg.Record.AudioRecordMgr", "destroy currentAppId:%s, appId:%s", str3, str);
        if (x8.K0(str) || x8.K0(str3) || !str.equalsIgnoreCase(str3)) {
            return;
        }
        z zVar = a0VarG.f80847e;
        if (zVar == z.START || zVar == z.RESUME || zVar == z.ERROR) {
            a0VarG.m();
        }
        if (a0VarG.f80858p) {
            RecordParam recordParam2 = a0VarG.f80846d;
            if (recordParam2 != null && (lVar = recordParam2.f80902r) != null) {
                i0 i0Var = (i0) lVar;
                i0Var.f80876a = null;
                if (i0Var.f80880e) {
                    i0Var.f80880e = false;
                    if (i0Var.f80879d == null) {
                        i0Var.f80879d = new AudioRecordVoIPInterruptListener$StopInterruptEventListenTask();
                    }
                    i0Var.f80879d.e();
                } else {
                    m2.e("MicroMsg.Record.AudioRecordVoIPInterruptListener", "not start listen", null);
                }
            }
            a0VarG.f80858p = false;
        }
    }
}
