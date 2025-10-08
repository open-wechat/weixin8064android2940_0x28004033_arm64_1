package com.tencent.mm.plugin.scanner;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.bottomsheet.ViewTitleWithAnimation;
import gl.d4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import tw4.g4;
import tw4.h4;
import w80.e2;
import w80.f2;
import w80.g2;
import w80.x1;
import wq4.jg3;

/* loaded from: classes6.dex */
public class ScanCodeSheetItemLogic implements androidx.lifecycle.x, g2 {

    /* renamed from: d */
    public Context f149309d;

    /* renamed from: g */
    public final e2 f149312g;

    /* renamed from: h */
    public f2 f149313h;

    /* renamed from: i */
    public x f149314i;

    /* renamed from: n */
    public int f149316n;

    /* renamed from: o */
    public boolean f149317o;

    /* renamed from: e */
    public jg3 f149310e = null;

    /* renamed from: f */
    public final jg3 f149311f = new jg3();

    /* renamed from: m */
    public final HashMap f149315m = new HashMap();

    /* renamed from: com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic$1 */
    public class AnonymousClass1 implements androidx.lifecycle.x {
        public AnonymousClass1() {
        }

        @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
        public void onDestroyed() {
            ScanCodeSheetItemLogic.this.f149313h = null;
        }
    }

    public ScanCodeSheetItemLogic(Context context) {
        new androidx.lifecycle.j0();
        this.f149317o = false;
        this.f149309d = context;
    }

    public static void a(ScanCodeSheetItemLogic scanCodeSheetItemLogic, jg3 jg3Var) {
        scanCodeSheetItemLogic.getClass();
        if (jg3Var == null || TextUtils.isEmpty(jg3Var.f402361n)) {
            return;
        }
        try {
            String strOptString = new JSONObject(jg3Var.f402361n).optString(d4.COL_USERNAME);
            if (TextUtils.isEmpty(strOptString) || !d3.z3(strOptString)) {
                return;
            }
            m2.j("MicroMsg.ScanCodeSheetItemLogic", "try preloadWxaAttrs username:%s, scene:%d", strOptString, Integer.valueOf(scanCodeSheetItemLogic.f149316n));
            EventScanCodeSheetPreloadWxaAttrs eventScanCodeSheetPreloadWxaAttrs = new EventScanCodeSheetPreloadWxaAttrs();
            eventScanCodeSheetPreloadWxaAttrs.f149276g = strOptString;
            eventScanCodeSheetPreloadWxaAttrs.e();
        } catch (Throwable unused) {
        }
    }

    public View b(View.OnClickListener onClickListener, int i16, String str, int i17) {
        this.f149316n = i17;
        f1 f1Var = new f1(this, i17, onClickListener);
        return this.f149310e == null ? f(f1Var, i16, str) : g(f1Var);
    }

    public View c(View.OnClickListener onClickListener, List list, ImageQBarDataBean imageQBarDataBean, int i16) {
        this.f149316n = i16;
        g1 g1Var = new g1(this, i16, onClickListener);
        if (this.f149310e != null) {
            return g(g1Var);
        }
        if (list == null || list.isEmpty()) {
            m2.e("MicroMsg.ScanCodeSheetItemLogic", "createQRCodeMenuItemDefault return null,  list is null or empty", null);
            return null;
        }
        if (imageQBarDataBean != null) {
            return f(g1Var, imageQBarDataBean.f149282e, imageQBarDataBean.f149281d);
        }
        if (list.size() == 1) {
            ImageQBarDataBean imageQBarDataBean2 = (ImageQBarDataBean) list.get(0);
            return f(g1Var, imageQBarDataBean2.f149282e, imageQBarDataBean2.f149281d);
        }
        String strM = m(list);
        b55.a aVar = new b55.a(this.f149309d);
        aVar.setOnClickListener(g1Var);
        aVar.setTitle(strM);
        return aVar;
    }

