package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import org.json.JSONException;
import wq4.nx2;

/* loaded from: classes3.dex */
public final class ki implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f107174d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f107175e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f107176f;

    /* renamed from: g, reason: collision with root package name */
    public final qd2.t f107177g;

    /* renamed from: h, reason: collision with root package name */
    public final String f107178h;

    /* renamed from: i, reason: collision with root package name */
    public final String f107179i;

    /* renamed from: m, reason: collision with root package name */
    public final String f107180m;

    /* renamed from: n, reason: collision with root package name */
    public final ViewGroup f107181n;

    /* renamed from: o, reason: collision with root package name */
    public pk0.f0 f107182o;

    /* renamed from: p, reason: collision with root package name */
    public final ConstraintLayout f107183p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f107184q;

    /* renamed from: r, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f107185r;

    public ki(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107174d = context;
        this.f107175e = buContext;
        this.f107176f = statusMonitor;
        this.f107177g = tVar;
        this.f107178h = "FinderLiveGamePromoteBubble";
        this.f107179i = "PORTRAIT_ACTIONFinderLiveGamePromoteBubble";
        this.f107180m = "PORTRAIT_ACTION_BUNDLE_OPEN_GAME_PROMOTION";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.dag, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f107181n = viewGroup;
        this.f107183p = (ConstraintLayout) viewGroup.findViewById(R.id.b8g);
        this.f107185r = new fi(this);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGamePromoteBubble", "initGameBubble", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f107177g;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (string == null) {
            string = "";
        }
        if (kotlin.jvm.internal.o.b(string, this.f107179i)) {
            nx2 nx2Var = new nx2();
            Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
            byte[] byteArray = bundle2 != null ? bundle2.getByteArray(this.f107180m) : null;
            if (byteArray == null) {
                return;
            }
            try {
                nx2Var.parseFrom(byteArray);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a(ViewGroup viewGroup, nx2 nx2Var, pk0.f0 f0Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f107178h, "createFrameSetView", null);
        Context context = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MagicSclViewContainer magicSclViewContainer = new MagicSclViewContainer(context, null, 0, 6, null);
        String string = nx2Var.getString(0);
        if (string != null) {
            magicSclViewContainer.d(string);
        }
        magicSclViewContainer.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
        viewGroup.addView(magicSclViewContainer);
        magicSclViewContainer.setLayoutParams(layoutParams);
        magicSclViewContainer.a(f0Var);
        magicSclViewContainer.bringToFront();
        magicSclViewContainer.getId();
        c(nx2Var);
    }

    public final void b(qd2.u uVar) {
        ViewGroup viewGroup = this.f107181n;
        WeImageView weImageView = (WeImageView) viewGroup.findViewById(R.id.eqy);
        ((ConstraintLayout) viewGroup.findViewById(R.id.b8g)).setOnClickListener(new gi(this, uVar));
        if (md2.k4.f304092a.C1(this.f107175e)) {
            weImageView.setVisibility(4);
        } else {
            weImageView.setVisibility(0);
            weImageView.setOnClickListener(new hi(uVar));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    public final void c(nx2 nx2Var) {
        pk0.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f107178h, "updateDynamicBubbleData", null);
        String string = nx2Var.getString(0);
        com.tencent.mm.protobuf.g byteString = nx2Var.getByteString(1);
        String strI = byteString != null ? byteString.i() : null;
        nx2Var.getLong(2);
        if (string == null || strI == null) {
            return;
        }
        if (string.length() > 0) {
            if (!(strI.length() > 0) || (f0Var = this.f107182o) == null) {
                return;
            }
            pk0.f0.b(f0Var, strI, string, null, 4, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.u) {
            qd2.u uVar = (qd2.u) data;
            b(uVar);
            c(uVar.f335638v);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
        String str = this.f107178h;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onBubbleDel", null);
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f107185r;
        ConstraintLayout constraintLayout = this.f107183p;
        constraintLayout.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        com.tencent.mm.sdk.platformtools.m2.j(str, "releaseDynamicCardEnv", null);
        this.f107184q = false;
        constraintLayout.removeAllViews();
        pk0.f0 f0Var = this.f107182o;
        if (f0Var != null) {
            ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).fa(f0Var.f327876e);
        }
        this.f107182o = null;
        ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).getClass();
        o34.m mVar = o34.m.f316349a;
        if (mVar.c()) {
            o34.p pVar = o34.m.f316350b;
            if (pVar != null) {
                pVar.C = null;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SurfaceApp.MagicLiveCardMgr", "setFinderLiveCallback not open!", null);
        }
        ((z90.r) ((aa0.x) bv4.n0.c(aa0.x.class))).getClass();
        mVar.a(2000L);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        return this.f107181n;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0180  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ki.j(java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.b8g;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void onPause() {
        pk0.f0 f0Var = this.f107182o;
        if (f0Var != null) {
            f0Var.e();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void onResume() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j(this.f107178h, "onResume", null);
        pk0.f0 f0Var = this.f107182o;
        if (f0Var != null) {
            f0Var.i();
        }
        pk0.f0 f0Var2 = this.f107182o;
        if (f0Var2 != null) {
            f0Var2.f();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void p0(Bundle bundle, long j16) {
    }
}
