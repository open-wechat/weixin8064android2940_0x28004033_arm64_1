package n72;

import ah0.b0;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.finder.assist.b3;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import ds.i0;
import kotlin.coroutines.Continuation;
import oh5.f0;
import org.json.JSONException;
import pp2.qa;
import s65.i2;
import s65.k2;
import s65.x5;
import tw4.e1;
import wq4.gk1;
import wq4.ny2;
import wq4.zw2;
import x52.nl;
import yc2.h0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class p extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public ny2 f309232m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public static final void N3(p pVar) {
        zw2 zw2Var;
        String string;
        zw2 zw2Var2;
        String string2;
        zw2 zw2Var3;
        StringBuilder sb6 = new StringBuilder("#launchGameLayout click. game:");
        gk1 gk1Var = ((v0) pVar.business(v0.class)).f444216s2;
        sb6.append(gk1Var != null ? gk1Var.getString(6) : null);
        sb6.append(", gameUserInfo:");
        ny2 ny2Var = pVar.f309232m;
        sb6.append(ny2Var != null ? b0.g(ny2Var) : null);
        m2.j("FinderLiveAnchorScreenCastLivingStatusController", sb6.toString(), null);
        gk1 gk1Var2 = ((v0) pVar.business(v0.class)).f444216s2;
        if (gk1Var2 != null) {
            String string3 = gk1Var2.getString(6);
            if (string3 == null) {
                string3 = "";
            }
            Intent launchIntentForPackage = pVar.B3().getPackageManager().getLaunchIntentForPackage(string3);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
            }
            ny2 ny2Var2 = pVar.f309232m;
            String string4 = (ny2Var2 == null || (zw2Var3 = (zw2) ny2Var2.getCustom(1)) == null) ? null : zw2Var3.getString(21);
            m2.j("FinderLiveAnchorScreenCastLivingStatusController", "[launchInternal] launchParams = " + string4, null);
            WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
            wXAppExtendObject.extInfo = string4;
            WXMediaMessage wXMediaMessage = new WXMediaMessage(wXAppExtendObject);
            wXMediaMessage.sdkVer = Build.SDK_INT;
            wXMediaMessage.messageExt = string4;
            i0 i0Var = (i0) n0.c(i0.class);
            Context contextB3 = pVar.B3();
            ny2 ny2Var3 = pVar.f309232m;
            String str = (ny2Var3 == null || (zw2Var2 = (zw2) ny2Var3.getCustom(1)) == null || (string2 = zw2Var2.getString(4)) == null) ? "" : string2;
            ny2 ny2Var4 = pVar.f309232m;
            String str2 = (ny2Var4 == null || (zw2Var = (zw2) ny2Var4.getCustom(1)) == null || (string = zw2Var.getString(0)) == null) ? "" : string;
            Bundle bundle = new Bundle();
            ((cs.c) i0Var).getClass();
            w.v(contextB3, str, wXMediaMessage, str2, "", 2, null, bundle);
        }
        ((h0) ((qa) n0.c(qa.class))).ic(5);
    }

    public static final Object O3(p pVar, ny2 ny2Var, Continuation continuation) throws JSONException {
        boolean z16;
        pVar.getClass();
        zw2 zw2Var = (zw2) ny2Var.getCustom(1);
        boolean z17 = false;
        if (zw2Var == null) {
            z16 = true;
        } else {
            String string = zw2Var.getString(1);
            if (string == null) {
                string = "";
            }
            String string2 = zw2Var.getString(4);
            String str = string2 != null ? string2 : "";
            boolean z18 = (str.length() > 0) && !b3.f96532a.b(pVar.B3(), str);
            if (z18) {
                e1.z(pVar.B3(), pVar.B3().getString(R.string.f3_, string), "", pVar.B3().getString(R.string.f46478x1), pVar.B3().getString(R.string.f46319sg), new a(pVar, zw2Var), b.f309205d);
                ((h0) ((qa) n0.c(qa.class))).ic(8);
            }
            z16 = !z18;
        }
        f0 f0Var = f0.f319900a;
        if (!z16) {
            m2.j("FinderLiveAnchorScreenCastLivingStatusController", "#startScreenCastPreview installCheck failed", null);
            return f0Var;
        }
        m2.j("FinderLiveAnchorScreenCastLivingStatusController", "#startScreenCastPreview installCheck success", null);
        th0.q qVar = th0.q.Q1;
        if (!(qVar != null)) {
            return f0Var;
        }
        if (qVar == null) {
            th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
        }
        th0.q qVar2 = th0.q.Q1;
        kotlin.jvm.internal.o.d(qVar2);
        zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
        if (zw2Var2 != null && zw2Var2.getInteger(18) == 1) {
            z17 = true;
        }
        Object objZ0 = qVar2.z0(!z17, pVar.A3(), continuation);
        return objZ0 == uh5.a.f373049d ? objZ0 : f0Var;
    }

    public final ViewGroup P3() {
        return (ViewGroup) G3(R.id.rn9, R.id.rn8);
    }

    public final MMPAGView Q3() {
        MMPAGView mMPAGView;
        ViewGroup viewGroupP3 = P3();
        if (viewGroupP3 == null || (mMPAGView = (MMPAGView) viewGroupP3.findViewById(R.id.roh)) == null) {
            return null;
        }
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        mMPAGView.o(nl.f420402a.a(x5.K1));
        return mMPAGView;
    }

    public final View R3() {
        ViewGroup viewGroupP3 = P3();
        if (viewGroupP3 != null) {
            return viewGroupP3.findViewById(R.id.rel);
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        ld2.u.d(this, null, null, new c(this, h0Var, null), 3, null);
        ld2.u.d(this, null, null, new e(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroupP3 = P3();
        if (viewGroupP3 != null) {
            viewGroupP3.setVisibility(8);
        }
        MMPAGView mMPAGViewQ3 = Q3();
        if (mMPAGViewQ3 != null) {
            AssetManager assets = B3().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGViewQ3.k(assets, "finder_screen_cast_recording_red.pag");
        }
        MMPAGView mMPAGViewQ32 = Q3();
        if (mMPAGViewQ32 != null) {
            mMPAGViewQ32.setRepeatCount(0);
        }
        MMPAGView mMPAGViewQ33 = Q3();
        if (mMPAGViewQ33 != null) {
            mMPAGViewQ33.g();
        }
        ViewGroup viewGroupP32 = P3();
        View viewFindViewById = viewGroupP32 != null ? viewGroupP32.findViewById(R.id.reg) : null;
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new l(this));
        }
        View viewR3 = R3();
        if (viewR3 != null) {
            viewR3.setOnClickListener(new n(this));
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        MMPAGView mMPAGViewQ3 = Q3();
        if (mMPAGViewQ3 != null) {
            mMPAGViewQ3.n();
        }
        MMPAGView mMPAGViewQ32 = Q3();
        if (mMPAGViewQ32 != null) {
            mMPAGViewQ32.h();
        }
    }
}
