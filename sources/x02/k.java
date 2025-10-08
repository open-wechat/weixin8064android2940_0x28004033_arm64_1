package x02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public final class k implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f419168a;

    public k(r rVar) {
        this.f419168a = rVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            m2.j("MicroMsg.FavFinderFilterUI", "[handleMoreFooterDelete] negativeClick cancel batch favItemInfo", null);
            this.f419168a.f419179f.invoke(12);
        }
    }
}
