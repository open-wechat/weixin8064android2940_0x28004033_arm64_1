package gq;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class a0 extends n0 {

    /* renamed from: f, reason: collision with root package name */
    public final float f255172f;

    /* renamed from: g, reason: collision with root package name */
    public final float f255173g;

    /* renamed from: h, reason: collision with root package name */
    public final float f255174h;

    public a0() throws Resources.NotFoundException {
        Resources resources = a3.f181960a.getResources();
        this.f255172f = resources.getDimension(R.dimen.f37189w3);
        this.f255173g = resources.getDimension(R.dimen.f36506cn);
        this.f255174h = resources.getDimension(R.dimen.f36490c9) - 1;
        resources.getDimension(R.dimen.f36462bl);
        this.f255235b = 5;
        e();
    }

    @Override // gq.n0
    public float a() {
        return this.f255173g;
    }

    @Override // gq.n0
    public float b() {
        return this.f255172f;
    }

    @Override // gq.n0
    public float c() {
        return this.f255174h;
    }
}
