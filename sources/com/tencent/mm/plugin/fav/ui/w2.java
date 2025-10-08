package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class w2 implements q00.h {

    /* renamed from: d */
    public final FrameLayout f95831d;

    /* renamed from: e */
    public final MMActivity f95832e;

    /* renamed from: f */
    public final q00.g f95833f;

    /* renamed from: g */
    public final String f95834g;

    /* renamed from: h */
    public int f95835h;

    /* renamed from: i */
    public final int f95836i;

    /* renamed from: m */
    public boolean f95837m;

    public w2(FrameLayout container, MMActivity context) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(context, "context");
        this.f95831d = container;
        this.f95832e = context;
        this.f95835h = -1;
        this.f95836i = -1;
        int intExtra = context.getIntent().getIntExtra("key_enter_fav_search_from", -1);
        this.f95836i = intExtra;
        String strValueOf = String.valueOf(context.getIntent().getStringExtra("key_to_user"));
        this.f95834g = strValueOf;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[FavFinderFilterUI] from = " + intExtra + ", toUser = " + strValueOf, null);
        ((com.tencent.mm.plugin.finder.service.z2) ((q00.f) bv4.n0.c(q00.f.class))).getClass();
        this.f95833f = new FinderGlobalFavFeedFragment("Masonry");
        b().f419179f = new s2(this);
    }

    @Override // q00.h
    public boolean J5(int i16) throws Resources.NotFoundException {
        c().B3(2, false);
        if (!(this.f95836i == 1) || b().f419177d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[onItemClick] position = " + i16 + ", un filter click", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[onItemClick] position = " + i16 + ", filter click", null);
        vz1.d2 d2VarC3 = a().C3(i16);
        if (d2VarC3 != null) {
            if (this.f95834g.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavFinderManager", "[showTransmitDialog] toUser empty, return", null);
            } else {
                ((b12.z) ((vz1.x3) bv4.n0.c(vz1.x3.class))).aa(this.f95832e, this.f95834g, d2VarC3, R.string.ya, true, new v2(this, d2VarC3));
            }
        }
        return true;
    }

    @Override // q00.h
    public void T(View view, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(view, "view");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[onItemLongClick] position = " + i16 + ", rawX = 0.0, rawY = 0.0", null);
        int i17 = (int) 0.0f;
        this.f95835h = i16;
        b().G3(view, this.f95835h, 0L, new int[]{i17, i17});
    }

    @Override // q00.h
    public void X2(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[onItemSelectStateChang] position = " + i16 + ", type = " + i17, null);
        if (!b().f419177d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[onItemSelectStateChang] not in more state, maybe finder fragment bug", null);
            return;
        }
        if (i17 == 111) {
            a().G3(i16);
        } else {
            a().I3(i16);
        }
        if (((ArrayList) a().F3()).isEmpty()) {
            b().B3(false);
        } else {
            b().B3(true);
        }
    }

    public final x02.d a() {
        MMActivity activity = this.f95832e;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(x02.d.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (x02.d) c1VarA;
    }

    public final x02.r b() {
        MMActivity activity = this.f95832e;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(x02.r.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (x02.r) c1VarA;
    }

    public final x02.s c() {
        MMActivity activity = this.f95832e;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(x02.s.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (x02.s) c1VarA;
    }
}
