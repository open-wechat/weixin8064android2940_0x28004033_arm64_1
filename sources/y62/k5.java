package y62;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class k5 extends d72.b {

    /* renamed from: m */
    public ViewGroup f431081m;

    /* renamed from: n */
    public LinearLayout f431082n;

    /* renamed from: o */
    public ImageView f431083o;

    /* renamed from: p */
    public TextView f431084p;

    /* renamed from: q */
    public final di5.b f431085q;

    /* renamed from: r */
    public String f431086r;

    /* renamed from: s */
    public kotlinx.coroutines.q2 f431087s;

    /* renamed from: t */
    public final Map f431088t;

    /* renamed from: u */
    public final Map f431089u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431085q = new b5(this);
        this.f431086r = "";
        this.f431088t = new LinkedHashMap();
        this.f431089u = new LinkedHashMap();
    }

    public static final boolean N3(k5 k5Var, String str, float f16, String str2, String str3, float f17, float f18, float f19, float f26, String str4, String str5) {
        vh0.p pVar;
        k5Var.getClass();
        if (((Number) x52.nl.f420402a.h().p()).intValue() == 0) {
            return false;
        }
        ei0.v0 v0Var = qb2.nc.f334685c;
        if ((v0Var == null || (pVar = v0Var.D) == null || !pVar.f381735i) ? false : true) {
            return false;
        }
        String strT3 = k5Var.T3(str);
        if (strT3.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#executeAnimationCommand widgetBucketKey is empty, return", null);
        }
        v4 v4Var = (v4) ((LinkedHashMap) k5Var.f431088t).get(strT3);
        if (v4Var != null) {
            kotlinx.coroutines.q2 q2Var = v4Var.f431964f;
            if ((q2Var != null && q2Var.a()) || v4Var.f431961c.f()) {
                return false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#executeAnimationCommand ready: sdkUserId=" + str + " aspect=" + f16 + " gestureId=" + str2 + " randomId=" + str3 + " transX=" + f17 + " transY=" + f18 + " rotation=" + f19 + " scale=" + f26 + " giftComboId=" + str4 + " giftSoundId=" + str5, null);
        ld2.u.d(k5Var, null, null, new y4(k5Var, str, str2, f16, f17, f18, f19, f26, str4, str5, null), 3, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object O3(y62.k5 r18, wq4.rk1 r19, y62.v4 r20, h82.d r21, float r22, float r23, float r24, float r25, java.lang.String r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.k5.O3(y62.k5, wq4.rk1, y62.v4, h82.d, float, float, float, float, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object P3(y62.k5 r16, wq4.rk1 r17, y62.v4 r18, h82.d r19, float r20, float r21, float r22, float r23, java.lang.String r24, kotlin.coroutines.Continuation r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 501
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.k5.P3(y62.k5, wq4.rk1, y62.v4, h82.d, float, float, float, float, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void Q3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#cleanAllStreamWidget", null);
        Map map = this.f431088t;
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            ((v4) entry.getValue()).f431961c.n();
            FrameLayout frameLayout = ((v4) entry.getValue()).f431959a;
            ViewParent parent = frameLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(frameLayout);
            }
        }
        ((LinkedHashMap) map).clear();
    }

    public final void R3(int i16, String comboId, long j16) {
        kotlin.jvm.internal.o.g(comboId, "comboId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#enterGiftMode " + i16 + ' ' + comboId + " totalShowTime=" + j16, null);
        if (((Number) x52.nl.f420402a.h().p()).intValue() == 0) {
            return;
        }
        if (!(th0.q.Q1 != null)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#enterGiftMode not anchor, return", null);
            return;
        }
        S3();
        if (j16 == 0) {
            return;
        }
        kotlinx.coroutines.q2 q2Var = this.f431087s;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f431087s = ld2.u.d(this, null, null, new w4(this, comboId, j16, i16, null), 3, null);
    }

    public final void S3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#exitGiftMode", null);
        this.f431086r = "";
        LinearLayout linearLayout = this.f431082n;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (u4.f431880n.c(getStore().getLiveRoomData())) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#exitGiftMode turn off elable.", null);
        e4 e4Var = (e4) controller(e4.class);
        if (e4Var == null) {
            return;
        }
        e4Var.N3(false);
    }

    public final String T3(String str) {
        return str.length() == 0 ? "anchor_self" : (kotlin.jvm.internal.o.b(str, ((zd2.x0) business(zd2.x0.class)).f444316p.f411178n) || this.f431089u.containsKey(str)) ? str : "";
    }

    public final void U3(LinkedHashMap map) {
        kotlin.jvm.internal.o.g(map, "map");
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            sb6.append(((String) entry.getKey()) + ':' + entry.getValue() + ' ');
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#cleanAllStreamWidget " + ((Object) sb6), null);
        Map map2 = this.f431089u;
        ((LinkedHashMap) map2).clear();
        map2.putAll(map);
        Q3();
    }

    public final void V3(String info) {
        kotlin.jvm.internal.o.g(info, "info");
        if (th0.q.Q1 != null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        if (((Number) x52.nl.f420402a.h().p()).intValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectPagController", "#onViewMount FINDER_LIVE_GESTURE_EFFECT_CONFIG false", null);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) G3(R.id.ezp, R.id.ezo);
        if (viewGroup != null) {
            this.f431081m = (ViewGroup) viewGroup.findViewById(R.id.gqn);
            if (th0.q.Q1 != null) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            this.f431082n = (LinearLayout) viewGroup.findViewById(R.id.gqr);
            this.f431083o = (ImageView) viewGroup.findViewById(R.id.gqq);
            this.f431084p = (TextView) viewGroup.findViewById(R.id.gqs);
            viewGroup.requestLayout();
        }
        boolean z16 = th0.q.Q1 != null;
        di5.b l16 = this.f431085q;
        if (z16) {
            ei0.v0 v0Var = qb2.nc.f334685c;
            if (v0Var != null) {
                kotlin.jvm.internal.o.g(l16, "l");
                ((ArrayList) v0Var.f221500r1).add(l16);
            }
            if (th0.q.Q1 == null) {
                th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
            }
            th0.q qVar = th0.q.Q1;
            kotlin.jvm.internal.o.d(qVar);
            qVar.N1 = new z4(this);
            return;
        }
        ei0.v0 v0Var2 = qb2.nc.f334685c;
        if (v0Var2 != null) {
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) v0Var2.f221500r1).add(l16);
        } else if (pluginLayout instanceof FinderLiveReplayPluginLayout) {
            xj2.k1 k1VarA = xj2.k1.f424159r.a();
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) k1VarA.f424162a).add(l16);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        LinearLayout linearLayout = this.f431082n;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        this.f431082n = null;
        this.f431083o = null;
        this.f431084p = null;
        this.f431081m = null;
        this.f431086r = "";
        S3();
        Q3();
        boolean z16 = th0.q.Q1 != null;
        di5.b l16 = this.f431085q;
        if (z16) {
            ei0.v0 v0Var = qb2.nc.f334685c;
            if (v0Var != null) {
                kotlin.jvm.internal.o.g(l16, "l");
                ((ArrayList) v0Var.f221500r1).remove(l16);
            }
            if (th0.q.Q1 == null) {
                th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
            }
            th0.q qVar = th0.q.Q1;
            kotlin.jvm.internal.o.d(qVar);
            qVar.N1 = null;
            return;
        }
        ei0.v0 v0Var2 = qb2.nc.f334685c;
        if (v0Var2 != null) {
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) v0Var2.f221500r1).remove(l16);
        } else if (pluginLayout instanceof FinderLiveReplayPluginLayout) {
            xj2.k1 k1VarA = xj2.k1.f424159r.a();
            kotlin.jvm.internal.o.g(l16, "l");
            ((ArrayList) k1VarA.f424162a).remove(l16);
        }
    }
}
