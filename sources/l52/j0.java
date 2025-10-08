package l52;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hk2;
import wq4.s30;

/* loaded from: classes2.dex */
public final class j0 implements qo3.p {

    /* renamed from: a, reason: collision with root package name */
    public String f295915a = "";

    /* renamed from: b, reason: collision with root package name */
    public i0 f295916b;

    @Override // qo3.p
    public s30 a() {
        return b(this.f295916b);
    }

    public final s30 b(i0 i0Var) throws Resources.NotFoundException {
        s30 s30Var = new s30();
        if (i0Var != null) {
            BaseFinderFeed baseFinderFeed = i0Var.f295908a;
            String description = baseFinderFeed.getFeedObject().getDescription();
            if (!Boolean.valueOf(!(description == null || description.length() == 0)).booleanValue()) {
                description = null;
            }
            if (description == null) {
                description = a3.f181960a.getResources().getString(R.string.nrr, baseFinderFeed.getFeedObject().getNickNameSpan());
            }
            s30Var.f409556d = description;
            s30Var.f409559g = a3.f181960a.getResources().getString(R.string.f8e);
            s30Var.f409557e = "2";
            m2.j("Finder.FinderRecoverPageHelper", "onGetRecoveryData " + j42.w.e(baseFinderFeed, true) + " progress:" + i0Var.f295909b, null);
            hk2 hk2Var = new hk2();
            hk2Var.set(0, Long.valueOf(baseFinderFeed.getItemId()));
            hk2Var.set(1, Long.valueOf(i0Var.f295909b * ((long) 1000)));
            s30Var.f409558f = j42.b.a(hk2Var);
        }
        return s30Var;
    }

    public final void c() {
        m2.j("Finder.FinderRecoverPageHelper", "resetRecoverData", null);
        this.f295916b = null;
        ((so3.y) ((qr.d1) bv4.n0.c(qr.d1.class))).ga(this.f295915a, 2, new s30());
    }
}
