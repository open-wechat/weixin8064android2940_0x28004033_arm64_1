package i83;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import vj.s7;

/* loaded from: classes3.dex */
public final class a implements s7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f268296a;

    public a(g gVar) {
        this.f268296a = gVar;
    }

    @Override // vj.s7
    public void a(Exception exc) {
        m2.e("MicroMsg.MultiTalkEditPhotoContainerPlugin", "photoEditor onError: %s", exc);
        this.f268296a.f268311p = false;
    }

    @Override // vj.s7
    public void b(Bitmap bitmap, boolean z16) {
        if (bitmap != null) {
            this.f268296a.getClass();
        }
    }
}
