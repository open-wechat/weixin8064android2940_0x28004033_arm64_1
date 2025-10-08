package com.tencent.mm.plugin.flash.action;

import org.json.JSONObject;

/* loaded from: classes13.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f128989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FaceFlashActionUI f128990e;

    public v0(FaceFlashActionUI faceFlashActionUI, JSONObject jSONObject) {
        this.f128990e = faceFlashActionUI;
        this.f128989d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f128990e.M6(this.f128989d);
    }
}
