package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o implements ue.o {

    /* renamed from: a */
    public final /* synthetic */ q f75870a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75871b;

    /* renamed from: c */
    public final /* synthetic */ Activity f75872c;

    /* renamed from: d */
    public final /* synthetic */ JSONObject f75873d;

    /* renamed from: e */
    public final /* synthetic */ int f75874e;

    public o(q qVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, Activity activity, JSONObject jSONObject, int i16) {
        this.f75870a = qVar;
        this.f75871b = lVar;
        this.f75872c = activity;
        this.f75873d = jSONObject;
        this.f75874e = i16;
    }

    @Override // ue.o
    public final void b(String[] strArr, int[] iArr) {
        Integer numK;
        boolean z16 = false;
        if (iArr != null && (numK = ph5.z.K(iArr)) != null && numK.intValue() == 0) {
            z16 = true;
        }
        q qVar = this.f75870a;
        int i16 = this.f75874e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75871b;
        if (z16) {
            qVar.C(lVar, this.f75872c, this.f75873d, i16);
        } else {
            lVar.a(i16, qVar.o("fail:system permission denied"));
        }
    }
}
