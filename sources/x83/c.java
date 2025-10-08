package x83;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w83.e f421480d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f421481e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f421482f;

    public c(w83.e eVar, o oVar, Bitmap bitmap) {
        this.f421480d = eVar;
        this.f421481e = oVar;
        this.f421482f = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f421480d.setVisibility(8);
        x3.h(new b(this.f421481e, this.f421482f));
    }
}
