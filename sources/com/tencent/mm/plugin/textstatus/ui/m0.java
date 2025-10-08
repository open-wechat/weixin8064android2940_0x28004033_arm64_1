package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.StatusLikeUIChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.rtmp.TXLiveConstants;
import dl.vx;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class m0 implements s44.n0, s44.p0, View.OnClickListener {
    public final FrameLayout A;
    public final View.OnAttachStateChangeListener B;
    public final MiniStatusCardView$likeUIChangeEvent$1 C;
    public String D;
    public String E;
    public long F;
    public final s44.m0 G;
    public e64.o0 H;
    public y45.r I;

    /* renamed from: J, reason: collision with root package name */
    public View.OnClickListener f164145J;
    public s44.m0 K;

    /* renamed from: d, reason: collision with root package name */
    public final s44.f1 f164146d;

    /* renamed from: e, reason: collision with root package name */
    public final String f164147e;

    /* renamed from: f, reason: collision with root package name */
    public final View f164148f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f164149g;

    /* renamed from: h, reason: collision with root package name */
    public final View f164150h;

    /* renamed from: i, reason: collision with root package name */
    public final View f164151i;

    /* renamed from: m, reason: collision with root package name */
    public final WeImageView f164152m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f164153n;

    /* renamed from: o, reason: collision with root package name */
    public final View f164154o;

    /* renamed from: p, reason: collision with root package name */
    public b64.f f164155p;

    /* renamed from: q, reason: collision with root package name */
    public final FrameLayout f164156q;

    /* renamed from: r, reason: collision with root package name */
    public final r54.h1 f164157r;

    /* renamed from: s, reason: collision with root package name */
    public final View f164158s;

    /* renamed from: t, reason: collision with root package name */
    public final View f164159t;

    /* renamed from: u, reason: collision with root package name */
    public final ViewGroup f164160u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f164161v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f164162w;

    /* renamed from: x, reason: collision with root package name */
    public final ViewGroup f164163x;

    /* renamed from: y, reason: collision with root package name */
    public final ViewGroup f164164y;

    /* renamed from: z, reason: collision with root package name */
    public final View f164165z;

    /* JADX WARN: Type inference failed for: r7v0, types: [com.tencent.mm.plugin.textstatus.ui.MiniStatusCardView$likeUIChangeEvent$1, com.tencent.mm.sdk.event.IListener] */
    public m0(final Context context, s44.f1 showParam) {
        View view;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(showParam, "showParam");
        this.f164146d = showParam;
        this.f164147e = "MicroMsg.TextStatus.MiniStatusCardView@" + hashCode();
        oh5.h.a(h0.f164013d);
        oh5.h.a(i0.f164055d);
        oh5.h.a(new j0(this));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.don, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f164148f = viewInflate;
        this.f164149g = context;
        g0 g0Var = new g0(this);
        this.B = g0Var;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        ?? r76 = new IListener<StatusLikeUIChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.textstatus.ui.MiniStatusCardView$likeUIChangeEvent$1
            {
                this.__eventId = 779616605;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                StatusLikeUIChangeEvent event = (StatusLikeUIChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                m0 m0Var = this.f163521d;
                b64.f fVar = m0Var.f164155p;
                if (fVar == null) {
                    return false;
                }
                if (!tf1.a.a().equals(fVar.field_UserName)) {
                    vx vxVar = event.f52207g;
                    String str = vxVar.f214415b;
                    String str2 = vxVar.f214416c;
                    if (!str.equals(fVar.field_UserName)) {
                        return false;
                    }
                    if (str2 == null || wk5.n0.K(str2)) {
                        com.tencent.mm.sdk.platformtools.m2.j(m0Var.f164147e, "likeUIChangeEvent: failed, ".concat(str), null);
                        return false;
                    }
                    boolean zB = kotlin.jvm.internal.o.b(str2, fVar.field_StatusID);
                    Context context2 = context;
                    if (!zB) {
                        if (vxVar.f214414a) {
                            kotlin.jvm.internal.o.g(context2, "context");
                            d05.z zVar = d05.z.f207384a;
                            if (!(context2 instanceof AppCompatActivity)) {
                                throw new IllegalStateException("Check failed.".toString());
                            }
                            ((lc) zVar.a((AppCompatActivity) context2).a(lc.class)).B3(str2);
                            return false;
                        }
                        kotlin.jvm.internal.o.g(context2, "context");
                        d05.z zVar2 = d05.z.f207384a;
                        if (!(context2 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((lc) zVar2.a((AppCompatActivity) context2).a(lc.class)).C3(str2);
                        return false;
                    }
                    boolean z16 = vxVar.f214414a;
                    WeImageView weImageView = m0Var.f164152m;
                    if (z16) {
                        if (weImageView != null) {
                            weImageView.setImageResource(R.raw.icon_filled_awesome_status);
                        }
                        if (weImageView != null) {
                            weImageView.setIconColor(is4.a.d(context2, R.color.Red_100));
                        }
                    } else {
                        if (weImageView != null) {
                            weImageView.setImageResource(R.raw.icon_filled_awesome_status);
                        }
                        if (weImageView != null) {
                            weImageView.setIconColor(is4.a.d(context2, R.color.f35393an));
                        }
                    }
                    if (vxVar.f214414a) {
                        kotlin.jvm.internal.o.g(context2, "context");
                        d05.z zVar3 = d05.z.f207384a;
                        if (!(context2 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((lc) zVar3.a((AppCompatActivity) context2).a(lc.class)).B3(str2);
                        if (weImageView != null) {
                            weImageView.setTag(Boolean.TRUE);
                        }
                    } else {
                        kotlin.jvm.internal.o.g(context2, "context");
                        d05.z zVar4 = d05.z.f207384a;
                        if (!(context2 instanceof AppCompatActivity)) {
                            throw new IllegalStateException("Check failed.".toString());
                        }
                        ((lc) zVar4.a((AppCompatActivity) context2).a(lc.class)).C3(str2);
                        if (weImageView != null) {
                            weImageView.setTag(Boolean.FALSE);
                        }
                    }
                }
                return true;
            }
        };
        this.C = r76;
        r54.k kVar = new r54.k(showParam);
        this.f164157r = kVar;
        kVar.n(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.opk);
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(context, R.dimen.f36443b3));
        }
        this.f164152m = (WeImageView) viewInflate.findViewById(R.id.b0s);
        this.f164153n = (ImageView) viewInflate.findViewById(R.id.h7m);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.ope);
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        this.f164164y = (ViewGroup) viewInflate.findViewById(R.id.r7i);
        this.f164165z = viewInflate.findViewById(R.id.f43677ow3);
        this.f164156q = (FrameLayout) viewInflate.findViewById(R.id.hyw);
        this.f164150h = viewInflate.findViewById(R.id.hvz);
        this.f164151i = viewInflate.findViewById(R.id.hvp);
        this.A = (FrameLayout) viewInflate.findViewById(R.id.hyc);
        View viewFindViewById = viewInflate.findViewById(R.id.f40189b03);
        this.f164158s = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.b0y);
        this.f164159t = viewFindViewById2;
        this.f164154o = viewInflate.findViewById(R.id.owd);
        this.f164160u = (ViewGroup) viewInflate.findViewById(R.id.hye);
        this.f164161v = (TextView) viewInflate.findViewById(R.id.f43600om5);
        this.f164162w = (TextView) viewInflate.findViewById(R.id.oqx);
        this.f164163x = (ViewGroup) viewInflate.findViewById(R.id.hxg);
        if (showParam.k(128)) {
            viewInflate.setOutlineProvider(new p64.z1(true, true, is4.a.a(context, 12.0f)));
            viewInflate.setClipToOutline(true);
        }
        if (viewFindViewById == null) {
            view = viewFindViewById2;
        } else {
            int i16 = showParam.k(512) ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            view = viewFindViewById2;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/StatusShowParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/StatusShowParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (showParam.k(65536)) {
            if (view != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                View view2 = view;
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/StatusShowParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/StatusShowParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (view != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            View view3 = view;
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/StatusShowParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "<init>", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/StatusShowParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new f0(this));
        }
        viewInflate.addOnAttachStateChangeListener(g0Var);
        r76.alive();
        this.D = "";
        this.E = "";
        this.G = new k0(this);
    }

    @Override // s44.n0
    public void X2(boolean z16) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        View view = this.f164154o;
        if (z16) {
            if (view == null || (layoutParams2 = view.getLayoutParams()) == null) {
                return;
            }
            layoutParams2.height = -2;
            return;
        }
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = 0;
        if (view == null) {
            return;
        }
        view.setLayoutParams(layoutParams);
    }

    @Override // s44.n0
    public void Z1(boolean z16) throws JSONException {
        f64.o oVar = f64.o.f226133a;
        if (z16) {
            f64.o.g(oVar, this.f164149g, 72L, null, this.f164155p, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        } else {
            f64.o.g(oVar, this.f164149g, 71L, null, this.f164155p, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(b64.f r10) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.m0.a(b64.f):void");
    }

    @Override // s44.q0
    public void b() {
        String str = this.f164147e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[onStatusShowResume]", null);
        y45.r rVar = this.I;
        boolean z16 = false;
        boolean zD = rVar != null ? rVar.d() : false;
        if (this.f164146d.k(32) && !zD) {
            z16 = true;
        }
        if (z16 && iv0.m.c()) {
            iv0.m.j();
        }
        y45.r rVar2 = this.I;
        if (rVar2 != null) {
            rVar2.i();
        }
        y45.r rVar3 = this.I;
        if (rVar3 != null) {
            rVar3.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "playVideo() called textureView:null", null);
        ((r54.k) this.f164157r).s();
        j54.a aVarH = r44.f0.f341985a.H();
        b64.f fVar = this.f164155p;
        aVarH.k(fVar != null ? fVar.field_UserName : null, fVar != null ? fVar.field_StatusID : null);
    }

    @Override // s44.q0
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f164147e, "[onStatusShowDestroy]", null);
        FrameLayout frameLayout = this.f164156q;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        r54.h1 h1Var = this.f164157r;
        ((r54.k) h1Var).q();
        h1Var.getClass();
        y45.r rVar = this.I;
        if (rVar != null) {
            rVar.h();
        }
        y45.r rVar2 = this.I;
        if (rVar2 != null) {
            rVar2.f();
        }
        y45.r rVar3 = this.I;
        if (rVar3 != null) {
            rVar3.onDestroy();
        }
        this.I = null;
        this.H = null;
        dead();
    }

    @Override // s44.q0
    public void f() {
        String str = this.f164147e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "[onStatusShowPause]", null);
        y45.r rVar = this.I;
        if (rVar != null) {
            rVar.h();
        }
        y45.r rVar2 = this.I;
        if (rVar2 != null) {
            rVar2.f();
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "pauseVideo() called textureView:null state:null ", null);
        ((r54.k) this.f164157r).i();
    }

    @Override // s44.s0
    public void f3(String str) {
        boolean z16 = str == null || wk5.n0.K(str);
        String str2 = this.f164147e;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "updateByStatusId: failed", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "updateByStatusId: " + str, null);
        b64.f fVarR = r44.f0.f341985a.H().r(str);
        this.f164155p = fVarR;
        String str3 = fVarR != null ? fVarR.field_UserName : null;
        s44.p0.g3(this, str3 == null ? "" : str3, fVarR, null, 4, null);
    }

    @Override // s44.n0
    public View getView() {
        return this.f164148f;
    }

    @Override // s44.b1
    public void i(float f16, float f17, float f18) {
    }

    @Override // s44.p0
    public void j(String username, b64.f fVar, e64.u0 u0Var) throws JSONException {
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.sdk.platformtools.m2.j(this.f164147e, "update() called with: username = " + username + ", info = " + fVar + ", extraParam = " + u0Var, null);
        this.f164155p = fVar;
        if (fVar == null) {
            View view = this.f164148f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        String field_StatusID = fVar.field_StatusID;
        kotlin.jvm.internal.o.f(field_StatusID, "field_StatusID");
        new t54.a0(username, this, field_StatusID);
        y80.e eVar = (y80.e) ((z80.e) bv4.n0.c(z80.e.class));
        Context context = this.f164149g;
        e64.p0 p0Var = (e64.p0) eVar.ya(context, 9, e64.p0.class);
        s44.f1 f1Var = this.f164146d;
        if (p0Var != null) {
            p0Var.f219287e = username;
            p0Var.f219292m = f1Var.f351826g;
        }
        if (f1Var.f351826g == 3) {
            r44.f0.f341985a.H().k(fVar.field_UserName, fVar.field_StatusID);
        }
        r54.h1 h1Var = this.f164157r;
        r54.k kVar = (r54.k) h1Var;
        if (!kVar.j(username, fVar, u0Var)) {
            View view2 = this.f164148f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.f164148f;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "update", "(Ljava/lang/String;Lcom/tencent/mm/plugin/textstatus/model/storage/TextStatusItem;Lcom/tencent/mm/plugin/textstatus/proto/TextStatusCardShowExtraParam;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zK = f1Var.k(32768);
        View view4 = this.f164165z;
        if (!zK || c.d(this.f164155p, ((r54.k) h1Var).k())) {
            if (view4 != null) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (view4 != null) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "updateMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ImageView imageView = this.f164153n;
        if (imageView != null) {
            imageView.getVisibility();
        }
        View view5 = this.f164148f;
        view5.setOnClickListener(this);
        ViewGroup viewGroup = this.f164164y;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new l0(fVar, this));
        }
        e64.p0 p0Var2 = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 9, e64.p0.class);
        if (p0Var2 != null) {
            if (TextUtils.equals(p0Var2.f219286d, this.D) && TextUtils.equals(this.E, fVar.field_StatusID)) {
                return;
            }
            if (!f1Var.k(16384)) {
                e64.p0 p0Var3 = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 9, e64.p0.class);
                if (p0Var3 != null) {
                    Object tag = view5.getTag(R.id.nwq);
                    Integer num = tag instanceof Integer ? (Integer) tag : null;
                    p0Var3.f219294o = num != null ? num.intValue() : 0;
                    f64.o.g(f64.o.f226133a, this.f164149g, 1L, null, this.f164155p, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
                }
                this.F = nt0.kc.c();
            }
            this.D = p0Var2.f219286d;
            String str = fVar.field_StatusID;
            if (str == null) {
                str = "";
            }
            this.E = str;
        }
        long j16 = fVar.field_CreateTime * 1000;
        boolean zK2 = f1Var.k(131072);
        ViewGroup viewGroup2 = this.f164160u;
        ViewGroup viewGroup3 = this.f164163x;
        if (zK2) {
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            TextView textView = this.f164161v;
            if (textView != null) {
                textView.setText(DateFormat.format(context.getString(R.string.juz), j16).toString());
            }
            TextView textView2 = this.f164162w;
            if (textView2 != null) {
                textView2.setText(DateFormat.format(context.getString(R.string.jxk), j16).toString());
            }
        } else {
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
        try {
            a(fVar);
        } catch (Throwable unused) {
        }
        kVar.V = this.G;
    }

    @Override // s44.n0
    public void j3(long j16) throws JSONException {
        long jC = nt0.kc.c();
        long j17 = this.F;
        long j18 = jC - j17;
        f64.o.g(f64.o.f226133a, this.f164149g, 2L, null, this.f164155p, j16, (j18 < 0 || j17 == 0) ? 0L : j18, 0L, 0L, null, null, 0L, 1988, null);
    }

    @Override // s44.s0
    public void o2(String str) {
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f164147e, "update: " + str, null);
        b64.f fVarM = r44.f0.f341985a.M(str);
        this.f164155p = fVarM;
        s44.p0.g3(this, str, fVarM, null, 4, null);
    }

    @Override // s44.n0
    public void onBackPressed() {
        y45.r rVar = this.I;
        if (rVar != null) {
            rVar.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onClick() called with: v = ");
        sb6.append(view);
        sb6.append(' ');
        sb6.append(view != null ? Integer.valueOf(view.getId()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f164147e, sb6.toString(), null);
        View.OnClickListener onClickListener = this.f164145J;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null) {
            numValueOf.intValue();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MiniStatusCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
