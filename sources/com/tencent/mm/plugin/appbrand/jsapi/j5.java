package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.EditText;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class j5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k5 f76535d;

    /* renamed from: e */
    public final /* synthetic */ Activity f76536e;

    /* renamed from: f */
    public final /* synthetic */ String f76537f;

    /* renamed from: g */
    public final /* synthetic */ c0 f76538g;

    /* renamed from: h */
    public final /* synthetic */ int f76539h;

    public j5(k5 k5Var, Activity activity, String str, c0 c0Var, int i16) {
        this.f76535d = k5Var;
        this.f76536e = activity;
        this.f76537f = str;
        this.f76538g = c0Var;
        this.f76539h = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f76535d.getClass();
        Activity activity = this.f76536e;
        EditText editText = new EditText(activity);
        editText.setHint(activity.getResources().getString(R.string.a2n));
        editText.setGravity(51);
        editText.setTextSize(0, s65.x.a(activity, 15.0f));
        editText.setMaxEms(80);
        editText.setMaxLines(2);
        editText.setEllipsize(TextUtils.TruncateAt.END);
        m00.i0 i0Var = (m00.i0) bv4.n0.c(m00.i0.class);
        h5 h5Var = h5.f76490d;
        ((f12.y0) i0Var).getClass();
        md2.k4.f304092a.Y2(editText, null, 80, 40, (48 & 16) != 0 ? true : true, (48 & 32) != 0 ? com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2 : null, h5Var);
        editText.setPadding(editText.getPaddingLeft(), activity.getResources().getDimensionPixelOffset(R.dimen.bl), editText.getPaddingRight(), activity.getResources().getDimensionPixelOffset(R.dimen.bl));
        editText.setBackgroundColor(activity.getResources().getColor(R.color.cq));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        editText.setHeight(s65.x.a(activity, 100.0f));
        editText.setLayoutParams(layoutParams);
        editText.setText(this.f76537f);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(activity);
        r1Var.t(activity.getResources().getString(R.string.a2o));
        r1Var.d(editText);
        r1Var.b(new i5(this.f76536e, editText, this.f76538g, this.f76539h, this.f76535d));
        r1Var.o();
        com.tencent.mm.sdk.platformtools.m2.j("JsApiEditTextWithPopForm", "showEditTextDialog", null);
    }
}
