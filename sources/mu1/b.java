package mu1;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class b extends w {

    /* renamed from: f, reason: collision with root package name */
    public final float f306975f;

    /* renamed from: g, reason: collision with root package name */
    public final float f306976g;

    public b() {
        Resources resources = a3.f181960a.getResources();
        this.f306975f = resources.getDimension(R.dimen.f37200we);
        this.f306976g = resources.getDimension(R.dimen.f36490c9);
        e();
    }

    @Override // mu1.w
    public float a() {
        return 0.0f;
    }

    @Override // mu1.w
    public float b() {
        return this.f306975f;
    }

    @Override // mu1.w
    public float c() {
        return this.f306976g;
    }

    @Override // mu1.w
    public void e() {
        this.f307097b = (int) ((a3.f181964e.getDisplayMetrics().widthPixels - (2 * 0.0f)) / (this.f306975f + this.f306976g));
    }
}
