package a74;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes4.dex */
public final class e implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f1481a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f1482b;

    public e(h hVar, h0 h0Var) {
        this.f1481a = hVar;
        this.f1482b = h0Var;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i16) {
        h hVar = this.f1481a;
        m2.j(hVar.d(), "captureFrame end result:" + i16 + " isValid:" + hVar.f1493f + '.', null);
        if (i16 == 0 && hVar.f1493f) {
            hVar.f1492e = (Bitmap) this.f1482b.f292782d;
        }
    }
}
