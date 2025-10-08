package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.plugin.location.ui.RemarkUI;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import com.tencent.mm.repairer.config.global.RepairerConfigLocationPoiDrawer;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes13.dex */
public abstract class a extends c13.e {

    /* renamed from: d */
    public final Activity f136058d;

    /* renamed from: e */
    public b13.d f136059e;

    /* renamed from: i */
    public f f136063i;

    /* renamed from: o */
    public String f136066o;

    /* renamed from: r */
    public int f136069r;

    /* renamed from: t */
    public SoSoMapView f136071t;

    /* renamed from: u */
    public long f136072u;

    /* renamed from: w */
    public ru0.e f136074w;

    /* renamed from: f */
    public int f136060f = 0;

    /* renamed from: g */
    public final LocationInfo f136061g = new LocationInfo(false);

    /* renamed from: h */
    public final LocationInfo f136062h = new LocationInfo(false);

    /* renamed from: m */
    public final HashMap f136064m = new HashMap();

    /* renamed from: p */
    public String f136067p = "";

    /* renamed from: q */
    public ArrayList f136068q = new ArrayList();

    /* renamed from: s */
    public String f136070s = "";

    /* renamed from: v */
    public String f136073v = "";

    /* renamed from: x */
    public final o20.e f136075x = new c(this);

    /* renamed from: n */
    public final o20.f f136065n = ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa();

    public a(Activity activity) {
        this.f136058d = activity;
    }

    @Override // c13.e
    public void d() {
        this.f136058d.finish();
    }

    public abstract void j();

    public abstract void k();

    public void l() {
        Activity activity = this.f136058d;
        Intent intent = new Intent(activity, (Class<?>) RemarkUI.class);
        intent.putExtra("key_nullable", true);
        String str = this.f136066o;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        intent.putExtra("key_value", str);
        intent.putExtra("key_hint", activity.getString(R.string.ggs));
        intent.putExtra("Kwebmap_locaion", this.f136061g.f135918h);
        intent.putExtra("kFavInfoLocalId", n().getLongExtra("kFavInfoLocalId", -1L));
        intent.putExtra("kRemark", n().getStringExtra("kRemark"));
        Activity activity2 = this.f136058d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4096);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity2, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/BaseMapUI", "editRemark", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public View m(int i16) {
        return this.f136058d.findViewById(i16);
    }

    public Intent n() {
        return this.f136058d.getIntent();
    }

    public abstract int o();

    public void p() {
        View currentFocus;
        IBinder windowToken;
        Activity activity = this.f136058d;
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null || (windowToken = currentFocus.getWindowToken()) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
    }

    public boolean q() {
        RepairerConfigLocationPoiDrawer repairerConfigLocationPoiDrawer = new RepairerConfigLocationPoiDrawer();
        return qy1.d.g().c(repairerConfigLocationPoiDrawer) == 1 || v55.c1.f378898a.g(repairerConfigLocationPoiDrawer) == 1;
    }

    public void r() {
        f fVar = this.f136063i;
        TextView textView = fVar.f136137i;
        if (textView == null || fVar.f136138j == null) {
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f136063i.f136137i.getContext();
        String str = this.f136066o;
        float textSize = this.f136063i.f136137i.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        ArrayList arrayList = this.f136068q;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f136063i.f136138j.setText("");
            return;
        }
        String str2 = (String) this.f136068q.get(0);
        String string = this.f136058d.getResources().getString(R.string.cdl);
        for (int i16 = 1; i16 < this.f136068q.size(); i16++) {
            str2 = str2 + string + ((String) this.f136068q.get(i16));
        }
        TextView textView2 = this.f136063i.f136138j;
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        Context context2 = this.f136063i.f136138j.getContext();
        float textSize2 = this.f136063i.f136138j.getTextSize();
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str2, textSize2));
    }

    public void s(int i16) {
        this.f136063i.f136136h.setBackgroundColor(i16);
        Boolean boolValueOf = Boolean.valueOf(gk.g(i16));
        if (boolValueOf.booleanValue()) {
            this.f136063i.f136130b.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
            this.f136063i.f136131c.getDrawable().setColorFilter(-1, PorterDuff.Mode.SRC_ATOP);
            this.f136063i.f136135g.setTextColor(a3.f181964e.getColor(R.color.ab0));
        } else {
            this.f136063i.f136130b.getDrawable().setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.f136063i.f136131c.getDrawable().setColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.f136063i.f136135g.setTextColor(a3.f181964e.getColor(R.color.fa));
        }
        Window window = this.f136058d.getWindow();
        window.clearFlags(201326592);
        window.addFlags(Integer.MIN_VALUE);
        eo.m.e();
        this.f136058d.getWindow().setStatusBarColor(i16);
        View decorView = this.f136058d.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility((boolValueOf.booleanValue() ? systemUiVisibility & (-8193) : systemUiVisibility | 8192) | 1280);
    }
}
