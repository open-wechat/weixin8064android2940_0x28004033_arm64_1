package com.tencent.mm.plugin.performance.diagnostic;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class y implements ke3.c {

    /* renamed from: e, reason: collision with root package name */
    public static final y f144152e = new y();

    /* renamed from: d, reason: collision with root package name */
    public final Map f144153d = new HashMap();

    public void a(String str, x xVar) {
        if (TextUtils.isEmpty(str) || xVar == null) {
            m2.e("MicroMsg.ReportLogic", "tag or reporter should not be null", null);
        } else {
            ((HashMap) this.f144153d).put(str, xVar);
        }
    }

    @Override // ke3.c
    public String b() {
        return ".cmd.diagnostic.report";
    }

    @Override // ke3.c
    public void c(Map map) {
        for (Map.Entry entry : ((HashMap) this.f144153d).entrySet()) {
            if (map.containsKey(".cmd.diagnostic.report." + ((String) entry.getKey()))) {
                d dVar = (d) ((x) entry.getValue());
                if (dVar.h().e()) {
                    i iVar = dVar.f144113d;
                    iVar.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iVar.f144133c.j();
                    Intent intent = new Intent(iVar.f144131a);
                    intent.putExtra("PARAM_KEY_TOKEN", jCurrentTimeMillis);
                    intent.setPackage(a3.f181961b);
                    a3.f181960a.sendBroadcast(intent, ConstantsAPI.WXApp.WXAPP_BROADCAST_PERMISSION);
                }
            }
        }
    }

    @Override // ke3.c
    public void d() {
    }
}
