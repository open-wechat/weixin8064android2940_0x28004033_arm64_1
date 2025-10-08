package y62;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew;
import com.tencent.mm.plugin.finder.live.widget.qy;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.g21;
import wq4.pa1;
import wq4.py1;
import wq4.ry1;
import wq4.v32;
import wq4.v61;
import wq4.w32;
import wq4.xa1;
import wq4.zz1;

/* loaded from: classes.dex */
public final class ta extends d72.b {

    /* renamed from: x */
    public static final da f431769x = new da(null);

    /* renamed from: m */
    public final String f431770m;

    /* renamed from: n */
    public qy f431771n;

    /* renamed from: o */
    public FinderLiveTaskBannerViewNew f431772o;

    /* renamed from: p */
    public pa1 f431773p;

    /* renamed from: q */
    public boolean f431774q;

    /* renamed from: r */
    public py1 f431775r;

    /* renamed from: s */
    public String f431776s;

    /* renamed from: t */
    public final oh5.g f431777t;

    /* renamed from: u */
    public final oh5.g f431778u;

    /* renamed from: v */
    public final String f431779v;

    /* renamed from: w */
    public final String f431780w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431770m = "LiveAnchorTaskBannerController";
        this.f431777t = oh5.h.a(new ea(this));
        this.f431778u = oh5.h.a(ca.f430360d);
        this.f431779v = "wxaliteb97bae038c43fd5cb3f1259a0690f499";
        this.f431780w = "pages/home";
    }

    public static final FinderLiveTaskBannerViewNew N3(ta taVar) {
        if (taVar.f431772o == null) {
            View viewInflate = com.tencent.mm.ui.ad.b(taVar.B3()).inflate(R.layout.dt8, (ViewGroup) null);
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew = viewInflate instanceof FinderLiveTaskBannerViewNew ? (FinderLiveTaskBannerViewNew) viewInflate : null;
            taVar.f431772o = finderLiveTaskBannerViewNew;
            if (finderLiveTaskBannerViewNew != null) {
                finderLiveTaskBannerViewNew.setOnClickListener(new ia(taVar));
            }
            FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew2 = taVar.f431772o;
            if (finderLiveTaskBannerViewNew2 != null) {
                finderLiveTaskBannerViewNew2.setOnSelectedListener(new ja(taVar));
            }
        }
        return taVar.f431772o;
    }

    public static final String O3(ta taVar, pa1 pa1Var) {
        if (taVar.Q3(pa1Var)) {
            String string = pa1Var != null ? pa1Var.getString(1) : null;
            if (string != null) {
                return string;
            }
        }
        return "";
    }

    public static void S3(ta taVar, ry1 ry1Var, int i16, Object obj) {
        oh5.f0 f0Var;
        FinderJumpInfo finderJumpInfo;
        if ((i16 & 1) != 0) {
            ry1Var = null;
        }
        String str = taVar.f431770m;
        if (ry1Var == null || (finderJumpInfo = (FinderJumpInfo) ry1Var.getCustom(17)) == null) {
            f0Var = null;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[openRewardLiteApp] info = " + ah0.b0.g(finderJumpInfo), null);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            Context contextB3 = taVar.B3();
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, contextB3, l0Var, 0, null, 8, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[openRewardLiteApp] open default}", null);
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            Context contextB32 = taVar.B3();
            Bundle bundle = new Bundle();
            bundle.putString("appId", taVar.f431779v);
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, taVar.f431780w);
            ((com.tencent.mm.feature.lite.i) g0Var).ae(contextB32, bundle, true, false, new na(taVar));
        }
    }

    public final FinderLiveTaskBannerViewNew P3() {
        ViewGroup viewGroup;
        com.tencent.mm.plugin.finder.live.plugin.ua uaVar = (com.tencent.mm.plugin.finder.live.plugin.ua) E3(com.tencent.mm.plugin.finder.live.plugin.ua.class);
        if (uaVar == null || (viewGroup = uaVar.f3734d) == null) {
            return null;
        }
        return (FinderLiveTaskBannerViewNew) viewGroup.findViewById(R.id.rnj);
    }

    public final boolean Q3(pa1 pa1Var) {
        if (pa1Var != null && pa1Var.getBoolean(0)) {
            String string = pa1Var.getString(1);
            if (!(string == null || string.length() == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean R3(py1 targetType) {
        kotlin.jvm.internal.o.g(targetType, "targetType");
        return this.f431775r == targetType;
    }

    public final void T3(zz1 action) {
        kotlin.jvm.internal.o.g(action, "action");
        pa1 pa1Var = ((zd2.v0) business(zd2.v0.class)).K5;
        if (pa1Var == null) {
            pa1Var = this.f431773p;
        }
        if (Q3(pa1Var)) {
            ld2.u.d(this, null, null, new oa(this, action, null), 3, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew;
        LinkedList list;
        super.onLiveMsg(g21Var);
        Object obj = null;
        if (g21Var != null && (list = g21Var.getList(14)) != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((xa1) next).getInteger(1) == 20120) {
                    obj = next;
                    break;
                }
            }
            obj = (xa1) obj;
        }
        if (obj == null || (finderLiveTaskBannerViewNew = this.f431772o) == null) {
            return;
        }
        ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.sx(true, finderLiveTaskBannerViewNew));
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        qb2.p9 p9Var = qb2.nc.f334695h;
        p9Var.f(39);
        p9Var.e(39, new v32(), new sa(this, w32.class), false);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        this.f431771n = new qy(B3(), getStore());
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null) {
            ((com.tencent.mm.plugin.finder.live.viewmodel.d4) d05.z.f207384a.a(mMActivityA3).a(com.tencent.mm.plugin.finder.live.viewmodel.d4.class)).f110579i.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new la(this));
        }
        LiveMutableData liveMutableData = (LiveMutableData) ((oh5.n) this.f431777t).getValue();
        if (liveMutableData != null) {
            liveMutableData.f105769d = true;
            liveMutableData.observe((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout, new ma(this));
        }
        if (((zd2.v0) getStore().getLiveRoomData().a(zd2.v0.class)).W4()) {
            qb2.p9 p9Var = qb2.nc.f334695h;
            p9Var.f(39);
            p9Var.e(39, new v32(), new sa(this, w32.class), false);
        }
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        qb2.nc.f334695h.f(39);
        this.f431772o = null;
        this.f431775r = null;
        this.f431776s = null;
        this.f431771n = null;
    }
}
