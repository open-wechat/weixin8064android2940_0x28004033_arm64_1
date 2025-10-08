package mz1;

import com.tencent.mm.plugin.facedetect.FaceProNative;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FaceProNative.FaceResult f307817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f307818e;

    public c(d dVar, FaceProNative.FaceResult faceResult) {
        this.f307818e = dVar;
        this.f307817d = faceResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((b) this.f307818e.f307819d).a(this.f307817d);
    }
}
