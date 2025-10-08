package b15;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.FindMoreFriendsUI;
import com.tencent.mm.ui.FinderIconViewTipPreference;
import com.tencent.mm.ui.report.z;
import v00.w;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a */
    public final Context f11123a;

    /* renamed from: b */
    public final FindMoreFriendsUI f11124b;

    /* renamed from: c */
    public k0 f11125c;

    /* renamed from: d */
    public FinderIconViewTipPreference f11126d;

    /* renamed from: e */
    public boolean f11127e;

    public k(Context context, FindMoreFriendsUI findMoreFriendsUI) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(findMoreFriendsUI, "findMoreFriendsUI");
        this.f11123a = context;
        this.f11124b = findMoreFriendsUI;
        this.f11127e = ((g12.h) ((op2.e) n0.c(op2.e.class))).da();
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0249  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.ui.FinderIconViewTipPreference r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 853
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b15.k.a(com.tencent.mm.ui.FinderIconViewTipPreference, boolean):void");
    }

    public final void b(boolean z16) {
        if (z16 && this.f11124b.F) {
            Intent intent = new Intent();
            intent.putExtra("key_context_id", z.b());
            ((w) ((bc.p) n0.c(bc.p.class))).getClass();
            mh2.d dVar = mh2.d.f304978a;
            if (g12.g.f235098a.b()) {
                m2.s("NearbyPreloadManager", "startPreloadInNearbyLiveFriendsEntry return for isEnableFindLive.", null);
            } else {
                dVar.j(intent);
            }
        }
    }
}
