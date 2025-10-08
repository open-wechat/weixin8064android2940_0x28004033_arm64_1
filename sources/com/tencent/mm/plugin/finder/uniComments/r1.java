package com.tencent.mm.plugin.finder.uniComments;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import pp2.f5;

/* loaded from: classes2.dex */
public final class r1 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final fm2.d f122618d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f122619e;

    public r1(fm2.d commentItem, int i16, di5.l lVar) {
        kotlin.jvm.internal.o.g(commentItem, "commentItem");
        this.f122618d = commentItem;
        this.f122619e = lVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        fm2.a aVar;
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            fm2.d dVar = this.f122618d;
            if (itemId == 0) {
                if (x8.K0(dVar.f231773d.j())) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.b0.e(dVar.f231773d.j());
                co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f46332st, 0).show();
                return;
            }
            if (itemId == 1) {
                di5.l lVar = this.f122619e;
                if (lVar != null) {
                    lVar.invoke(dVar);
                    return;
                }
                return;
            }
            if (itemId == 2) {
                kotlin.jvm.internal.o.f(com.tencent.mm.sdk.platformtools.a3.f181960a, "getContext(...)");
                fm2.a aVar2 = dVar.f231773d;
                long j16 = aVar2.field_feedId;
                aVar2.y0();
                return;
            }
            if (itemId != 3) {
                if (itemId == 999) {
                    com.tencent.mm.sdk.platformtools.b0.e((dVar == null || (aVar = dVar.f231773d) == null) ? null : aVar.toString());
                    return;
                }
                return;
            }
            ((f5) bv4.n0.c(f5.class)).getClass();
            k32.w wVar = k32.w.f286066e;
            long itemId2 = dVar.getItemId();
            fm2.a aVar3 = dVar.f231773d;
            long j17 = aVar3.field_feedId;
            String str = aVar3.field_objectNonceId;
            if (str == null) {
                str = "";
            }
            wVar.t(itemId2, j17, str, true, new q1());
        }
    }
}
