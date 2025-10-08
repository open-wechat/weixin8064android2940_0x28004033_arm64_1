package com.tencent.mm.plugin.sns.ui.sheet;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GetSnsObjectDetailEvent;
import com.tencent.mm.autogen.events.ReturnSnsObjectDetailEvent;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kz2.b;
import m04.j2;
import m04.k2;
import m04.l2;
import m04.n2;
import m04.o2;
import m04.p2;
import m04.q2;
import m04.s0;
import m04.s2;
import m04.t0;
import m04.t2;
import m04.u2;
import m04.v2;
import oh5.g;
import oh5.h;
import oh5.n;
import pw3.x0;
import r05.d;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eB'\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u00a2\u0006\u0004\b\f\u0010\rJ\b\u0010\u0004\u001a\u00020\u0003H\u0007J\b\u0010\u0005\u001a\u00020\u0003H\u0007\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog;", "Lr05/d;", "Landroidx/lifecycle/x;", "Loh5/f0;", "refreshDataOnContextResume", "checkDismissOnContextDestroy", "Landroid/content/Context;", "uiContext", "", "mLocalId", "exposeScene", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "<init>", "(Landroid/content/Context;III)V", "SnsObjectDetailEventListener", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsGroupDialog extends d implements x {
    public static final /* synthetic */ int M = 0;
    public final g A;
    public final g B;
    public final g C;
    public final g D;
    public final g E;
    public final g F;
    public SnsObjectDetailEventListener G;
    public boolean H;
    public final ArrayList I;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f160571J;
    public boolean K;
    public final g L;

    /* renamed from: r, reason: collision with root package name */
    public final Context f160572r;

    /* renamed from: s, reason: collision with root package name */
    public final int f160573s;

    /* renamed from: t, reason: collision with root package name */
    public final int f160574t;

    /* renamed from: u, reason: collision with root package name */
    public final int f160575u;

    /* renamed from: v, reason: collision with root package name */
    public SnsObject f160576v;

    /* renamed from: w, reason: collision with root package name */
    public int f160577w;

    /* renamed from: x, reason: collision with root package name */
    public int f160578x;

    /* renamed from: y, reason: collision with root package name */
    public final g f160579y;

    /* renamed from: z, reason: collision with root package name */
    public final g f160580z;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog$SnsObjectDetailEventListener;", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/ReturnSnsObjectDetailEvent;", "Ljava/lang/ref/WeakReference;", "Lcom/tencent/mm/plugin/sns/ui/sheet/SnsGroupDialog;", "weakRef", "<init>", "(Ljava/lang/ref/WeakReference;)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
    public static final class SnsObjectDetailEventListener extends IListener<ReturnSnsObjectDetailEvent> {

        /* renamed from: d, reason: collision with root package name */
        public final WeakReference f160581d;

        /* renamed from: e, reason: collision with root package name */
        public final String f160582e;

        public SnsObjectDetailEventListener(WeakReference<SnsGroupDialog> weakReference) {
            super(b0.f50648d);
            this.f160581d = weakReference;
            this.f160582e = "MicroMsg.SnsObjectDetailEventListener[" + hashCode() + ']';
            this.__eventId = -1656522510;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
        @Override // com.tencent.mm.sdk.event.IListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean callback(com.tencent.mm.sdk.event.IEvent r12) {
            /*
                r11 = this;
                java.lang.String r0 = "callback"
                java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$SnsObjectDetailEventListener"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                com.tencent.mm.autogen.events.ReturnSnsObjectDetailEvent r12 = (com.tencent.mm.autogen.events.ReturnSnsObjectDetailEvent) r12
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
                java.lang.String r2 = "event"
                kotlin.jvm.internal.o.g(r12, r2)
                r2 = 0
                r3 = 0
                java.lang.String r4 = r11.f160582e
                java.lang.ref.WeakReference r5 = r11.f160581d
                if (r5 != 0) goto L23
                java.lang.String r12 = "callback: snsGroupDialog weakRef null"
                com.tencent.mm.sdk.platformtools.m2.j(r4, r12, r3)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                goto Lc6
            L23:
                java.lang.Object r5 = r5.get()
                com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog r5 = (com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog) r5
                if (r5 != 0) goto L35
                java.lang.String r12 = "callback: snsGroupDialog had destroy"
                com.tencent.mm.sdk.platformtools.m2.j(r4, r12, r3)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                goto Lc6
            L35:
                dl.bs r12 = r12.f52058g
                com.tencent.mm.protocal.protobuf.SnsObject r12 = r12.f212437a
                r6 = 1
                if (r12 == 0) goto La3
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "returnSnsObjectDetailEventListener snsid:"
                r7.<init>(r8)
                long r8 = r12.Id
                r7.append(r8)
                java.lang.String r7 = r7.toString()
                com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r3)
                com.tencent.mm.protocal.protobuf.SnsObject r7 = com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.D(r5)
                if (r7 == 0) goto L67
                com.tencent.mm.protocal.protobuf.SnsObject r7 = com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.D(r5)
                if (r7 == 0) goto L65
                long r7 = r7.Id
                long r9 = r12.Id
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 != 0) goto L65
                r2 = r6
            L65:
                if (r2 == 0) goto Lc2
            L67:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r7 = "ReturnSnsObjectDetailEvent snsObject id:"
                r2.<init>(r7)
                com.tencent.mm.protocal.protobuf.SnsObject r7 = com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.D(r5)
                if (r7 == 0) goto L7b
                long r7 = r7.Id
                java.lang.Long r7 = java.lang.Long.valueOf(r7)
                goto L7d
            L7b:
                java.lang.String r7 = "-1"
            L7d:
                r2.append(r7)
                java.lang.String r2 = r2.toString()
                com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
                java.lang.String r2 = "access$setMSnsObject$p"
                java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                r5.f160576v = r12
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                com.tencent.mm.protocal.protobuf.SnsObject r12 = com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.D(r5)
                java.lang.String r2 = "access$initView"
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
                r5.H(r12)
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
                goto Lc2
            La3:
                com.tencent.mm.protocal.protobuf.SnsObject r12 = com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.D(r5)
                if (r12 != 0) goto Lc2
                android.content.Context r12 = r5.getContext()
                android.content.Context r2 = r5.getContext()
                r3 = 2131776990(0x7f1055de, float:1.9185468E38)
                java.lang.String r2 = is4.a.r(r2, r3)
                com.tencent.mm.plugin.sns.ui.sheet.a r3 = new com.tencent.mm.plugin.sns.ui.sheet.a
                r3.<init>(r5)
                java.lang.String r4 = ""
                tw4.e1.s(r12, r2, r4, r3)
            Lc2:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                r2 = r6
            Lc6:
                com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.SnsObjectDetailEventListener.callback(com.tencent.mm.sdk.event.IEvent):boolean");
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public void dead() {
            SnsMethodCalculate.markStartTimeMs("dead", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$SnsObjectDetailEventListener");
            m2.j(this.f160582e, "dead: ", null);
            super.dead();
            SnsMethodCalculate.markEndTimeMs("dead", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog$SnsObjectDetailEventListener");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SnsGroupDialog(Context uiContext, int i16, int i17, int i18) {
        super(uiContext);
        o.g(uiContext, "uiContext");
        this.f160572r = uiContext;
        this.f160573s = i16;
        this.f160574t = i17;
        this.f160575u = i18;
        this.f160579y = h.a(new v2(this));
        this.f160580z = h.a(new u2(this));
        this.A = h.a(new m04.m2(this));
        this.B = h.a(new t2(this));
        this.C = h.a(new n2(this));
        this.D = h.a(new o2(this));
        this.E = h.a(new s2(this));
        this.F = h.a(l2.f301770d);
        this.I = new ArrayList();
        this.f160571J = new ArrayList();
        this.L = h.a(new k2(this));
        y yVar = uiContext instanceof y ? (y) uiContext : null;
        if (yVar != null) {
            m2.j("MicroMsg.SnsGroupDialog", "init: addObserver to " + uiContext, null);
            yVar.getLifecycle().a(this);
        }
    }

    public static final /* synthetic */ ArrayList C(SnsGroupDialog snsGroupDialog) {
        SnsMethodCalculate.markStartTimeMs("access$getItems$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        ArrayList arrayList = snsGroupDialog.f160571J;
        SnsMethodCalculate.markEndTimeMs("access$getItems$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        return arrayList;
    }

    public static final /* synthetic */ SnsObject D(SnsGroupDialog snsGroupDialog) {
        SnsMethodCalculate.markStartTimeMs("access$getMSnsObject$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        SnsObject snsObject = snsGroupDialog.f160576v;
        SnsMethodCalculate.markEndTimeMs("access$getMSnsObject$p", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        return snsObject;
    }

    @Override // r05.d
    public void B() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        super.B();
        m2.j("MicroMsg.SnsGroupDialog", "[" + hashCode() + "] onDismiss", null);
        SnsObjectDetailEventListener snsObjectDetailEventListener = this.G;
        if (snsObjectDetailEventListener != null) {
            snsObjectDetailEventListener.dead();
        }
        Object obj = this.f160572r;
        y yVar = obj instanceof y ? (y) obj : null;
        if (yVar != null) {
            m2.j("MicroMsg.SnsGroupDialog", "onDismiss: removeObserver to " + obj, null);
            yVar.getLifecycle().c(this);
        }
        View viewE = E();
        boolean z16 = false;
        if (viewE != null && viewE.getVisibility() == 0) {
            z16 = true;
        }
        if (z16) {
            SnsObject snsObject = this.f160576v;
            l0.f155111l0.L(this.f160574t, this.H, x0.s0(snsObject != null ? snsObject.Id : 0L));
        }
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
    }

    public final View E() {
        SnsMethodCalculate.markStartTimeMs("getEditGroup", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        View view = (View) ((n) this.A).getValue();
        SnsMethodCalculate.markEndTimeMs("getEditGroup", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        return view;
    }

    public final s0 F(int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getLabelItem", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        String strG = ((b) lz2.a.a()).g(String.valueOf(i16));
        if (strG == null) {
            strG = "";
        }
        List listJ = ((b) lz2.a.a()).j(String.valueOf(i16));
        s0 s0Var = new s0(z16 ? 3 : 2, null, new t0(i16, strG, listJ != null ? listJ.size() : 0), null, 10, null);
        SnsMethodCalculate.markEndTimeMs("getLabelItem", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        return s0Var;
    }

    public final WxRecyclerView G() {
        SnsMethodCalculate.markStartTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((n) this.f160580z).getValue();
        SnsMethodCalculate.markEndTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        return wxRecyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x076d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fa A[PHI: r21
  0x01fa: PHI (r21v3 java.lang.String) = (r21v1 java.lang.String), (r21v5 java.lang.String) binds: [B:69:0x01f8, B:49:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(com.tencent.mm.protocal.protobuf.SnsObject r43) {
        /*
            Method dump skipped, instructions count: 1915
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.H(com.tencent.mm.protocal.protobuf.SnsObject):void");
    }

    @androidx.lifecycle.l0(m.ON_DESTROY)
    public final void checkDismissOnContextDestroy() {
        SnsMethodCalculate.markStartTimeMs("checkDismissOnContextDestroy", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        m2.j("MicroMsg.SnsGroupDialog", "checkDismissWhenContextDestroy: dialog lifecycle state:" + ((androidx.lifecycle.b0) getLifecycle()).f7280c.name(), null);
        if (((androidx.lifecycle.b0) getLifecycle()).f7280c != androidx.lifecycle.n.DESTROYED) {
            B();
        }
        SnsMethodCalculate.markEndTimeMs("checkDismissOnContextDestroy", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void refreshDataOnContextResume() {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog.refreshDataOnContextResume():void");
    }

    @Override // r05.d
    public View y() {
        SnsMethodCalculate.markStartTimeMs("inflateContentView", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.crx, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        SnsMethodCalculate.markEndTimeMs("inflateContentView", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        return viewInflate;
    }

    @Override // r05.d
    public void z() {
        WxRecyclerView wxRecyclerViewG;
        View viewFindViewById;
        SnsMethodCalculate.markStartTimeMs("initContentView", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        super.z();
        m2.j("MicroMsg.SnsGroupDialog", "[" + hashCode() + "] initContentView", null);
        if (this.G == null) {
            m2.j("MicroMsg.SnsGroupDialog", "initContentView: create SnsObjectDetailEventListener", null);
            this.G = new SnsObjectDetailEventListener(new WeakReference(this));
        }
        SnsObjectDetailEventListener snsObjectDetailEventListener = this.G;
        if (snsObjectDetailEventListener != null) {
            snsObjectDetailEventListener.alive();
        }
        View view = this.f341335i;
        if (view != null && (viewFindViewById = view.findViewById(R.id.f40426bz2)) != null) {
            viewFindViewById.setOnClickListener(new p2(this));
        }
        WxRecyclerView wxRecyclerViewG2 = G();
        if (wxRecyclerViewG2 != null) {
            SnsMethodCalculate.markStartTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
            WxLinearLayoutManager wxLinearLayoutManager = (WxLinearLayoutManager) ((n) this.E).getValue();
            SnsMethodCalculate.markEndTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
            wxRecyclerViewG2.setLayoutManager(wxLinearLayoutManager);
        }
        WxRecyclerView wxRecyclerViewG3 = G();
        if ((wxRecyclerViewG3 != null ? wxRecyclerViewG3.getAdapter() : null) == null && (wxRecyclerViewG = G()) != null) {
            SnsMethodCalculate.markStartTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
            j2 j2Var = (j2) ((n) this.L).getValue();
            SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
            wxRecyclerViewG.setAdapter(j2Var);
        }
        WxRecyclerView wxRecyclerViewG4 = G();
        if (wxRecyclerViewG4 != null) {
            wxRecyclerViewG4.N(new q2(this));
        }
        SnsMethodCalculate.markStartTimeMs("initSnsObject", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        StringBuilder sb6 = new StringBuilder("initSnsObject mLocalId:");
        int i16 = this.f160573s;
        sb6.append(i16);
        m2.j("MicroMsg.SnsGroupDialog", sb6.toString(), null);
        GetSnsObjectDetailEvent getSnsObjectDetailEvent = new GetSnsObjectDetailEvent();
        getSnsObjectDetailEvent.f51757g.f213588a = i16;
        getSnsObjectDetailEvent.e();
        this.f160576v = getSnsObjectDetailEvent.f51758h.f213669a;
        StringBuilder sb7 = new StringBuilder("initSnsObject try find snsObject localId:");
        sb7.append(i16);
        sb7.append(", snsObject id:");
        SnsObject snsObject = this.f160576v;
        sb7.append(snsObject != null ? Long.valueOf(snsObject.Id) : "null");
        m2.j("MicroMsg.SnsGroupDialog", sb7.toString(), null);
        SnsMethodCalculate.markEndTimeMs("initSnsObject", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
        H(this.f160576v);
        SnsMethodCalculate.markEndTimeMs("initContentView", "com.tencent.mm.plugin.sns.ui.sheet.SnsGroupDialog");
    }
}
