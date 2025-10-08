package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class q extends t1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f77951b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j0 f77952c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f77954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.c0 f77955f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Looper f77956g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f77957h;

    public q(m mVar, String str, j0 j0Var, String str2, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, Looper looper) {
        this.f77957h = mVar;
        this.f77951b = str;
        this.f77952c = j0Var;
        this.f77953d = str2;
        this.f77954e = i16;
        this.f77955f = c0Var;
        this.f77956g = looper;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j
    public void a() {
        String strO;
        if (TextUtils.isEmpty(this.f78553a)) {
            Looper looper = this.f77956g;
            if (looper != null && looper != Looper.myLooper()) {
                re reVar = this.f77957h.f76752p;
                int i16 = this.f77954e;
                synchronized (reVar) {
                    if (!reVar.f77985b) {
                        reVar.f77986c.put(i16, System.currentTimeMillis());
                    }
                }
                new Handler(this.f77956g).post(new p(this, this));
                return;
            }
            boolean zC = this.f77957h.c(this.f77952c.k(), this.f77955f);
            if (!zC) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "invoke handler.proceed() log[%s] api[%s], callbackId[%d], component not running", this.f77957h.C(), this.f77952c, Integer.valueOf(this.f77954e));
            }
            if (zC) {
                try {
                    JSONObject jSONObjectD = m.D(this.f77957h, this.f77951b);
                    try {
                        JSONObject jSONObjectD2 = !TextUtils.isEmpty(this.f77953d) ? m.D(this.f77957h, this.f77953d.trim()) : null;
                        if (jSONObjectD != null && jSONObjectD.optBoolean("noCallback", false)) {
                            this.f77957h.f76757u.put(Integer.valueOf(this.f77954e), Boolean.TRUE);
                        }
                        strO = jSONObjectD == null ? this.f77952c.o("fail:invalid data") : this.f77957h.R(this.f77952c, jSONObjectD, jSONObjectD2, this.f77954e, this.f77955f);
                        m mVar = this.f77957h;
                        j0 j0Var = this.f77952c;
                        String str = this.f77951b;
                        String str2 = this.f77953d;
                        int i17 = this.f77954e;
                        k kVar = mVar.f76747h;
                        if (kVar != null) {
                            kVar.a(j0Var, str, str2, i17, strO);
                        }
                    } catch (OutOfMemoryError e16) {
                        Object[] objArr = new Object[2];
                        objArr[0] = this.f77952c.k();
                        String str3 = this.f77953d;
                        objArr[1] = Integer.valueOf((str3 != null ? str3 : "").length());
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "invokeImpl() parsePrivateDataStr, api[%s], privateData.length[%d]", objArr);
                        throw e16;
                    }
                } catch (OutOfMemoryError e17) {
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = this.f77952c.k();
                    String str4 = this.f77951b;
                    objArr2[1] = Integer.valueOf((str4 != null ? str4 : "").length());
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandComponentImpl", "invokeImpl() parseDataStr oom, api[%s], data_length[%d]", objArr2);
                    throw e17;
                }
            } else {
                strO = this.f77952c.o("fail:interrupted");
            }
            if (TextUtils.isEmpty(strO)) {
                return;
            }
            this.f78553a = strO;
            if (this.f77952c instanceof z0) {
                return;
            }
            m mVar2 = this.f77957h;
            com.tencent.mm.plugin.appbrand.jsruntime.c0 f139120e = this.f77955f;
            if (f139120e == null) {
                f139120e = mVar2.getF139120e();
            }
            mVar2.E(this.f77954e, strO, f139120e);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j
    public void b(String str) {
        if (TextUtils.isEmpty(this.f78553a) && !TextUtils.isEmpty(str)) {
            this.f78553a = str;
            if (this.f77952c instanceof z0) {
                return;
            }
            m mVar = this.f77957h;
            com.tencent.mm.plugin.appbrand.jsruntime.c0 f139120e = this.f77955f;
            if (f139120e == null) {
                f139120e = mVar.getF139120e();
            }
            mVar.E(this.f77954e, str, f139120e);
        }
    }
}
