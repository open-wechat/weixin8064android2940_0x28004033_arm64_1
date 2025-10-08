package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class h2 implements s44.i0, View.OnClickListener, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f164016d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f164017e;

    /* renamed from: f, reason: collision with root package name */
    public final View f164018f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f164019g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f164020h;

    /* renamed from: i, reason: collision with root package name */
    public String f164021i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f164022m;

    /* renamed from: n, reason: collision with root package name */
    public b64.f f164023n;

    /* renamed from: o, reason: collision with root package name */
    public final View f164024o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f164025p;

    /* renamed from: q, reason: collision with root package name */
    public final r54.g1 f164026q;

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f164027r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f164028s;

    /* renamed from: t, reason: collision with root package name */
    public final String f164029t;

    /* renamed from: u, reason: collision with root package name */
    public String f164030u;

    /* renamed from: v, reason: collision with root package name */
    public final s44.m0 f164031v;

    /* renamed from: w, reason: collision with root package name */
    public long f164032w;

    /* renamed from: x, reason: collision with root package name */
    public long f164033x;

    public h2(Context context, RelativeLayout rootLayout, LinearLayout headerRoot, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootLayout, "rootLayout");
        kotlin.jvm.internal.o.g(headerRoot, "headerRoot");
        this.f164016d = rootLayout;
        this.f164017e = headerRoot;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45556d01, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f164018f = viewInflate;
        this.f164020h = context;
        this.f164027r = new HashMap();
        s44.f1 f1Var = new s44.f1();
        f1Var.r(true);
        f1Var.f351827h = false;
        f1Var.f351826g = 4;
        r54.a0 a0Var = new r54.a0(f1Var);
        this.f164026q = a0Var;
        a0Var.n(viewInflate);
        a0Var.f342502r1 = new d2(this);
        this.f164019g = (TextView) viewInflate.findViewById(R.id.oq8);
        View viewFindViewById = viewInflate.findViewById(R.id.b0s);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f164022m = (TextView) viewInflate.findViewById(R.id.opx);
        View viewFindViewById2 = viewInflate.findViewById(R.id.h5z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.om8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = viewInflate.findViewById(R.id.hxj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = viewInflate.findViewById(R.id.onw);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = viewInflate.findViewById(R.id.hwc);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f164024o = viewFindViewById6;
        this.f164025p = (TextView) viewInflate.findViewById(R.id.ope);
        imageView.setOutlineProvider(new p64.z1(true, true, is4.a.a(context, 10.0f)));
        imageView.setClipToOutline(true);
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j64.e eVar = (j64.e) zVar.a((AppCompatActivity) context).e(j64.e.class);
        if (eVar != null) {
            eVar.f277660e = new WeakReference(this);
        }
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        String strK = es2.n.k(1);
        kotlin.jvm.internal.o.f(strK, "getUnsignedMd5UInt(...)");
        this.f164029t = strK;
        this.f164030u = "";
        this.f164031v = new g2(this, context);
        SimpleDateFormat simpleDateFormat = s44.r1.f351856a;
    }

    @Override // s44.i0
    public void C(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.ProfileCardView", "forceHideCardView: " + z16, null);
        this.f164028s = z16;
        if (z16) {
            View view = this.f164018f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/ProfileCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/ProfileCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f164018f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/ProfileCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/ProfileCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // s44.n0
    public void X2(boolean z16) {
    }

    @Override // s44.n0
    public void Z1(boolean z16) {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void a(int i16) {
        this.f164026q.getClass();
    }

    @Override // s44.q0
    public void b() {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void c() {
        this.f164026q.getClass();
    }

    @Override // s44.q0
    public void d() {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void e(int i16) {
        this.f164026q.getClass();
    }

    @Override // s44.q0
    public void f() {
    }

    @Override // s44.s0
    public void f3(String str) throws JSONException {
        if (str == null || wk5.n0.K(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.ProfileCardView", "updateByStatusId: failed", null);
            return;
        }
        b64.f fVarR = r44.f0.f341985a.H().r(str);
        if (fVarR != null) {
            String str2 = fVarR.field_UserName;
            if (str2 == null) {
                str2 = "";
            }
            l(str2, fVarR);
        }
        ((r54.e1) this.f164026q).f342504s1 = this.f164031v;
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void g() {
        this.f164026q.getClass();
    }

    @Override // s44.n0
    public View getView() {
        return this.f164018f;
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void h(int i16) {
        this.f164026q.getClass();
    }

    @Override // s44.b1
    public void i(float f16, float f17, float f18) {
        ((r54.a0) this.f164026q).i(f16, f17, f18);
    }

    @Override // s44.n0
    public void j3(long j16) throws JSONException {
        long jC = nt0.kc.c();
        long j17 = this.f164032w;
        long j18 = jC - j17;
        f64.o.g(f64.o.f226133a, this.f164020h, 2L, null, null, j16, (j18 < 0 || j17 == 0) ? 0L : j18, 0L, 0L, null, null, 0L, 1996, null);
    }

    public final void k() {
        if (!TextUtils.equals(this.f164021i, tf1.a.a()) && m()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - this.f164033x) < 1000) {
                return;
            }
            this.f164033x = jCurrentTimeMillis;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(java.lang.String r37, b64.f r38) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 909
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.h2.l(java.lang.String, b64.f):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m() {
        /*
            r8 = this;
            b64.f r0 = r8.f164023n
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            java.lang.String r2 = r8.f164021i
            if (r2 != 0) goto Lb
            return r1
        Lb:
            int r2 = r0.field_MediaType
            java.lang.String r3 = "thumb"
            p64.n r4 = p64.n.f325388a
            r5 = 1
            if (r2 == r5) goto L6a
            r6 = 2
            if (r2 == r6) goto L40
            r54.g1 r2 = r8.f164026q
            r3 = r2
            r54.e1 r3 = (r54.e1) r3
            s44.h0 r3 = r3.k()
            if (r3 == 0) goto L2b
            boolean r3 = r3.j()
            if (r3 != r5) goto L2b
            r3 = r5
            goto L2c
        L2b:
            r3 = r1
        L2c:
            if (r3 == 0) goto La9
            r54.e1 r2 = (r54.e1) r2
            s44.h0 r2 = r2.k()
            if (r2 == 0) goto L3d
            boolean r2 = r2.l()
            if (r2 != r5) goto L3d
        L3c:
            r1 = r5
        L3d:
            r5 = r1
            goto La9
        L40:
            java.lang.String r2 = r0.field_StatusID
            java.lang.String r6 = r0.field_MediaThumbUrl
            java.lang.String r2 = r4.g(r3, r2, r6)
            java.lang.String r3 = r0.field_MediaThumbUrl
            if (r3 == 0) goto L55
            boolean r3 = wk5.n0.K(r3)
            if (r3 == 0) goto L53
            goto L55
        L53:
            r3 = r1
            goto L56
        L55:
            r3 = r5
        L56:
            if (r3 != 0) goto La9
            java.lang.String r3 = r0.field_MediaUrl
            if (r3 == 0) goto L62
            boolean r3 = wk5.n0.K(r3)
            if (r3 == 0) goto L63
        L62:
            r1 = r5
        L63:
            if (r1 != 0) goto La9
            boolean r5 = com.tencent.mm.vfs.w6.k(r2)
            goto La9
        L6a:
            java.lang.String r2 = r0.field_StatusID
            java.lang.String r6 = r0.field_MediaThumbUrl
            java.lang.String r2 = r4.g(r3, r2, r6)
            java.lang.String r3 = r0.field_StatusID
            java.lang.String r6 = r0.field_MediaUrl
            java.lang.String r7 = "image"
            java.lang.String r3 = r4.g(r7, r3, r6)
            java.lang.String r4 = r0.field_MediaThumbUrl
            if (r4 == 0) goto L89
            boolean r4 = wk5.n0.K(r4)
            if (r4 == 0) goto L87
            goto L89
        L87:
            r4 = r1
            goto L8a
        L89:
            r4 = r5
        L8a:
            if (r4 != 0) goto La9
            java.lang.String r4 = r0.field_MediaUrl
            if (r4 == 0) goto L99
            boolean r4 = wk5.n0.K(r4)
            if (r4 == 0) goto L97
            goto L99
        L97:
            r4 = r1
            goto L9a
        L99:
            r4 = r5
        L9a:
            if (r4 != 0) goto La9
            boolean r2 = com.tencent.mm.vfs.w6.k(r2)
            if (r2 == 0) goto L3d
            boolean r2 = com.tencent.mm.vfs.w6.k(r3)
            if (r2 == 0) goto L3d
            goto L3c
        La9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "isCanRef:"
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = " mtpe:"
            r1.append(r2)
            int r0 = r0.field_MediaType
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.TextStatus.ProfileCardView"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.h2.m():boolean");
    }

    @Override // s44.s0
    public void o2(String str) throws JSONException {
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        l(str, r44.f0.f341985a.M(str));
        ((r54.e1) this.f164026q).f342504s1 = this.f164031v;
    }

    @Override // s44.n0
    public void onBackPressed() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/ProfileCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.o4w) {
            k();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.ope && r44.f0.f341985a.M(this.f164021i) != null) {
            s44.d1 d1Var = new s44.d1();
            d1Var.f218984h = this.f164029t;
            d1Var.f218983g = false;
            d1Var.f218992s = 2;
            d1Var.f218993t = this.f164021i;
            b64.f fVar = this.f164023n;
            d1Var.E = fVar != null ? fVar.field_StatusID : null;
            d1Var.f218983g = true;
            d1Var.f218985i = 13L;
            e64.b0 b0Var = d1Var.f218980d;
            e64.o0 o0Var = b0Var != null ? b0Var.f219018g : null;
            if (o0Var != null) {
                o0Var.f219264e = fVar != null ? fVar.field_IconID : null;
            }
            s44.k1.f351836a.b(this.f164020h, d1Var, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/ProfileCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostClose() throws JSONException {
        ((r54.a0) this.f164026q).onPostClose();
        TextView textView = this.f164025p;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.f164022m;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPostOpen(boolean r6) throws org.json.JSONException {
        /*
            r5 = this;
            r54.g1 r0 = r5.f164026q
            r54.a0 r0 = (r54.a0) r0
            r0.onPostOpen(r6)
            java.lang.String r6 = r5.f164021i
            java.lang.String r0 = tf1.a.a()
            boolean r6 = android.text.TextUtils.equals(r6, r0)
            r0 = 0
            if (r6 != 0) goto L3f
            boolean r6 = r5.m()
            if (r6 == 0) goto L3f
            b64.f r6 = r5.f164023n
            if (r6 == 0) goto L32
            long r1 = r6.F0()
            r3 = 4
            long r1 = r1 & r3
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r1 = 1
            if (r6 == 0) goto L2e
            r6 = r1
            goto L2f
        L2e:
            r6 = r0
        L2f:
            if (r6 != r1) goto L32
            goto L33
        L32:
            r1 = r0
        L33:
            if (r1 == 0) goto L3f
            android.widget.TextView r6 = r5.f164025p
            if (r6 != 0) goto L3a
            goto L3f
        L3a:
            r1 = 8
            r6.setVisibility(r1)
        L3f:
            android.widget.TextView r6 = r5.f164022m
            if (r6 != 0) goto L44
            goto L47
        L44:
            r6.setVisibility(r0)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.h2.onPostOpen(boolean):void");
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreClose() {
        ((r54.a0) this.f164026q).onPreClose();
        this.f164018f.setClickable(true);
        RelativeLayout relativeLayout = this.f164016d;
        View viewFindViewById = relativeLayout.findViewById(R.id.ovx);
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(null);
        }
        relativeLayout.setOnTouchListener(null);
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreOpen() {
        ((r54.a0) this.f164026q).onPreOpen();
        this.f164018f.setClickable(false);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof t54.b) {
            com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
            ((t54.b) n1Var).getClass();
            s1VarD.s(5293, this);
            if (i16 == 0 && i17 == 0) {
                return;
            }
            Context context = this.f164020h;
            tw4.e1.r(context, context.getString(R.string.f49110jv3), "");
        }
    }
}
