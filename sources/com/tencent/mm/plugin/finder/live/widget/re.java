package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class re extends f implements com.tencent.mm.plugin.finder.live.viewmodel.g3 {

    /* renamed from: z, reason: collision with root package name */
    public static final int f113029z = 30 * 2;

    /* renamed from: h, reason: collision with root package name */
    public MMEditText f113030h;

    /* renamed from: i, reason: collision with root package name */
    public View f113031i;

    /* renamed from: m, reason: collision with root package name */
    public View f113032m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f113033n;

    /* renamed from: o, reason: collision with root package name */
    public View f113034o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f113035p;

    /* renamed from: q, reason: collision with root package name */
    public View f113036q;

    /* renamed from: r, reason: collision with root package name */
    public View f113037r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f113038s;

    /* renamed from: t, reason: collision with root package name */
    public int f113039t;

    /* renamed from: u, reason: collision with root package name */
    public int f113040u;

    /* renamed from: v, reason: collision with root package name */
    public String f113041v;

    /* renamed from: w, reason: collision with root package name */
    public String f113042w;

    /* renamed from: x, reason: collision with root package name */
    public wq4.um f113043x;

    /* renamed from: y, reason: collision with root package name */
    public di5.a f113044y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(Context context) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.f113039t = 1;
        this.f113040u = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:3:0x0004, B:5:0x000e, B:18:0x002a, B:20:0x0030, B:21:0x0052, B:22:0x0057, B:13:0x001d, B:15:0x0021), top: B:26:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String w(com.tencent.mm.plugin.finder.live.widget.re r5) {
        /*
            r5.getClass()
            r0 = 0
            lf0.g r1 = new lf0.g     // Catch: java.lang.Exception -> L58
            r1.<init>()     // Catch: java.lang.Exception -> L58
            java.lang.String r2 = r5.f113041v     // Catch: java.lang.Exception -> L58
            r3 = 0
            if (r2 == 0) goto L1d
            int r4 = r2.length()     // Catch: java.lang.Exception -> L58
            if (r4 <= 0) goto L16
            r4 = 1
            goto L17
        L16:
            r4 = r3
        L17:
            if (r4 == 0) goto L1a
            goto L1b
        L1a:
            r2 = r0
        L1b:
            if (r2 != 0) goto L2a
        L1d:
            wq4.um r2 = r5.f113043x     // Catch: java.lang.Exception -> L58
            if (r2 == 0) goto L28
            r4 = 2
            java.lang.String r2 = r2.getString(r4)     // Catch: java.lang.Exception -> L58
            if (r2 != 0) goto L2a
        L28:
            java.lang.String r2 = ""
        L2a:
            java.lang.String r4 = "placard_desc"
            com.tencent.mm.ui.widget.MMEditText r5 = r5.f113030h     // Catch: java.lang.Exception -> L58
            if (r5 == 0) goto L52
            android.text.Editable r5 = r5.getText()     // Catch: java.lang.Exception -> L58
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L58
            r1.h(r4, r5)     // Catch: java.lang.Exception -> L58
            java.lang.String r5 = "pic_url"
            r1.h(r5, r2)     // Catch: java.lang.Exception -> L58
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Exception -> L58
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.o.f(r5, r1)     // Catch: java.lang.Exception -> L58
            java.lang.String r1 = ","
            java.lang.String r2 = ";"
            java.lang.String r5 = wk5.i0.r(r5, r1, r2, r3)     // Catch: java.lang.Exception -> L58
            goto L72
        L52:
            java.lang.String r5 = "editView"
            kotlin.jvm.internal.o.o(r5)     // Catch: java.lang.Exception -> L58
            throw r0     // Catch: java.lang.Exception -> L58
        L58:
            r5 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "[dumpBulletinInfo] e = "
            r1.<init>(r2)
            java.lang.String r5 = r5.getMessage()
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = "LiveFansClubSlice"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r0)
            java.lang.String r5 = "{}"
        L72:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.re.w(com.tencent.mm.plugin.finder.live.widget.re):java.lang.String");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dip;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View root) {
        kotlin.jvm.internal.o.g(root, "root");
        Context context = this.f111732d;
        int iA = is4.a.a(context, 16.0f);
        root.setPadding(iA, iA, iA, is4.a.a(context, 64.0f));
        View viewFindViewById = root.findViewById(R.id.hdd);
        MMEditText mMEditText = (MMEditText) viewFindViewById;
        mMEditText.setFilters(new InputFilter[]{ge.f111894d, new com.tencent.mm.ui.tools.q3(f113029z, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2)});
        mMEditText.addTextChangedListener(new he(this));
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        this.f113030h = (MMEditText) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.qp6);
        viewFindViewById2.setOnClickListener(new ie(this));
        this.f113031i = viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.myb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113032m = viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f40013mf4);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f113033n = (ImageView) viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.c9z);
        ((TextView) viewFindViewById5).setOnClickListener(new je(this));
        kotlin.jvm.internal.o.f(viewFindViewById5, "apply(...)");
        this.f113035p = (TextView) viewFindViewById5;
        View viewFindViewById6 = root.findViewById(R.id.aa8);
        viewFindViewById6.setOnClickListener(new ke(this));
        this.f113034o = viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.qhz);
        viewFindViewById7.setOnClickListener(new le(this));
        this.f113036q = viewFindViewById7;
        View viewFindViewById8 = root.findViewById(R.id.p3o);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f113038s = (TextView) viewFindViewById8;
        View viewFindViewById9 = root.findViewById(R.id.qrc);
        viewFindViewById9.setOnClickListener(new me(this));
        this.f113037r = viewFindViewById9;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void r() {
        super.r();
        di5.a aVar = this.f113044y;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final String x(int i16) {
        Context context = this.f111732d;
        if (i16 == 0) {
            String string = context.getString(R.string.ltu);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (i16 != 2) {
            String string2 = context.getString(R.string.ltt);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        String string3 = context.getString(R.string.ltv);
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }

    public final void y() {
        a();
        Context context = this.f111732d;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null) {
            com.tencent.mm.plugin.finder.live.viewmodel.h3 h3Var = (com.tencent.mm.plugin.finder.live.viewmodel.h3) d05.z.f207384a.a(mMActivity).a(com.tencent.mm.plugin.finder.live.viewmodel.h3.class);
            h3Var.getClass();
            h3Var.f110678d.remove(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void z() {
        /*
            r5 = this;
            android.widget.TextView r0 = r5.f113035p
            r1 = 0
            if (r0 == 0) goto L39
            java.lang.String r2 = r5.f113041v
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L14
            int r2 = r2.length()
            if (r2 != 0) goto L12
            goto L14
        L12:
            r2 = r3
            goto L15
        L14:
            r2 = r4
        L15:
            if (r2 == 0) goto L34
            com.tencent.mm.ui.widget.MMEditText r2 = r5.f113030h
            if (r2 == 0) goto L2e
            android.text.Editable r1 = r2.getText()
            if (r1 == 0) goto L2a
            int r1 = r1.length()
            if (r1 != 0) goto L28
            goto L2a
        L28:
            r1 = r3
            goto L2b
        L2a:
            r1 = r4
        L2b:
            if (r1 != 0) goto L35
            goto L34
        L2e:
            java.lang.String r0 = "editView"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        L34:
            r3 = r4
        L35:
            r0.setEnabled(r3)
            return
        L39:
            java.lang.String r0 = "confirmBtn"
            kotlin.jvm.internal.o.o(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.re.z():void");
    }
}
