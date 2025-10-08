package bg0;

import com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent;

/* loaded from: classes9.dex */
public class i implements uf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f15296a;

    public i(o oVar) {
        this.f15296a = oVar;
    }

    @Override // uf0.b
    public Object getData() {
        ShouldShowAppBrandEntranceInFindMoreEvent shouldShowAppBrandEntranceInFindMoreEvent = new ShouldShowAppBrandEntranceInFindMoreEvent();
        shouldShowAppBrandEntranceInFindMoreEvent.f52121g.f213712a = true;
        shouldShowAppBrandEntranceInFindMoreEvent.e();
        return (!shouldShowAppBrandEntranceInFindMoreEvent.f52122h.f213787a || o.b(this.f15296a, 16777216L) || (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode() && ((l44.a0) bv4.n0.c(l44.a0.class)).Ob() == 2)) ? Boolean.FALSE : Boolean.TRUE;
    }
}
