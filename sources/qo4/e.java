package qo4;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class e implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f338496a;

    public e(long j16) {
        this.f338496a = j16;
    }

    @Override // xu0.k
    public final void a(String str, View view, Bitmap bitmap, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizImagePreloadStrategy", "old: DownLoadImage finish: url = %s", str);
        x3.i(d.f338484d, this.f338496a);
    }
}
