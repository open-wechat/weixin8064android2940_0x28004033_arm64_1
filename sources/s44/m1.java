package s44;

import android.graphics.Bitmap;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public final class m1 implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f351842a;

    public m1(di5.l lVar) {
        this.f351842a = lVar;
    }

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        boolean zK = w6.k(str2);
        if (bitmap == null) {
            this.f351842a.invoke("");
            return;
        }
        if (zK) {
            di5.l lVar = this.f351842a;
            kotlin.jvm.internal.o.d(str2);
            lVar.invoke(str2);
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new l1(bitmap, str2, this.f351842a));
        }
    }
}