    public void d(int i16, String str, com.tencent.mm.ui.widget.dialog.i1 i1Var, g4 g4Var, int i17) {
        jg3 jg3Var = this.f149310e;
        boolean z16 = false;
        if (jg3Var == null || !(x8.D0(jg3Var.f402355e, str) || this.f149310e == this.f149311f)) {
            if (!y0.e(i16, str)) {
                g4Var.g(i17, l(i16, str), R.raw.icons_outlined_qr_code);
                return;
            }
            h4 h4Var = new h4(g4Var.f367634f, i17, 0);
            h4Var.f367653f = true;
            ((ArrayList) g4Var.f367632d).add(h4Var);
            return;
        }
        jg3 jg3Var2 = this.f149310e;
        if (jg3Var2 != null && (jg3Var2.f402362o & 1) != 0) {
            z16 = true;
        }
        if (z16) {
            m2.e("MicroMsg.ScanCodeSheetItemLogic", "qrcode banned: %s, remove menu: %d", str, Integer.valueOf(i17));
            g4Var.removeItem(i17);
            return;
        }
        if (jg3Var2.f402354d != 0 || x8.K0(jg3Var2.f402359i)) {
            if (y0.d(i16, str) || y0.h(i16, str) || y0.l(i16, str) || y0.n(i16, str)) {
                g4Var.h(i17, this.f149309d.getString(R.string.i_2), R.raw.icons_outlined_qr_code, this.f149309d.getResources().getColor(R.color.FG_0));
                return;
            }
            if (y0.o(i16, str)) {
                g4Var.h(i17, this.f149309d.getString(R.string.i_4), R.raw.icons_outlined_qr_code, this.f149309d.getResources().getColor(R.color.FG_0));
                return;
            }
            if (y0.k(i16, str)) {
                g4Var.h(i17, this.f149309d.getString(R.string.i_1), R.raw.icons_outlined_wechatpay, this.f149309d.getResources().getColor(R.color.FG_0));
                return;
            }
            if (y0.m(i16, str)) {
                g4Var.h(i17, this.f149309d.getString(R.string.i_3), R.raw.icons_outlined_pay_reward_code, this.f149309d.getResources().getColor(R.color.FG_0));
                return;
            }
            CharSequence string = this.f149309d.getString(R.string.i_2);
            if (!i1.b(i16)) {
                string = this.f149309d.getString(R.string.i_0);
            }
            g4Var.h(i17, string, R.raw.icons_outlined_qr_code, this.f149309d.getResources().getColor(R.color.FG_0));
            return;
        }
        jg3 jg3Var3 = this.f149310e;
        String str2 = jg3Var3.f402359i;
        e1 e1Var = new e1(this, i17);
        i1Var.D = e1Var;
        i1Var.C = e1Var;
        int i18 = jg3Var3.f402357g;
        if (i18 == 4) {
            g4Var.q(i17, str2, this.f149309d.getString(R.string.i8p), 0, 0);
            return;
        }
        if (i18 == 3) {
            g4Var.q(i17, str2, this.f149309d.getString(R.string.i93), 0, 0);
            return;
        }
        if (i18 == 1) {
            g4Var.q(i17, str2, this.f149309d.getString(R.string.ia1), 0, 0);
            return;
        }
        if (i18 == 2) {
            g4Var.q(i17, str2, this.f149309d.getString(R.string.i9u), 0, this.f149309d.getResources().getColor(R.color.FG_0));
            return;
        }
        if (i18 != 7) {
            if (i18 == 6) {
                g4Var.q(i17, x8.z1(this.f149309d.getString(R.string.ia0), this.f149310e.f402359i), this.f149309d.getString(R.string.i_z), 0, this.f149309d.getResources().getColor(R.color.FG_0));
                return;
            } else if (i18 == 5) {
                g4Var.q(i17, x8.z1(this.f149309d.getString(R.string.iap), this.f149310e.f402359i), this.f149309d.getString(R.string.iao), 0, this.f149309d.getResources().getColor(R.color.FG_0));
                return;
            } else {
                if (i18 == 9) {
                    g4Var.q(i17, str2, this.f149309d.getString(R.string.i9i), 0, 0);
                    return;
                }
                return;
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str3 = str2 + " ";
        spannableStringBuilder.append((CharSequence) str3);
        String str4 = "@" + this.f149310e.f402361n;
        spannableStringBuilder.append((CharSequence) str4);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f149309d.getResources().getColor(R.color.a7)), str3.length(), str3.length() + str4.length(), 33);
        g4Var.q(i17, spannableStringBuilder, this.f149309d.getString(R.string.ib7), 0, 0);
    }

