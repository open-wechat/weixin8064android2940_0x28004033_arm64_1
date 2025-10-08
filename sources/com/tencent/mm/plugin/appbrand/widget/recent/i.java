package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import wq4.aj3;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f86709d;

    public i(j jVar) {
        this.f86709d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String strT = r4.H("appbrand_multi_task_mmkv_name").t("appbrand_multi_task_common_used_resp_key", "");
            m2.j("MicroMsg.AppBrandCommonUsedCache", "textEncode:%s", strT);
            if (!x8.K0(strT)) {
                aj3 aj3Var = (aj3) new aj3().parseFrom(pn5.a.a(strT));
                synchronized (k.f86730b) {
                    k.f86729a = aj3Var;
                }
            }
        } catch (IOException unused) {
            m2.j("MicroMsg.AppBrandCommonUsedCache", "getResponse, encode error", null);
        }
        j jVar = this.f86709d;
        if (jVar != null) {
            o oVar = (o) jVar;
            oVar.f86746a.post(new o$$a(oVar, k.f86729a));
        }
    }
}
