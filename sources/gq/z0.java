package gq;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class z0 extends n0 {

    /* renamed from: f, reason: collision with root package name */
    public final float f255295f;

    /* renamed from: g, reason: collision with root package name */
    public final float f255296g;

    /* renamed from: h, reason: collision with root package name */
    public final float f255297h;

    public z0() throws Resources.NotFoundException {
        Resources resources = a3.f181960a.getResources();
        this.f255295f = resources.getDimension(R.dimen.f37191w5);
        this.f255296g = resources.getDimension(R.dimen.f36506cn);
        this.f255297h = resources.getDimension(R.dimen.f36506cn) - 1;
        resources.getDimension(R.dimen.f36462bl);
        this.f255235b = 8;
        e();
    }

    @Override // gq.n0
    public float a() {
        return this.f255296g;
    }

    @Override // gq.n0
    public float b() {
        return this.f255295f;
    }

    @Override // gq.n0
    public float c() {
        return this.f255297h;
    }
}