    public void e(ArrayList arrayList, ImageQBarDataBean imageQBarDataBean, com.tencent.mm.ui.widget.dialog.i1 i1Var, g4 g4Var, int i16) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() <= 1) {
            d(((ImageQBarDataBean) arrayList.get(0)).f149282e, ((ImageQBarDataBean) arrayList.get(0)).f149281d, i1Var, g4Var, i16);
        } else if (imageQBarDataBean != null) {
            d(imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, i1Var, g4Var, i16);
        } else {
            g4Var.g(i16, m(arrayList), R.raw.icons_outlined_qr_code);
        }
    }

    public final View f(View.OnClickListener onClickListener, int i16, String str) {
        ViewTitleWithAnimation viewTitleWithAnimation = new ViewTitleWithAnimation(this.f149309d);
        viewTitleWithAnimation.f198143h.clearAnimation();
        viewTitleWithAnimation.f198139d.setVisibility(8);
        viewTitleWithAnimation.f198142g.setVisibility(8);
        viewTitleWithAnimation.f198140e.setVisibility(8);
        viewTitleWithAnimation.f198143h.setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        viewTitleWithAnimation.f198143h.startAnimation(rotateAnimation);
        viewTitleWithAnimation.setOnClickListener(onClickListener);
        if (y0.o(i16, str)) {
            viewTitleWithAnimation.getIconImageView().setImageResource(R.raw.actionsheet_default_appbrand_icon);
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9l));
        } else if (y0.d(i16, str)) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9m));
            viewTitleWithAnimation.getIconImageView().setImageDrawable(null);
            viewTitleWithAnimation.getIconImageView().setImageResource(R.drawable.ay3);
        } else if (y0.l(i16, str)) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9q));
            viewTitleWithAnimation.getIconImageView().setImageDrawable(null);
            viewTitleWithAnimation.getIconImageView().setImageResource(R.color.BW_BG_95);
        } else if (y0.h(i16, str)) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9o));
            viewTitleWithAnimation.getIconImageView().setImageDrawable(null);
            viewTitleWithAnimation.getIconImageView().setImageResource(R.raw.default_chatroom);
        } else if (y0.n(i16, str)) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9s));
            viewTitleWithAnimation.getIconImageView().setImageDrawable(null);
            viewTitleWithAnimation.getIconImageView().setImageResource(R.color.BW_BG_95);
        } else if (y0.k(i16, str)) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9p));
            ImageView iconImageView = viewTitleWithAnimation.getIconImageView();
            Context context = this.f149309d;
            iconImageView.setImageDrawable(gk.e(context, R.raw.icons_outlined_wallet, context.getResources().getColor(R.color.Brand_100)));
        } else if (y0.m(i16, str)) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9r));
            ImageView iconImageView2 = viewTitleWithAnimation.getIconImageView();
            Context context2 = this.f149309d;
            iconImageView2.setImageDrawable(gk.e(context2, R.raw.icon_scan_code_reward, context2.getResources().getColor(R.color.ao)));
        } else {
            if (!y0.g(i16, str)) {
                String string = this.f149309d.getString(R.string.ia5);
                if (!i1.b(i16)) {
                    string = this.f149309d.getString(R.string.ia4);
                }
                b55.a aVar = new b55.a(this.f149309d);
                aVar.setOnClickListener(onClickListener);
                aVar.setTitle(string);
                return aVar;
            }
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9n));
            viewTitleWithAnimation.getIconImageView().setImageDrawable(null);
            viewTitleWithAnimation.getIconImageView().setImageResource(R.drawable.ay3);
        }
        return viewTitleWithAnimation;
    }

    public final View g(View.OnClickListener onClickListener) {
        jg3 jg3Var = this.f149310e;
        if ((jg3Var == null || (jg3Var.f402362o & 1) == 0) ? false : true) {
            m2.e("MicroMsg.ScanCodeSheetItemLogic", "qrcode banned, remove menu", null);
            return null;
        }
        if (jg3Var == null) {
            m2.e("MicroMsg.ScanCodeSheetItemLogic", "qrcode mCodeInfoRespItem is null, remove menu", null);
            return null;
        }
        ViewTitleWithAnimation viewTitleWithAnimation = new ViewTitleWithAnimation(this.f149309d);
        viewTitleWithAnimation.f198143h.clearAnimation();
        viewTitleWithAnimation.f198143h.setVisibility(8);
        viewTitleWithAnimation.f198139d.setVisibility(0);
        viewTitleWithAnimation.f198140e.setVisibility(0);
        viewTitleWithAnimation.f198142g.setVisibility(0);
        jg3 jg3Var2 = this.f149310e;
        if (jg3Var2.f402354d != 0 || x8.K0(jg3Var2.f402359i)) {
            viewTitleWithAnimation.f198145m.setVisibility(4);
            viewTitleWithAnimation.f198144i.setVisibility(0);
            viewTitleWithAnimation.setOnClickListener(onClickListener);
            return viewTitleWithAnimation;
        }
        viewTitleWithAnimation.setTitle(this.f149310e.f402359i);
        viewTitleWithAnimation.setOnClickListener(onClickListener);
        wu0.f fVar = new wu0.f();
        fVar.f417282c = true;
        viewTitleWithAnimation.getIconImageView().setBackground(null);
        viewTitleWithAnimation.getIconImageView().setImageDrawable(null);
        int i16 = this.f149310e.f402357g;
        if (i16 == 4) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9l));
            fVar.f417294o = R.raw.actionsheet_default_appbrand_icon;
            fVar.f417299t = true;
            vu0.a.b().h(this.f149310e.f402360m, viewTitleWithAnimation.getIconImageView(), fVar.a());
        } else if (i16 == 3) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9m));
            fVar.f417294o = R.drawable.ay3;
            fVar.f417299t = true;
            vu0.a.b().h(this.f149310e.f402360m, viewTitleWithAnimation.getIconImageView(), fVar.a());
        } else if (i16 == 1) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9q));
            fVar.f417294o = R.color.BW_BG_95;
            vu0.a.b().h(this.f149310e.f402360m, viewTitleWithAnimation.getIconImageView(), fVar.a());
        } else if (i16 == 2) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9o));
            viewTitleWithAnimation.getIconImageView().setImageResource(R.raw.default_chatroom);
        } else if (i16 == 7) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9s));
            viewTitleWithAnimation.getIconImageView().setImageDrawable(null);
            if (!x8.K0(this.f149310e.f402361n)) {
                viewTitleWithAnimation.setCompanyText(x8.z1("@%s", this.f149310e.f402361n));
            }
            fVar.f417294o = R.color.BW_BG_95;
            vu0.a.b().h(this.f149310e.f402360m, viewTitleWithAnimation.getIconImageView(), fVar.a());
        } else if (i16 == 6) {
            viewTitleWithAnimation.setTitle(x8.z1(this.f149309d.getString(R.string.ia0), this.f149310e.f402359i));
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9p));
            ImageView iconImageView = viewTitleWithAnimation.getIconImageView();
            Context context = this.f149309d;
            iconImageView.setImageDrawable(gk.e(context, R.raw.icons_outlined_wallet, context.getResources().getColor(R.color.m)));
        } else if (i16 == 5) {
            viewTitleWithAnimation.setTitle(x8.z1(this.f149309d.getString(R.string.iap), this.f149310e.f402359i));
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9r));
            ImageView iconImageView2 = viewTitleWithAnimation.getIconImageView();
            Context context2 = this.f149309d;
            iconImageView2.setImageDrawable(gk.e(context2, R.raw.icon_scan_code_reward, context2.getResources().getColor(R.color.ao)));
        } else if (i16 == 9) {
            viewTitleWithAnimation.setSubTitle(this.f149309d.getString(R.string.i9n));
            fVar.f417294o = R.drawable.ay3;
            fVar.f417299t = true;
            vu0.a.b().h(this.f149310e.f402360m, viewTitleWithAnimation.getIconImageView(), fVar.a());
        } else {
            viewTitleWithAnimation.f198145m.setVisibility(4);
            viewTitleWithAnimation.f198144i.setVisibility(0);
        }
        return viewTitleWithAnimation;
    }

    public void h(int i16, String str) {
        i(i16, new x1(str));
    }

    public void i(int i16, x1 x1Var) {
        this.f149310e = null;
        String strTrim = x1Var.f389783a.trim();
        x1Var.f389783a = strTrim;
        if (x8.K0(strTrim)) {
            return;
        }
        if (this.f149314i == null) {
            this.f149314i = new x();
        }
        if (y0.e(i16, strTrim)) {
            this.f149314i.a(i16, x1Var).b(new b1(this, strTrim));
        }
    }

    public void j(int i16, x1 x1Var, long j16) {
        this.f149317o = true;
        this.f149310e = null;
        ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.ScanCodeSheetItemLogic");
        String str = x1Var.f389783a;
        if (x8.K0(str)) {
            return;
        }
        if (this.f149314i == null) {
            this.f149314i = new x();
        }
        if (y0.e(i16, str)) {
            if (j16 > 0) {
                ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.ScanCodeSheetItemLogic");
                ((rd5.t0) rd5.t0.f344539d).k(new d1(this, str), j16, "MicroMsg.ScanCodeSheetItemLogic");
            }
            this.f149314i.a(i16, x1Var).b(new a1(this, str));
        }
    }

    public void k(int i16, x1 x1Var, e2 e2Var) {
        this.f149310e = null;
        String str = x1Var.f389783a;
        if (x8.K0(str)) {
            return;
        }
        if (this.f149314i == null) {
            this.f149314i = new x();
        }
        if (y0.e(i16, str)) {
            this.f149314i.a(i16, x1Var).b(new z0(this, str, e2Var));
        }
    }

    public String l(int i16, String str) {
        return !i1.b(i16) ? this.f149309d.getString(R.string.i_0) : this.f149309d.getString(R.string.i_2);
    }

    public String m(List list) {
        boolean z16;
        boolean z17 = false;
        int i16 = 0;
        boolean z18 = false;
        boolean z19 = false;
        boolean z26 = false;
        while (true) {
            z16 = true;
            if (i16 >= list.size()) {
                break;
            }
            String str = ((ImageQBarDataBean) list.get(i16)).f149281d;
            int i17 = ((ImageQBarDataBean) list.get(i16)).f149282e;
            if (y0.o(i17, str)) {
                z26 = true;
            } else if (i1.b(i17)) {
                z18 = true;
            } else {
                z19 = true;
            }
            i16++;
        }
        StringBuilder sb6 = new StringBuilder("\u8bc6\u522b\u56fe\u4e2d");
        if (z18) {
            sb6.append("\u4e8c\u7ef4\u7801");
            z17 = true;
        }
        if (z19) {
            if (z17) {
                sb6.append(" / ");
            }
            sb6.append("\u6761\u7801");
        } else {
            z16 = z17;
        }
        if (z26) {
            if (z16) {
                sb6.append(" / ");
            }
            sb6.append("\u5c0f\u7a0b\u5e8f\u7801");
        }
        return sb6.toString();
    }

    public void n() {
        ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.ScanCodeSheetItemLogic");
        this.f149310e = null;
        this.f149317o = false;
    }

    public void o(int i16, byte[] bArr) {
        jg3 jg3Var = new jg3();
        if (i16 != 0 || x8.M0(bArr)) {
            jg3Var.f402354d = -1;
        } else {
            try {
                jg3Var.parseFrom(bArr);
                if (x8.K0(jg3Var.f402360m) && x8.K0(jg3Var.f402359i)) {
                    jg3Var.f402354d = -1;
                }
            } catch (IOException e16) {
                m2.e("MicroMsg.ScanCodeSheetItemLogic", "parse exception: s%", e16.getMessage());
                jg3Var.f402354d = -1;
            }
        }
        this.f149310e = jg3Var;
        e2 e2Var = this.f149312g;
        if (e2Var != null) {
            e2Var.a();
        }
    }

    public ScanCodeSheetItemLogic(Context context, e2 e2Var) {
        new androidx.lifecycle.j0();
        this.f149317o = false;
        this.f149309d = context;
        this.f149312g = e2Var;
    }

    public ScanCodeSheetItemLogic(Context context, f2 f2Var) {
        new androidx.lifecycle.j0();
        this.f149317o = false;
        this.f149309d = context;
        this.f149313h = f2Var;
    }

    public ScanCodeSheetItemLogic(Context context, f2 f2Var, androidx.lifecycle.y yVar) {
        new androidx.lifecycle.j0();
        this.f149317o = false;
        this.f149309d = context;
        this.f149313h = f2Var;
        yVar.getLifecycle().a(new androidx.lifecycle.x() { // from class: com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic.1
            public AnonymousClass1() {
            }

            @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
            public void onDestroyed() {
                ScanCodeSheetItemLogic.this.f149313h = null;
            }
        });
    }
}
