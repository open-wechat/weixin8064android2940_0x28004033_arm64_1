package r51;

import android.graphics.Bitmap;
import com.tencent.tencentmap.mapsdk.map.TencentMap;

/* loaded from: classes11.dex */
public class a implements TencentMap.OnScreenShotListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f342051a;

    public a(n1 n1Var) {
        this.f342051a = n1Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.map.TencentMap.OnScreenShotListener
    public void onMapScreenShot(Bitmap bitmap) {
        if (bitmap != null) {
            this.f342051a.f342198d.setImageBitmap(bitmap);
        }
    }
}
