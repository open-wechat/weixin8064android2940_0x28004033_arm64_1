package com.tencent.mm.plugin.textstatus.ui.card;

import android.app.Activity;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.StatusCardFeedItemScrollEvent;
import com.tencent.mm.autogen.events.StatusExpandMiniCardEvent;
import com.tencent.mm.autogen.events.StatusSquareItemScrollEvent;
import com.tencent.mm.plugin.textstatus.ui.cb;
import com.tencent.mm.plugin.textstatus.ui.e3;
import com.tencent.mm.plugin.textstatus.ui.t1;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxTextStatusSwitch;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.MMPAGView;
import d05.z;
import dl.xx;
import iv0.m;
import j64.g;
import j64.i;
import j64.j;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import kotlin.jvm.internal.o;
import r54.m1;
import rg0.j1;
import s44.n0;
import tf1.a;
import v55.c1;

/* loaded from: classes10.dex */
public final class TextStatusCardFeedUIC extends UIComponent {
    public WeakReference A;
    public StatusCardFeedItemScrollEvent B;
    public StatusExpandMiniCardEvent C;
    public final IListener D;

    /* renamed from: d, reason: collision with root package name */
    public boolean f163830d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f163831e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f163832f;

    /* renamed from: g, reason: collision with root package name */
    public String f163833g;

    /* renamed from: h, reason: collision with root package name */
    public String f163834h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f163835i;

    /* renamed from: m, reason: collision with root package name */
    public final Map f163836m;

    /* renamed from: n, reason: collision with root package name */
    public final Set f163837n;

    /* renamed from: o, reason: collision with root package name */
    public int f163838o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f163839p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference f163840q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f163841r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f163842s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f163843t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f163844u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f163845v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f163846w;

    /* renamed from: x, reason: collision with root package name */
    public String f163847x;

    /* renamed from: y, reason: collision with root package name */
    public final GestureDetector f163848y;

