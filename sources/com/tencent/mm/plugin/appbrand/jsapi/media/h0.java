package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.SightCaptureResult;

/* loaded from: classes10.dex */
public final class h0 implements ue.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f76982a;

    public h0(e65.b bVar) {
        this.f76982a = bVar;
    }

    @Override // ue.k
    public final void onResult(int i16, Intent intent) {
        e65.b bVar = this.f76982a;
        if (intent == null || i16 == 0) {
            bVar.c(v.f77244a);
            return;
        }
        SightCaptureResult sightCaptureResult = (SightCaptureResult) intent.getParcelableExtra("key_req_result");
        if (sightCaptureResult == null) {
            bVar.c(new w("get null sight capture result"));
            return;
        }
        Object[] objArr = new Object[1];
        objArr[0] = new x(ph5.b0.c(new com.tencent.mm.vfs.r6(sightCaptureResult.f140004e ? sightCaptureResult.f140012p : sightCaptureResult.f140006g)), 2);
        bVar.c(objArr);
    }
}
