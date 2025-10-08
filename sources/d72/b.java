package d72;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import ei0.v0;
import md2.k4;
import qb2.dd;
import qb2.nc;

/* loaded from: classes3.dex */
public abstract class b extends LiveRoomController implements l0, h72.b0 {

    /* renamed from: d */
    public final String f208500d;

    /* renamed from: e */
    public kc f208501e;

    /* renamed from: f */
    public int f208502f;

    /* renamed from: g */
    public di5.a f208503g;

    /* renamed from: h */
    public di5.a f208504h;

    /* renamed from: i */
    public k0 f208505i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f208500d = "BaseLiveRoomController";
    }

    public static /* synthetic */ void M3(b bVar, aj0.b bVar2, Bundle bundle, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: statusChange");
        }
        if ((i16 & 2) != 0) {
            bundle = null;
        }
        bVar.L3(bVar2, bundle);
    }

    public final MMActivity A3() {
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        Context context = view != null ? view.getContext() : null;
        if (context instanceof MMActivity) {
            return (MMActivity) context;
        }
        return null;
    }

    public final Context B3() {
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            return mMActivityA3;
        }
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    public final dd C3() {
        kc kcVar = this.f208501e;
        if (kcVar != null) {
            return kcVar.provideFinderLiveAssistant();
        }
        return null;
    }

    public v0 D3() {
        v0 tRTCLiveCore;
        kc kcVar = this.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null && (tRTCLiveCore = k0Var.getTRTCLiveCore()) != null) {
            return tRTCLiveCore;
        }
        nc ncVar = nc.f334681a;
        return nc.f334685c;
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i E3(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        kc kcVar = this.f208501e;
        if (kcVar != null) {
            return kcVar.getPlugin(modelClass);
        }
        return null;
    }

    public final View F3(int i16) {
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            return view.findViewById(i16);
        }
        return null;
    }

    public final View G3(int i16, int i17) {
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        if (view == null) {
            return null;
        }
        View viewFindViewById = view.findViewById(i17);
        if (viewFindViewById != null) {
            return viewFindViewById;
        }
        ViewStub viewStub = (ViewStub) view.findViewById(i16);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        return viewInflate instanceof View ? viewInflate : null;
    }

    public final boolean I3() {
        Resources resources;
        Configuration configuration;
        Resources resources2;
        Resources resources3;
        Resources resources4;
        Configuration configuration2;
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        Context context = view != null ? view.getContext() : null;
        StringBuilder sb6 = new StringBuilder("isLandscape orientation: ");
        sb6.append((context == null || (resources4 = context.getResources()) == null || (configuration2 = resources4.getConfiguration()) == null) ? null : Integer.valueOf(configuration2.orientation));
        sb6.append(" context: ");
        sb6.append(context);
        sb6.append("  hashCode: ");
        Configuration configuration3 = (context == null || (resources3 = context.getResources()) == null) ? null : resources3.getConfiguration();
        sb6.append(configuration3 != null ? configuration3.hashCode() : 0);
        sb6.append(" configuration: ");
        sb6.append((context == null || (resources2 = context.getResources()) == null) ? null : resources2.getConfiguration());
        m2.j(this.f208500d, sb6.toString(), null);
        return (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? false : true;
    }

    public final void J3(String tag, String str) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(str, "str");
        m2.j(tag, hashCode() + ' ' + str, null);
    }

    public final void K3(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (k4.f304092a.A1()) {
            callback.invoke();
            return;
        }
        this.f208503g = callback;
        kc kcVar = this.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            k0Var.onPortraitAction(((zd2.v0) business(zd2.v0.class)).X1, ((zd2.v0) business(zd2.v0.class)).W1, null, null);
        }
    }

    public final void L3(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        kc kcVar = this.f208501e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
        if (k0Var != null) {
            k0Var.statusChange(status, bundle);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public final void afterViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        pluginLayout.postDelayed(new a(this), 600L);
    }

    @Override // d72.l0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        this.f208503g = null;
        this.f208504h = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
    }
}
