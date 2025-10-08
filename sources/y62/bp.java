package y62;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class bp implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.h f430323e;

    public bp(er erVar, qb2.h hVar) {
        this.f430322d = erVar;
        this.f430323e = hVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        String str = er.V;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "click dislike banner menu from share menu", null);
            er.S3(this.f430322d, this.f430323e, false);
        }
    }
}
