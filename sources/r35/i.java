package r35;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlinx.coroutines.q;

/* loaded from: classes3.dex */
public final class i implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f341847a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f341848b;

    public i(q qVar, Bitmap bitmap) {
        this.f341847a = qVar;
        this.f341848b = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i16) {
        q qVar = this.f341847a;
        if (i16 == 0) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(this.f341848b));
        } else {
            m2.e("MicroMsg.SnapShotUtilKt", "PixelCopy failed with error code " + i16, null);
            qVar.resumeWith(Result.m311constructorimpl(null));
        }
    }
}
