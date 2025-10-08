package y62;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;

/* loaded from: classes3.dex */
public final class xb extends d72.b {

    /* renamed from: m */
    public boolean f432144m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3() {
        Intent intent;
        Intent intent2;
        Resources resources;
        Configuration configuration;
        Context contextP3 = P3();
        Integer numValueOf = (contextP3 == null || (resources = contextP3.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        com.tencent.mm.sdk.platformtools.m2.j("LiveChangeOrientationController", "try forceChangeScreenToLandscape", null);
        if (numValueOf != null && numValueOf.intValue() == 1) {
            Context contextP32 = P3();
            MMFinderUI mMFinderUI = contextP32 instanceof MMFinderUI ? (MMFinderUI) contextP32 : null;
            if (mMFinderUI != null) {
                mMFinderUI.getContext().getResources().getConfiguration().orientation = 2;
                AppCompatActivity context = mMFinderUI.getContext();
                if (!(context instanceof Activity)) {
                    context = null;
                }
                if (context != null && (intent2 = context.getIntent()) != null) {
                    intent2.putExtra("KEY_SUPPORT_RESET_FRAGMENT", true);
                }
                AppCompatActivity context2 = mMFinderUI.getContext();
                if (!(context2 instanceof Activity)) {
                    context2 = null;
                }
                if (context2 != null && (intent = context2.getIntent()) != null) {
                    intent.putExtra("KEY_PARAMS_RESET_LIVE", true);
                }
                mMFinderUI.S6(true);
                boolean z16 = false;
                mMFinderUI.setRequestedOrientation(0);
                qb2.nc ncVar = qb2.nc.f334681a;
                tb2.e eVar = qb2.nc.E;
                if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).W4()) {
                    z16 = true;
                }
                if (!z16) {
                    ((zd2.v0) business(zd2.v0.class)).f444198p2 = 1;
                }
                com.tencent.mm.sdk.platformtools.m2.j("LiveChangeOrientationController", "changeScreenToLandscape curOrientation:" + numValueOf + ",requestOrientation:" + mMFinderUI.getContext().getRequestedOrientation(), null);
            }
        }
    }

    public final void O3() {
        Intent intent;
        Intent intent2;
        Resources resources;
        Configuration configuration;
        com.tencent.mm.sdk.platformtools.m2.j("LiveChangeOrientationController", "try forceChangeScreenToPortrait", null);
        Context contextP3 = P3();
        Integer numValueOf = (contextP3 == null || (resources = contextP3.getResources()) == null || (configuration = resources.getConfiguration()) == null) ? null : Integer.valueOf(configuration.orientation);
        if (numValueOf != null && numValueOf.intValue() == 2) {
            Context contextP32 = P3();
            MMFinderUI mMFinderUI = contextP32 instanceof MMFinderUI ? (MMFinderUI) contextP32 : null;
            if (mMFinderUI != null) {
                mMFinderUI.getContext().getResources().getConfiguration().orientation = 1;
                AppCompatActivity context = mMFinderUI.getContext();
                if (!(context instanceof Activity)) {
                    context = null;
                }
                if (context != null && (intent2 = context.getIntent()) != null) {
                    intent2.putExtra("KEY_PARAMS_RESET_LIVE", true);
                }
                AppCompatActivity context2 = mMFinderUI.getContext();
                if (!(context2 instanceof Activity)) {
                    context2 = null;
                }
                if (context2 != null && (intent = context2.getIntent()) != null) {
                    intent.putExtra("KEY_SUPPORT_RESET_FRAGMENT", true);
                }
                mMFinderUI.S6(true);
                mMFinderUI.setRequestedOrientation(1);
                qb2.nc ncVar = qb2.nc.f334681a;
                tb2.e eVar = qb2.nc.E;
                if (!(eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).W4())) {
                    ((zd2.v0) business(zd2.v0.class)).f444198p2 = 0;
                }
                com.tencent.mm.sdk.platformtools.m2.j("LiveChangeOrientationController", "changeScreenToPortrait curOrientation:" + numValueOf + ",requestOrientation:" + mMFinderUI.getContext().getRequestedOrientation(), null);
            }
        }
    }

    public final Context P3() {
        Object obj = this.f208501e;
        View view = obj instanceof View ? (View) obj : null;
        if (view != null) {
            return view.getContext();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }
}
