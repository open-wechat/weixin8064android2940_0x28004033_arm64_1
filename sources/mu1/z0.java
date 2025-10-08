package mu1;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class z0 extends w {

    /* renamed from: f, reason: collision with root package name */
    public final float f307114f;

    /* renamed from: g, reason: collision with root package name */
    public final float f307115g;

    /* renamed from: h, reason: collision with root package name */
    public final float f307116h;

    public z0() {
        Resources resources = a3.f181960a.getResources();
        this.f307114f = resources.getDimension(R.dimen.f37203wh);
        this.f307115g = resources.getDimension(R.dimen.f36506cn);
        this.f307116h = resources.getDimension(R.dimen.f36550dv);
        this.f307100e = (int) resources.getDimension(R.dimen.f37202wg);
        this.f307097b = 4;
        e();
    }

    @Override // mu1.w
    public float a() {
        return this.f307115g;
    }

    @Override // mu1.w
    public float b() {
        return this.f307114f;
    }

    @Override // mu1.w
    public float c() {
        return this.f307116h;
    }
}
