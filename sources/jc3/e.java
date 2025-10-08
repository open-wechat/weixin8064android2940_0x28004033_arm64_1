package jc3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.newtips.CustomSizeIconNewTipPreference;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f279121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f279122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f279123f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f279124g;

    public e(f fVar, String str, Bitmap bitmap, Bitmap bitmap2) {
        this.f279124g = fVar;
        this.f279121d = str;
        this.f279122e = bitmap;
        this.f279123f = bitmap2;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("download url ");
        String str = this.f279121d;
        sb6.append(str);
        sb6.append(" , result ");
        Bitmap bitmap = this.f279122e;
        sb6.append(bitmap == null);
        m2.j("MicroMsg.NewTips.NormalIconNewTipPreference", sb6.toString(), null);
        f fVar = this.f279124g;
        if (str.equals(fVar.f279125a.T1)) {
            NormalIconNewTipPreference normalIconNewTipPreference = fVar.f279125a;
            normalIconNewTipPreference.getClass();
            if (normalIconNewTipPreference instanceof CustomSizeIconNewTipPreference) {
                Bitmap bitmap2 = this.f279123f;
                Bitmap bitmapO0 = (bitmap2 == null || bitmap2.isRecycled()) ? null : x.o0(bitmap2, false, fVar.f279125a.n0(bitmap2));
                fVar.f279125a.p0(bitmapO0);
                fVar.f279125a.Y(bitmapO0);
            } else {
                fVar.f279125a.Y(bitmap);
            }
            NormalIconNewTipPreference normalIconNewTipPreference2 = fVar.f279125a;
            normalIconNewTipPreference2.T1 = null;
            normalIconNewTipPreference2.o0();
        }
    }
}
