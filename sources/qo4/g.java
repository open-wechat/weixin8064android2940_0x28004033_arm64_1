package qo4;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class g implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f338505a;

    public g(long j16) {
        this.f338505a = j16;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImagePreloadStrategy", "new: DownLoadImage finish: url = %s", str);
        x3.i(f.f338500d, this.f338505a);
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
