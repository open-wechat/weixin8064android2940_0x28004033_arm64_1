package com.tencent.mm.plugin.flash;

import org.json.JSONObject;

/* loaded from: classes13.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f129055d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashUI f129056e;

    public u(FaceFlashUI faceFlashUI, JSONObject jSONObject) {
        this.f129056e = faceFlashUI;
        this.f129055d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f129056e.M6(this.f129055d);
    }
}
