package lt0;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class a implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f300290a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f300291b;

    public a(d dVar, h0 h0Var) {
        this.f300290a = dVar;
        this.f300291b = h0Var;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i16) {
        d dVar = this.f300290a;
        m2.j(dVar.b(), "captureFrame end result:" + i16 + " isValid:" + dVar.f300302f + '.', null);
        if (i16 == 0 && dVar.f300302f) {
            dVar.f300301e = (Bitmap) this.f300291b.f292782d;
        }
    }
}
