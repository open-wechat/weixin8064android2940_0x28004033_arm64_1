package nz1;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetect.ui.FaceDetectUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f315576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f315577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FaceDetectUI f315578f;

    public w(FaceDetectUI faceDetectUI, Bitmap bitmap, z zVar) {
        this.f315578f = faceDetectUI;
        this.f315576d = bitmap;
        this.f315577e = zVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        s0.m(a3.f181960a, this.f315578f.f94535f, this.f315576d);
        x3.h(new v(this));
    }
}
