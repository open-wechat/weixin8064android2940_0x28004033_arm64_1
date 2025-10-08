package mu1;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class x0 extends w {

    /* renamed from: f, reason: collision with root package name */
    public final float f307104f;

    /* renamed from: g, reason: collision with root package name */
    public final float f307105g;

    /* renamed from: h, reason: collision with root package name */
    public final float f307106h;

    /* renamed from: i, reason: collision with root package name */
    public final int f307107i;

    public x0() {
        Resources resources = a3.f181960a.getResources();
        this.f307104f = resources.getDimension(R.dimen.f37203wh);
        this.f307105g = resources.getDimension(R.dimen.f36518cz);
        this.f307106h = resources.getDimension(R.dimen.f36550dv);
        this.f307097b = 4;
        this.f307107i = 4;
        e();
    }

    @Override // mu1.w
    public float a() {
        return this.f307105g;
    }

    @Override // mu1.w
    public float b() {
        return this.f307104f;
    }

    @Override // mu1.w
    public float c() {
        return this.f307106h;
    }

    @Override // mu1.w
    public void e() {
        int i16 = this.f307096a;
        float f16 = 2;
        float f17 = i16 - (this.f307105g * f16);
        float f18 = this.f307104f;
        if (f17 < f18 * f16) {
            this.f307097b = 1;
            return;
        }
        float f19 = this.f307106h;
        int i17 = (int) ((f17 + f19) / (f19 + f18));
        int i18 = this.f307107i;
        if (i17 > i18) {
            i17 = i18;
        }
        this.f307097b = i17;
        this.f307098c = (int) ((f17 - (i17 * f18)) / (i17 - 1));
        this.f307099d = (int) (((i16 - (f18 * i17)) - (r1 * i17)) / f16);
    }
}