    /* renamed from: z, reason: collision with root package name */
    public final GestureDetector f163849z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStatusCardFeedUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f163833g = "";
        this.f163834h = "";
        this.f163835i = new LinkedHashMap();
        this.f163836m = new LinkedHashMap();
        this.f163837n = new LinkedHashSet();
        this.f163838o = -1;
        this.f163839p = new HashMap();
        this.f163843t = true;
        this.f163847x = "SCENE_DEFAULT";
        this.f163848y = new GestureDetector(activity, new j(this));
        this.f163849z = new GestureDetector(activity, new g(this, activity));
        final b0 b0Var = b0.f50648d;
        this.D = new IListener<StatusSquareItemScrollEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC$squareScrollListener$1
            {
                this.__eventId = 525584091;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusSquareItemScrollEvent event = (StatusSquareItemScrollEvent) iEvent;
                o.g(event, "event");
                xx xxVar = event.f52209g;
                int i16 = xxVar.f214606b;
                int i17 = xxVar.f214607c;
                String str = xxVar.f214605a;
                TextStatusCardFeedUIC textStatusCardFeedUIC = this.f163850d;
                textStatusCardFeedUIC.getIntent().putExtra("KEY_START_CARD_ANIM_X_OFFSET", i16);
                textStatusCardFeedUIC.getIntent().putExtra("KEY_START_CARD_ANIM_Y_OFFSET", i17);
                textStatusCardFeedUIC.getIntent().putExtra("KEY_USER_NAME", str);
                return false;
            }
        };
    }

    public final t1 B3() {
        s0 s0Var;
        WeakReference weakReference = this.f163831e;
        if (weakReference == null) {
            m2.e("MicroMsg.TextStatus.TextStatusCardFeedUIC", "getActivateMultiStatusCardView error,null ref", null);
            return null;
        }
        s0 s0Var2 = (s0) weakReference.get();
        if (s0Var2 == null) {
            m2.e("MicroMsg.TextStatus.TextStatusCardFeedUIC", "getActivateMultiStatusCardView error,null holder", null);
            return null;
        }
        Object obj = s0Var2.f20434h;
        if (obj == null) {
            m2.e("MicroMsg.TextStatus.TextStatusCardFeedUIC", "getActivateMultiStatusCardView error,null tag", null);
            return null;
        }
        if (!(obj instanceof t1)) {
            m2.e("MicroMsg.TextStatus.TextStatusCardFeedUIC", "getActivateMultiStatusCardView error,wrong type:" + obj, null);
            return null;
        }
        WeakReference weakReference2 = this.f163831e;
        Object obj2 = (weakReference2 == null || (s0Var = (s0) weakReference2.get()) == null) ? null : s0Var.f20434h;
        t1 t1Var = obj2 instanceof t1 ? (t1) obj2 : null;
        if (t1Var == null) {
            m2.e("MicroMsg.TextStatus.TextStatusCardFeedUIC", "getActivateMultiStatusCardView fail", null);
        }
        return t1Var;
    }

    public final n0 C3() {
        s0 s0VarD3 = D3();
        Object obj = s0VarD3 != null ? s0VarD3.f20434h : null;
        if (obj instanceof e3) {
            return (e3) obj;
        }
        return null;
    }

    public final s0 D3() {
        WeakReference weakReference = this.f163832f;
        if (weakReference != null) {
            return (s0) weakReference.get();
        }
        return null;
    }

    public final m1 E3() {
        String str = this.f163847x;
        return o.b(str, "SCENE_MORE_TAB") ? true : o.b(str, "SCENE_CONTACT_PROFILE") ? this.f163844u ? m1.f342564e : m1.f342565f : m1.f342563d;
    }

    public final boolean F3() {
        return (getIntent().getIntExtra("KEY_START_CARD_ANIM_X_OFFSET", -1) == -1 || getIntent().getIntExtra("KEY_START_CARD_ANIM_Y_OFFSET", -1) == -1) ? false : true;
    }

    public final void G3(RelativeLayout itemView, int i16, int i17, boolean z16) {
        MMPAGView mMPAGView;
        s0 s0Var;
        o.g(itemView, "itemView");
        WeakReference weakReference = this.f163840q;
        Object obj = (weakReference == null || (s0Var = (s0) weakReference.get()) == null) ? null : s0Var.f20434h;
        e3 e3Var = obj instanceof e3 ? (e3) obj : null;
        String str = e3Var != null ? e3Var.f163932p : null;
        if (str == null ? false : o.b(str, a.a())) {
            m2.j("MicroMsg.TextStatus.TextStatusCardFeedUIC", "playLikePAG: skip", null);
            return;
        }
        WeakReference weakReference2 = this.A;
        if (weakReference2 != null && (mMPAGView = (MMPAGView) weakReference2.get()) != null) {
            mMPAGView.n();
        }
        MMPAGView mMPAGView2 = new MMPAGView(getActivity());
        int dimension = (int) getActivity().getResources().getDimension(R.dimen.f36501ci);
        itemView.addView(mMPAGView2);
        ViewGroup.LayoutParams layoutParams = mMPAGView2.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.width = dimension;
            layoutParams2.height = dimension;
            if (z16) {
                int i18 = i16 + dimension;
                if (i18 > itemView.getWidth()) {
                    layoutParams2.addRule(11, -1);
                    layoutParams2.removeRule(9);
                    layoutParams2.rightMargin = itemView.getWidth() - i18;
                    layoutParams2.leftMargin = 0;
                } else {
                    layoutParams2.addRule(9, -1);
                    layoutParams2.removeRule(11);
                    layoutParams2.leftMargin = i16;
                    layoutParams2.rightMargin = 0;
                }
                int i19 = dimension + i17;
                if (i19 > itemView.getHeight()) {
                    layoutParams2.addRule(12, -1);
                    layoutParams2.removeRule(10);
                    layoutParams2.bottomMargin = itemView.getHeight() - i19;
                    layoutParams2.topMargin = 0;
                } else {
                    layoutParams2.addRule(10, -1);
                    layoutParams2.removeRule(12);
                    layoutParams2.topMargin = i17;
                    layoutParams2.bottomMargin = 0;
                }
            } else {
                layoutParams2.addRule(13, -1);
            }
        }
        mMPAGView2.a(new i(mMPAGView2, itemView));
        mMPAGView2.o(c1.f378898a.g(new RepairerConfigRfxTextStatusSwitch()) == 1);
        AssetManager assets = getContext().getAssets();
        o.f(assets, "getAssets(...)");
        mMPAGView2.k(assets, "status_like_bmp.pag");
        mMPAGView2.g();
        mMPAGView2.setRotation(z16 ? new Random().nextInt(31) - 15 : 0);
        this.A = new WeakReference(mMPAGView2);
    }

    public final void I3() {
        m2.j("MicroMsg.TextStatus.TextStatusCardFeedUIC", "reset: ", null);
        Map map = this.f163835i;
        Iterator it = ((LinkedHashMap) map).values().iterator();
        while (it.hasNext()) {
            ((n0) it.next()).d();
        }
        ((LinkedHashMap) map).clear();
        ((LinkedHashMap) this.f163836m).clear();
        this.f163839p.clear();
        this.D.dead();
        this.f163837n.clear();
        this.f163832f = null;
        this.f163831e = null;
        this.f163838o = -1;
        this.f163833g = "";
        this.f163834h = "";
    }

    public final void J3(di5.a aVar) {
        if (this.f163843t) {
            s0 s0VarD3 = D3();
            Object obj = s0VarD3 != null ? s0VarD3.f20434h : null;
            n0 n0Var = obj instanceof n0 ? (n0) obj : null;
            if (n0Var != null) {
                n0Var.b();
            }
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    public final void K3(boolean z16) {
        WeakReference weakReference = this.f163831e;
        s0 s0Var = weakReference != null ? (s0) weakReference.get() : null;
        Object obj = s0Var != null ? s0Var.f20434h : null;
        if (obj instanceof t1) {
            t1 t1Var = (t1) obj;
            int initScrollIndex = t1Var.getInitScrollIndex();
            t1Var.i(initScrollIndex, z16, false);
            t1Var.f(initScrollIndex);
            t1Var.h(initScrollIndex);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        s0 s0VarD3 = D3();
        Object obj = s0VarD3 != null ? s0VarD3.f20434h : null;
        n0 n0Var = obj instanceof n0 ? (n0) obj : null;
        if (n0Var != null) {
            n0Var.onBackPressed();
        }
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("KEY_FROM_SCENE");
        if (stringExtra == null) {
            stringExtra = "SCENE_DEFAULT";
        }
        this.f163847x = stringExtra;
        if (o.b(stringExtra, "SCENE_DEFAULT") || o.b(this.f163847x, "SCENE_HISTORY_FEED")) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_TEXT_STATUS_CARD_FEED_ENTER_TIMES_INT;
            int iR = r2VarD.r(y2Var, 0);
            this.f163830d = iR < 3;
            j1.u().d().x(y2Var, Integer.valueOf(iR + 1));
        }
        if (F3()) {
            this.D.alive();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        if (m.c()) {
            m.j();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        I3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        boolean z16 = false;
        this.f163846w = false;
        s0 s0VarD3 = D3();
        Object obj = s0VarD3 != null ? s0VarD3.f20434h : null;
        n0 n0Var = obj instanceof n0 ? (n0) obj : null;
        if (n0Var != null) {
            n0Var.f();
        }
        Object[] objArr = new Object[1];
        Activity context = getContext();
        objArr[0] = context != null ? Boolean.valueOf(context.isFinishing()) : null;
        m2.j("MicroMsg.TextStatus.TextStatusCardFeedUIC", "onPause() called isFinishing:%s", objArr);
        Activity context2 = getContext();
        if (context2 != null && context2.isFinishing()) {
            z16 = true;
        }
        if (z16) {
            s0 s0VarD32 = D3();
            Object obj2 = s0VarD32 != null ? s0VarD32.f20434h : null;
            n0 n0Var2 = obj2 instanceof n0 ? (n0) obj2 : null;
            if (n0Var2 != null) {
                n0Var2.j3(203L);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        this.f163846w = true;
        if (o.b(this.f163847x, "SCENE_HISTORY_FEED")) {
            Activity context = getContext();
            o.g(context, "context");
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(cb.class);
            o.f(c1VarA, "get(...)");
            ((cb) c1VarA).B3(true);
        }
        J3(null);
        m2.j("MicroMsg.TextStatus.TextStatusCardFeedUIC", "onResume() called", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
    }
}
