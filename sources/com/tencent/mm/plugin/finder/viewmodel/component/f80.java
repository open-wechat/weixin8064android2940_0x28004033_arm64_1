package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.wechat.aff.finder.FinderPrefetchManager;
import gf5.ld0;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.al2;
import wq4.lt3;
import wq4.mo2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class f80 extends UIComponent implements il2.b {

    /* renamed from: p, reason: collision with root package name */
    public static mo2 f126319p;

    /* renamed from: d, reason: collision with root package name */
    public boolean f126320d;

    /* renamed from: e, reason: collision with root package name */
    public BaseFinderFeed f126321e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f126322f;

    /* renamed from: g, reason: collision with root package name */
    public bd0.r1 f126323g;

    /* renamed from: h, reason: collision with root package name */
    public bd f126324h;

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f126325i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f126326m;

    /* renamed from: n, reason: collision with root package name */
    public il2.a f126327n;

    /* renamed from: o, reason: collision with root package name */
    public long f126328o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f80(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126325i = new ConcurrentHashMap();
        this.f126326m = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }

    public static void G3(f80 f80Var, c75.s0 holder, boolean z16, int i16, int i17, boolean z17, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            z17 = false;
        }
        f80Var.getClass();
        kotlin.jvm.internal.o.g(holder, "holder");
        if (z17) {
            f80Var.f126326m.postUIDelayed(new a80(f80Var, holder, z16, i16, i17), 500L);
        }
    }

    public final boolean B3() {
        boolean zCanShowEduTipsWithKey = FinderPrefetchManager.getInstance().canShowEduTipsWithKey(ld0.emFinderNewbieGuideType_TingEntryGuide);
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        return zCanShowEduTipsWithKey || (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.J9).getValue()).p()).intValue() == 1);
    }

    public final String C3(long j16) {
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strS = fx1.b.s(j16);
        kotlin.jvm.internal.o.d(strS);
        return strS;
    }

    public final Map D3(BaseFinderFeed baseFinderFeed) {
        String string;
        String string2;
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("session_buffer", baseFinderFeed.c0());
        String str = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(1)) == null) {
            string = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string);
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(2)) != null) {
            str = string2;
        }
        lVarArr[2] = new oh5.l("finder_tab_context_id", str);
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        lVarArr[4] = new oh5.l("feed_id", Long.valueOf(baseFinderFeed.getItemId()));
        lVarArr[5] = new oh5.l("remind_feedid", Long.valueOf(this.f126328o));
        return ph5.c1.j(lVarArr);
    }

    public final void E3(c75.s0 s0Var, w70 w70Var, boolean z16) {
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        FrameLayout frameLayout = (FrameLayout) itemView.findViewById(R.id.t5i);
        if (frameLayout == null || frameLayout.getVisibility() == 8) {
            return;
        }
        Object parent = frameLayout.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            kotlinx.coroutines.l.d(getMainScope(), null, null, new z70(z16, this, frameLayout, w70Var, view, null), 3, null);
        }
    }

    public final void F3(BaseFinderFeed baseFinderFeed) {
        w70 w70VarJ3;
        FinderItem feedObject;
        FinderObject feedObject2;
        zd2 object_extend;
        lt3 lt3Var;
        com.tencent.mm.protobuf.g byteString;
        d05.u uVar = d05.u.f207372a;
        ((FinderVideoRecycler) ((ia0) uVar.e(pp2.f5.class).c(ia0.class))).P3(getActivity());
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) uVar.e(dz0.w6.class).a(FinderVideoRecycler.class);
        finderVideoRecycler.getClass();
        ah0.v.V(new n80(finderVideoRecycler));
        byte[] byteArray = new gf5.h20().toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (feedObject2 = feedObject.getFeedObject()) != null && (object_extend = feedObject2.getObject_extend()) != null && (lt3Var = (lt3) object_extend.getCustom(47)) != null && (byteString = lt3Var.getByteString(1)) != null) {
            byteArray = byteString.g();
        }
        if (baseFinderFeed != null && (w70VarJ3 = J3(baseFinderFeed)) != null) {
            w70VarJ3.f128165c = true;
        }
        ((o00.e) bv4.n0.c(o00.e.class)).getClass();
        ((mp2.g) ((o00.e) bv4.n0.c(o00.e.class))).da(getContext(), null, ph5.c1.k(new oh5.l("finderSleepModeJumpInfo", byteArray)));
    }

    public final void I3(BaseFinderFeed baseFinderFeed, v70 v70Var) {
        w70 w70VarJ3 = J3(baseFinderFeed);
        if (v70Var == v70.f128076f) {
            bd0.r1 r1Var = this.f126323g;
            if (r1Var != null) {
                r1Var.a();
            }
            this.f126323g = null;
        }
        if (w70VarJ3 != null) {
            kotlin.jvm.internal.o.g(v70Var, "<set-?>");
            w70VarJ3.f128164b = v70Var;
            this.f126325i.put(Long.valueOf(baseFinderFeed.getItemId()), w70VarJ3);
        }
    }

    public final w70 J3(BaseFinderFeed baseFinderFeed) {
        return (w70) this.f126325i.get(Long.valueOf(baseFinderFeed.getItemId()));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        c75.s0 s0Var;
        BaseFinderFeed baseFinderFeed;
        this.f126326m.removeCallbacksAndMessages(null);
        WeakReference weakReference = this.f126322f;
        if (weakReference != null && (s0Var = (c75.s0) weakReference.get()) != null && (baseFinderFeed = this.f126321e) != null) {
            E3(s0Var, J3(baseFinderFeed), false);
        }
        this.f126325i.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f80(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126325i = new ConcurrentHashMap();
        this.f126326m = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
    }
}
