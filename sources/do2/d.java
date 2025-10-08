package do2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import gq.n0;

/* loaded from: classes10.dex */
public final class d extends n0 {

    /* renamed from: f, reason: collision with root package name */
    public final float f215174f;

    /* renamed from: g, reason: collision with root package name */
    public final float f215175g;

    /* renamed from: h, reason: collision with root package name */
    public final float f215176h;

    public d() throws Resources.NotFoundException {
        Resources resources = a3.f181960a.getResources();
        this.f215174f = resources.getDimension(R.dimen.f36520d1);
        this.f215175g = resources.getDimension(R.dimen.f36509cq);
        this.f215176h = resources.getDimension(R.dimen.f36506cn) - 1;
        resources.getDimension(R.dimen.f36464bn);
        this.f255235b = 5;
        e();
    }

    @Override // gq.n0
    public float a() {
        return this.f215175g;
    }

    @Override // gq.n0
    public float b() {
        return this.f215174f;
    }

    @Override // gq.n0
    public float c() {
        return this.f215176h;
    }
}
