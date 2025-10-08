package com.tencent.mm.plugin.webview.luggage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class y1 extends FrameLayout {
    public boolean A;
    public Integer B;
    public boolean C;
    public final View.OnClickListener D;

    /* renamed from: d */
    public final s35.h f172660d;

    /* renamed from: e */
    public final e0 f172661e;

    /* renamed from: f */
    public final Context f172662f;

    /* renamed from: g */
    public final RelativeLayout f172663g;

    /* renamed from: h */
    public final View f172664h;

    /* renamed from: i */
    public final ImageView f172665i;

    /* renamed from: m */
    public final ImageView f172666m;

    /* renamed from: n */
    public final TextView f172667n;

    /* renamed from: o */
    public final LinearLayout f172668o;

    /* renamed from: p */
    public final ImageView f172669p;

    /* renamed from: q */
    public final TextView f172670q;

    /* renamed from: r */
    public com.tencent.mm.plugin.webview.luggage.menu.y f172671r;

    /* renamed from: s */
    public d4 f172672s;

    /* renamed from: t */
    public com.tencent.mm.ui.widget.dialog.g0 f172673t;

    /* renamed from: u */
    public String f172674u;

    /* renamed from: v */
    public boolean f172675v;

    /* renamed from: w */
    public int f172676w;

    /* renamed from: x */
    public boolean f172677x;

    /* renamed from: y */
    public int f172678y;

    /* renamed from: z */
    public final View f172679z;

    public y1(e0 e0Var) {
        super(e0Var.f443406d);
        this.f172673t = null;
        this.f172675v = false;
        this.f172678y = -1;
        this.A = false;
        this.D = new a2(this);
        setId(R.id.j7i);
        Context context = e0Var.f443406d;
        this.f172662f = context;
        this.f172661e = e0Var;
        setBackgroundColor(0);
        s sVar = new s(context);
        this.f172660d = sVar;
        addView(sVar, -1, -1);
        Object obj = u3.j.f369215a;
        this.f172676w = u3.f.a(context, R.color.aay);
        View viewInflate = ad.b(getContext()).inflate(R.layout.d9q, (ViewGroup) this, false);
        this.f172679z = viewInflate;
        setActionBarViewColor(this.f172676w);
        sVar.addView(viewInflate, new FrameLayout.LayoutParams(-1, getActionBarHeight()));
        this.f172663g = (RelativeLayout) viewInflate.findViewById(R.id.el);
        this.f172664h = viewInflate.findViewById(R.id.jbs);
        this.f172665i = (ImageView) viewInflate.findViewById(R.id.d0v);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.gi);
        this.f172666m = imageView;
        imageView.setOnClickListener(new b2(this));
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        this.f172667n = textView;
        com.tencent.mm.ui.f.b(textView, R.dimen.r);
        this.f172668o = (LinearLayout) viewInflate.findViewById(R.id.h4);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.h3);
        this.f172669p = imageView2;
        imageView2.setOnClickListener(new c2(this));
        imageView2.setClickable(false);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.h5);
        this.f172670q = textView2;
        textView2.setOnClickListener(new d2(this));
        textView2.setClickable(false);
    }

    private int getActionBarHeight() {
        return nk.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    private void setActionBarColor(int i16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameWebViewActionBar", "setActionBarColor, color : %d", Integer.valueOf(i16));
        if (i16 == 0) {
            i16 = getResources().getColor(R.color.aaw);
        }
        boolean zG = gk.g(i16);
        int i17 = this.f172678y;
        if (i17 == 0) {
            zG = true;
        } else if (i17 == 1) {
            zG = false;
        }
        s35.a.a(this.f172660d, i16, !zG);
        this.B = Integer.valueOf(i16);
        this.C = zG;
        setActionBarViewColor(i16);
        e(zG);
    }

    private void setActionBarViewColor(int i16) {
        View view = this.f172679z;
        if (view != null) {
            view.setBackgroundColor(i16);
            if (((i16 >> 24) & 255) / 255.0f > 0.0f) {
                view.setClickable(true);
            } else {
                view.setClickable(false);
            }
        }
    }

    private void setImmersiveStyle(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameWebViewActionBar", "setImmersiveStyle", null);
        int i16 = this.f172678y;
        if (i16 == 0) {
            z16 = true;
        } else if (i16 == 1) {
            z16 = false;
        }
        s35.a.a(this.f172660d, 0, !z16);
        this.B = 0;
        this.C = z16;
        setActionBarViewColor(0);
        this.f172667n.setVisibility(8);
        this.f172665i.setVisibility(8);
        this.f172666m.setImageAlpha(255);
        this.f172669p.setImageAlpha(255);
        e(z16);
    }

    public final void a(boolean z16) {
        ImageView imageView = this.f172669p;
        if (imageView != null) {
            if (z16) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
            }
        }
    }

    public void b() {
        this.A = true;
        ImageView imageView = this.f172665i;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.f172664h;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/LuggageWebActionBar", "fakeNativeClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/webview/luggage/LuggageWebActionBar", "fakeNativeClose", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public abstract void c();

    public abstract void d();

    public abstract void e(boolean z16);

    public void f(int i16, boolean z16, boolean z17) {
        Integer num;
        this.f172676w = i16;
        this.f172677x = z17;
        if (z16 && ((num = this.B) == null || num.intValue() == 0)) {
            setImmersiveStyle(z17);
        } else {
            setActionBarColor(i16);
        }
    }

    public void g() {
        setImmersiveStyle(this.f172677x);
    }

    public com.tencent.mm.plugin.webview.luggage.menu.y getMenuHelp() {
        if (this.f172671r == null) {
            this.f172671r = new com.tencent.mm.plugin.webview.luggage.menu.y();
        }
        return this.f172671r;
    }

    public String getTitle() {
        return this.f172674u;
    }

    public int getTopBarHeight() {
        return this.f172660d.getHeight();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h() {
        /*
            r13 = this;
            com.tencent.mm.plugin.webview.luggage.d4 r0 = r13.f172672s
            r1 = 0
            if (r0 == 0) goto Le8
            java.lang.String r2 = "zh_CN"
            boolean r3 = r0.f172132a
            r4 = 1
            if (r3 == 0) goto L44
            java.lang.String r3 = r0.f172139h
            boolean r5 = r2.equals(r3)
            if (r5 == 0) goto L18
            java.lang.String r5 = r0.f172133b
            goto L1a
        L18:
            java.lang.String r5 = r0.f172134c
        L1a:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 != 0) goto L44
            boolean r5 = r2.equals(r3)
            if (r5 == 0) goto L29
            java.lang.String r5 = r0.f172135d
            goto L2b
        L29:
            java.lang.String r5 = r0.f172136e
        L2b:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r5 != 0) goto L44
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L3a
            java.lang.String r0 = r0.f172137f
            goto L3c
        L3a:
            java.lang.String r0 = r0.f172138g
        L3c:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L44
            r0 = r4
            goto L45
        L44:
            r0 = r1
        L45:
            if (r0 == 0) goto Le8
            com.tencent.mm.plugin.webview.luggage.d4 r0 = r13.f172672s
            java.lang.String r3 = r0.f172139h
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L54
            java.lang.String r0 = r0.f172133b
            goto L56
        L54:
            java.lang.String r0 = r0.f172134c
        L56:
            com.tencent.mm.plugin.webview.luggage.d4 r3 = r13.f172672s
            java.lang.String r5 = r3.f172139h
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L63
            java.lang.String r3 = r3.f172135d
            goto L65
        L63:
            java.lang.String r3 = r3.f172136e
        L65:
            r9 = r3
            com.tencent.mm.plugin.webview.luggage.d4 r3 = r13.f172672s
            java.lang.String r5 = r3.f172139h
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L73
            java.lang.String r2 = r3.f172137f
            goto L75
        L73:
            java.lang.String r2 = r3.f172138g
        L75:
            r10 = r2
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r9, r10}
            java.lang.String r3 = "MicroMsg.GameWebViewActionBar"
            java.lang.String r5 = "use js api close window confirm info : %s, %s, %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r2)
            android.content.Context r2 = r13.getContext()
            r3 = 2131497847(0x7f0c1377, float:1.8619299E38)
            r5 = 0
            android.view.View r8 = android.view.View.inflate(r2, r3, r5)
            r2 = 2131313451(0x7f09432b, float:1.82453E38)
            android.view.View r2 = r8.findViewById(r2)
            android.widget.CheckBox r2 = (android.widget.CheckBox) r2
            r2.setChecked(r1)
            r1 = 8
            r2.setVisibility(r1)
            r2 = 2131313453(0x7f09432d, float:1.8245303E38)
            android.view.View r2 = r8.findViewById(r2)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setText(r0)
            android.content.res.Resources r0 = r13.getResources()
            r3 = 2131101911(0x7f0608d7, float:1.7816245E38)
            int r0 = r0.getColor(r3)
            r2.setTextColor(r0)
            r0 = 2131313452(0x7f09432c, float:1.8245301E38)
            android.view.View r0 = r8.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            android.content.res.Resources r2 = r13.getResources()
            int r2 = r2.getColor(r3)
            r0.setTextColor(r2)
            r0.setVisibility(r1)
            android.content.Context r5 = r13.getContext()
            r6 = 1
            java.lang.String r7 = ""
            com.tencent.mm.plugin.webview.luggage.e2 r11 = new com.tencent.mm.plugin.webview.luggage.e2
            r11.<init>(r13)
            com.tencent.mm.plugin.webview.luggage.f2 r12 = new com.tencent.mm.plugin.webview.luggage.f2
            r12.<init>(r13)
            com.tencent.mm.ui.widget.dialog.g0 r0 = tw4.e1.H(r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f172673t = r0
            return r4
        Le8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.luggage.y1.h():boolean");
    }

    public abstract void i();

    public void setActionBarColorValue(int i16) {
        this.f172676w = i16;
    }

    @Override // android.view.View
    public void setAlpha(float f16) throws Resources.NotFoundException {
        if (f16 < 0.0f || f16 > 1.0f) {
            return;
        }
        if (f16 == 0.0f) {
            g();
            return;
        }
        int i16 = (int) (255.0f * f16);
        TextView textView = this.f172667n;
        textView.setVisibility(0);
        boolean z16 = this.A;
        ImageView imageView = this.f172665i;
        if (z16) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        int i17 = this.f172676w;
        int i18 = ((i17 >> 16) & 255) << 16;
        setActionBarColor((i17 & 255) | i18 | (i16 << 24) | (((i17 >> 8) & 255) << 8));
        textView.setAlpha(f16);
        imageView.setImageAlpha(i16);
        this.f172666m.setImageAlpha(i16);
        this.f172669p.setImageAlpha(i16);
    }

    public void setBackBtn(int i16) {
        this.f172666m.setImageResource(i16);
    }

    public void setCloseWindowConfirmInfo(Bundle bundle) {
        this.f172672s = bundle == null ? null : new d4(bundle);
    }

    public void setIconDark(int i16) {
        this.f172678y = i16;
    }

    public void setNavigationBarButtons(Bundle bundle) {
        Bitmap bitmapA;
        if (bundle == null) {
            return;
        }
        String string = bundle.getString("set_navigation_bar_buttons_left_text_color");
        boolean z16 = bundle.getBoolean("set_navigation_bar_buttons_hide_right_button", false);
        String string2 = bundle.getString("set_navigation_bar_buttons_text");
        String string3 = bundle.getString("set_navigation_bar_buttons_icon_data");
        String string4 = bundle.getString("set_navigation_bar_buttons_text_color");
        boolean z17 = bundle.getBoolean("set_navigation_bar_buttons_need_click_event", false);
        com.tencent.mm.plugin.webview.ui.tools.z0.c(string, -16777216);
        int iD = (int) com.tencent.mm.plugin.webview.ui.tools.z0.d(string4, -1L);
        if (x8.K0(string3)) {
            bitmapA = null;
        } else {
            try {
                bitmapA = com.tencent.mm.plugin.webview.ui.tools.z0.a(string3);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameWebViewActionBar", "setNavigationBarButtons, decode base64 image, exception = %s", e16);
            }
        }
        com.tencent.mm.sdk.platformtools.x3.h(new i2(this, z16, bitmapA, string2, iD, z17));
    }

    public void setOptionEnable(boolean z16) {
        TextView textView = this.f172670q;
        ImageView imageView = this.f172669p;
        if (z16) {
            imageView.setClickable(true);
            textView.setClickable(true);
        } else {
            imageView.setClickable(false);
            textView.setClickable(false);
        }
    }

    public void setTitleColor(int i16) {
        this.f172667n.setTextColor(i16);
    }

    public void setTitleText(String str) {
        this.f172674u = str;
        this.f172667n.setText(str);
    }
}
