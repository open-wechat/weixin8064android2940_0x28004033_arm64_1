package r51;

import android.graphics.Bitmap;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes11.dex */
public class r0 implements TencentMap.OnScreenShotListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342306a;

    public r0(n1 n1Var) {
        this.f342306a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnScreenShotListener
    public void onMapScreenShot(Bitmap bitmap) {
        n1 n1Var = this.f342306a;
        if (bitmap != null) {
            n1Var.f342198d.setImageBitmap(bitmap);
        }
        n1Var.f342195b0.set(false);
    }
}
