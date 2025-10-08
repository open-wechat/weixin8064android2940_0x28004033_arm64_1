package eb1;

import com.tencent.mm.plugin.appbrand.page.u2;

/* loaded from: classes6.dex */
public final class a extends e {
    public final void c(ge.n nVar, int i16) {
        l lVarX;
        com.tencent.mm.plugin.appbrand.profile.c cVar;
        u2 currentPage = nVar.d0().getCurrentPage();
        if (currentPage == null || (lVarX = currentPage.x(n.f220067e)) == null || (cVar = (com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true)) == null) {
            return;
        }
        Object[] objArr = new Object[5];
        objArr[0] = nVar.f70470m;
        objArr[1] = Long.valueOf(System.currentTimeMillis());
        u2 currentPage2 = nVar.d0().getCurrentPage();
        String currentUrl = currentPage2 != null ? currentPage2.getCurrentUrl() : null;
        if (currentUrl == null) {
            currentUrl = "";
        }
        objArr[2] = currentUrl;
        objArr[3] = Integer.valueOf(i16);
        objArr[4] = i16 == 1 ? lVarX.f220062a : "";
        ((q91.d) cVar).c(19169, objArr);
    }
}
