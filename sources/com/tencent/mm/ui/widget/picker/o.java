package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import com.tencent.wxmm.v2helper;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes14.dex */
public class o implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public o9.i f198893d;

    /* renamed from: e, reason: collision with root package name */
    public View f198894e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f198895f;

    /* renamed from: g, reason: collision with root package name */
    public int f198896g;

    /* renamed from: h, reason: collision with root package name */
    public BottomSheetBehavior f198897h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f198898i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f198899m;

    /* renamed from: n, reason: collision with root package name */
    public CustomDatePickerNew f198900n;

    /* renamed from: o, reason: collision with root package name */
    public n f198901o;

    public o(Context context) {
        this.f198895f = context;
        this.f198893d = new o9.i(context, 0);
        View viewInflate = View.inflate(context, R.layout.a3k, null);
        this.f198894e = viewInflate;
        this.f198898i = (LinearLayout) viewInflate.findViewById(R.id.cqo);
        this.f198899m = (LinearLayout) this.f198894e.findViewById(R.id.cqq);
        this.f198900n = new CustomDatePickerNew(context);
        this.f198898i.removeAllViews();
        this.f198898i.setGravity(17);
        this.f198898i.addView(this.f198900n.getView(), new LinearLayout.LayoutParams(-1, -1));
        ((Button) this.f198894e.findViewById(R.id.khs)).setOnClickListener(new i(this));
        ((Button) this.f198894e.findViewById(R.id.b5i)).setOnClickListener(new j(this));
        ((Button) this.f198894e.findViewById(R.id.b1e)).setOnClickListener(new k(this));
        this.f198893d.setContentView(this.f198894e);
        this.f198893d.setOnCancelListener(new l(this));
        this.f198896g = lk.a(context, v2helper.EMethodSetPlayerPreCorrectCofOn);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f198894e.getParent());
        this.f198897h = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.A(this.f198896g);
            this.f198897h.f26074p = false;
        }
        this.f198893d.setOnDismissListener(new m(this));
    }

    public String a() throws ParseException {
        CustomDatePickerNew customDatePickerNew = this.f198900n;
        if (customDatePickerNew == null) {
            return null;
        }
        customDatePickerNew.f198785e.f();
        return customDatePickerNew.f198792o ? String.format(Locale.US, "%04d-%02d-%02d", Integer.valueOf(customDatePickerNew.f198789i), Integer.valueOf(customDatePickerNew.f198790m), Integer.valueOf(customDatePickerNew.f198791n)) : customDatePickerNew.f198793p ? String.format(Locale.US, "%04d-%02d", Integer.valueOf(customDatePickerNew.f198789i), Integer.valueOf(customDatePickerNew.f198790m)) : String.format(Locale.US, "%04d", Integer.valueOf(customDatePickerNew.f198789i));
    }

    public void b() {
        o9.i iVar = this.f198893d;
        if (iVar != null) {
            iVar.dismiss();
        }
    }

    public void c(View view) {
        LinearLayout linearLayout = this.f198899m;
        if (linearLayout != null) {
            if (view == null) {
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout.setVisibility(0);
            this.f198899m.removeAllViews();
            this.f198899m.setGravity(17);
            this.f198899m.addView(view, new LinearLayout.LayoutParams(-1, -2));
        }
    }

    public void d(int i16, int i17, int i18) {
        CustomDatePickerNew customDatePickerNew;
        if (i16 < 0 || i17 < 0 || i18 < 0 || (customDatePickerNew = this.f198900n) == null) {
            return;
        }
        customDatePickerNew.f198795r = i16;
        customDatePickerNew.f198796s = i17;
        customDatePickerNew.f198797t = i18;
        if (customDatePickerNew.f198784d == null) {
            customDatePickerNew.f198784d = customDatePickerNew.f198785e.d();
        }
    }

    public void e(int i16, int i17, int i18) {
        if (i16 < 0 || i17 < 0 || i18 < 0) {
            return;
        }
        Calendar calendar = Calendar.getInstance(Locale.US);
        calendar.set(i16, i17 - 1, i18);
        CustomDatePickerNew customDatePickerNew = this.f198900n;
        if (customDatePickerNew != null) {
            customDatePickerNew.setMaxDate(Long.valueOf(calendar.getTimeInMillis()));
        }
    }

    public void f(int i16, int i17, int i18) {
        if (i16 < 0 || i17 < 0 || i18 < 0) {
            return;
        }
        Calendar calendar = Calendar.getInstance(Locale.US);
        calendar.set(i16, i17 - 1, i18);
        CustomDatePickerNew customDatePickerNew = this.f198900n;
        if (customDatePickerNew != null) {
            customDatePickerNew.setMinDate(Long.valueOf(calendar.getTimeInMillis()));
        }
    }

    public void g(boolean z16, boolean z17, boolean z18) {
        CustomDatePickerNew customDatePickerNew = this.f198900n;
        if (customDatePickerNew != null) {
            customDatePickerNew.f198792o = z18;
            customDatePickerNew.f198793p = z17;
            customDatePickerNew.f198794q = z16;
        }
    }

    public void h() throws Resources.NotFoundException {
        if (this.f198893d != null) {
            CustomDatePickerNew customDatePickerNew = this.f198900n;
            if (customDatePickerNew != null) {
                customDatePickerNew.a();
            }
            this.f198893d.show();
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }
}
