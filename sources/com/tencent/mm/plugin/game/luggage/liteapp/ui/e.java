package com.tencent.mm.plugin.game.luggage.liteapp.ui;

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
import com.tencent.mm.plugin.webview.luggage.menu.y;
import com.tencent.mm.plugin.webview.luggage.s;
import com.tencent.mm.plugin.webview.ui.tools.z0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public abstract class e extends FrameLayout {

    /* renamed from: d */
    public final s35.h f131403d;

    /* renamed from: e */
    public final Context f131404e;

    /* renamed from: f */
    public final RelativeLayout f131405f;

    /* renamed from: g */
    public final View f131406g;

    /* renamed from: h */
    public final ImageView f131407h;

    /* renamed from: i */
    public final ImageView f131408i;

    /* renamed from: m */
    public final TextView f131409m;

    /* renamed from: n */
    public final LinearLayout f131410n;

    /* renamed from: o */
    public final ImageView f131411o;

    /* renamed from: p */
    public final TextView f131412p;

    /* renamed from: q */
    public y f131413q;

    /* renamed from: r */
    public String f131414r;

    /* renamed from: s */
    public boolean f131415s;

    /* renamed from: t */
    public int f131416t;

    /* renamed from: u */
    public boolean f131417u;

    /* renamed from: v */
    public int f131418v;

    /* renamed from: w */
    public final View f131419w;

    /* renamed from: x */
    public Integer f131420x;

    /* renamed from: y */
    public final View.OnClickListener f131421y;

    public e(Context context) {
        super(context);
        this.f131415s = false;
        this.f131418v = -1;
        this.f131421y = new l(this);
        setId(R.id.j7i);
        this.f131404e = context;
        setBackgroundColor(0);
        s sVar = new s(context);
        this.f131403d = sVar;
        addView(sVar, -1, -1);
        Object obj = u3.j.f369215a;
        this.f131416t = u3.f.a(context, R.color.aay);
        View viewInflate = ad.b(getContext()).inflate(R.layout.d9q, (ViewGroup) this, false);
        this.f131419w = viewInflate;
        setActionBarViewColor(this.f131416t);
        sVar.addView(viewInflate, new FrameLayout.LayoutParams(-1, getActionBarHeight()));
        this.f131405f = (RelativeLayout) viewInflate.findViewById(R.id.el);
        this.f131406g = viewInflate.findViewById(R.id.jbs);
        this.f131407h = (ImageView) viewInflate.findViewById(R.id.d0v);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.gi);
        this.f131408i = imageView;
        imageView.setOnClickListener(new f(this));
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        this.f131409m = textView;
        com.tencent.mm.ui.f.b(textView, R.dimen.r);
        this.f131410n = (LinearLayout) viewInflate.findViewById(R.id.h4);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.h3);
        this.f131411o = imageView2;
        imageView2.setOnClickListener(new g(this));
        imageView2.setClickable(false);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.h5);
        this.f131412p = textView2;
        textView2.setOnClickListener(new h(this));
        textView2.setClickable(false);
    }

    private int getActionBarHeight() {
        return nk.a(a3.f181960a);
    }

    private void setActionBarColor(int i16) throws Resources.NotFoundException {
        m2.j("MicroMsg.LiteActionBar", "setActionBarColor, color : %d", Integer.valueOf(i16));
        if (i16 == 0) {
            i16 = getResources().getColor(R.color.aaw);
        }
        boolean zG = gk.g(i16);
        int i17 = this.f131418v;
        if (i17 == 0) {
            zG = true;
        } else if (i17 == 1) {
            zG = false;
        }
        s35.a.a(this.f131403d, i16, !zG);
        this.f131420x = Integer.valueOf(i16);
        setActionBarViewColor(i16);
        a(zG);
    }

    public abstract void a(boolean z16);

    public void b(int i16, boolean z16, boolean z17) throws Resources.NotFoundException {
        Integer num;
        this.f131416t = i16;
        this.f131417u = z17;
        if (z16 && ((num = this.f131420x) == null || num.intValue() == 0)) {
            setImmersiveStyle(z17);
        } else {
            setActionBarColor(i16);
        }
    }

    public y getMenuHelp() {
        if (this.f131413q == null) {
            this.f131413q = new y();
        }
        return this.f131413q;
    }

    public String getTitle() {
        return this.f131414r;
    }

    public int getTopBarHeight() {
        return this.f131403d.getHeight();
    }

    public void setActionBarColorValue(int i16) {
        this.f131416t = i16;
    }

    public void setActionBarViewColor(int i16) {
        View view = this.f131419w;
        if (view != null) {
            view.setBackgroundColor(i16);
            if (((i16 >> 24) & 255) / 255.0f > 0.0f) {
                view.setClickable(true);
            } else {
                view.setClickable(false);
            }
        }
    }

    @Override // android.view.View
    public void setAlpha(float f16) {
        if (f16 < 0.0f || f16 > 1.0f) {
            return;
        }
        if (f16 == 0.0f) {
            setImmersiveStyle(this.f131417u);
            return;
        }
        int i16 = (int) (255.0f * f16);
        TextView textView = this.f131409m;
        textView.setVisibility(0);
        ImageView imageView = this.f131407h;
        imageView.setVisibility(0);
        int i17 = this.f131416t;
        int i18 = ((i17 >> 16) & 255) << 16;
        setActionBarColor((i17 & 255) | i18 | (i16 << 24) | (((i17 >> 8) & 255) << 8));
        textView.setAlpha(f16);
        imageView.setImageAlpha(i16);
        this.f131408i.setImageAlpha(i16);
        this.f131411o.setImageAlpha(i16);
    }

    public void setBackBtn(int i16) {
        this.f131408i.setImageResource(i16);
    }

    public void setCloseWindowConfirmInfo(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.getBoolean("close_window_confirm_dialog_switch");
        bundle.getString("close_window_confirm_dialog_title_cn");
        bundle.getString("close_window_confirm_dialog_title_eng");
        bundle.getString("close_window_confirm_dialog_ok_cn");
        bundle.getString("close_window_confirm_dialog_ok_eng");
        bundle.getString("close_window_confirm_dialog_cancel_cn");
        bundle.getString("close_window_confirm_dialog_cancel_eng");
        k2.f(a3.f181960a);
    }

    public void setIconDark(int i16) {
        this.f131418v = i16;
    }

    public void setImmersiveStyle(boolean z16) {
        m2.j("MicroMsg.LiteActionBar", "setImmersiveStyle", null);
        int i16 = this.f131418v;
        if (i16 == 0) {
            z16 = true;
        } else if (i16 == 1) {
            z16 = false;
        }
        s35.a.a(this.f131403d, 0, !z16);
        this.f131420x = 0;
        setActionBarViewColor(0);
        this.f131409m.setVisibility(8);
        this.f131407h.setVisibility(8);
        this.f131408i.setImageAlpha(255);
        this.f131411o.setImageAlpha(255);
        a(z16);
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
        z0.c(string, -16777216);
        int iD = (int) z0.d(string4, -1L);
        if (x8.K0(string3)) {
            bitmapA = null;
        } else {
            try {
                bitmapA = z0.a(string3);
            } catch (Exception e16) {
                m2.e("MicroMsg.LiteActionBar", "setNavigationBarButtons, decode base64 image, exception = %s", e16);
            }
        }
        x3.h(new k(this, z16, bitmapA, string2, iD, z17));
    }

    public void setOptionEnable(boolean z16) {
        TextView textView = this.f131412p;
        ImageView imageView = this.f131411o;
        if (z16) {
            imageView.setClickable(true);
            textView.setClickable(true);
        } else {
            imageView.setClickable(false);
            textView.setClickable(false);
        }
    }

    public void setTitleColor(int i16) {
        this.f131409m.setTextColor(i16);
    }

    public void setTitleText(String str) {
        this.f131414r = str;
        TextView textView = this.f131409m;
        textView.setText(str);
        textView.setVisibility(0);
    }
}
