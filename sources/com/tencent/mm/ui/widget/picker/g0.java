package com.tencent.mm.ui.widget.picker;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.LinearLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.newjsapi.mb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.wxmm.v2helper;
import gj4.y2;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class g0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public o9.i f198864d;

    /* renamed from: e, reason: collision with root package name */
    public View f198865e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f198866f;

    /* renamed from: g, reason: collision with root package name */
    public int f198867g;

    /* renamed from: h, reason: collision with root package name */
    public BottomSheetBehavior f198868h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f198869i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f198870m;

    /* renamed from: n, reason: collision with root package name */
    public CustomTimePickerNew f198871n;

    /* renamed from: o, reason: collision with root package name */
    public f0 f198872o;

    public g0(Context context) {
        this.f198866f = context;
        this.f198864d = new o9.i(context, 0);
        View viewInflate = View.inflate(context, R.layout.d0m, null);
        this.f198865e = viewInflate;
        this.f198869i = (LinearLayout) viewInflate.findViewById(R.id.o7s);
        this.f198870m = (LinearLayout) this.f198865e.findViewById(R.id.o7t);
        this.f198871n = new CustomTimePickerNew(context);
        this.f198869i.removeAllViews();
        this.f198869i.setGravity(17);
        this.f198869i.addView(this.f198871n.getView(), new LinearLayout.LayoutParams(-1, -1));
        ((Button) this.f198865e.findViewById(R.id.khs)).setOnClickListener(new c0(this));
        ((Button) this.f198865e.findViewById(R.id.b5i)).setOnClickListener(new d0(this));
        this.f198864d.setContentView(this.f198865e);
        this.f198867g = lk.a(context, v2helper.EMethodSetPlayerPreCorrectCofOn);
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y((View) this.f198865e.getParent());
        this.f198868h = bottomSheetBehaviorY;
        if (bottomSheetBehaviorY != null) {
            bottomSheetBehaviorY.A(this.f198867g);
            this.f198868h.f26074p = false;
        }
        this.f198864d.setOnDismissListener(new e0(this));
    }

    public static void a(g0 g0Var, boolean z16, Object obj) {
        f0 f0Var = g0Var.f198872o;
        if (f0Var != null) {
            mb mbVar = (mb) f0Var;
            o9.i iVar = mbVar.f176239a.f198864d;
            if (iVar != null) {
                iVar.dismiss();
            }
            m2.j("MicroMsg.JsApiShowDatePickerView", "time set hasSetResult=" + z16 + ", result=" + obj, null);
            gj4.j jVar = mbVar.f176240b;
            y2 y2Var = mbVar.f176241c;
            if (!z16) {
                m2.j("MicroMsg.JsApiShowDatePickerView", "time set cancel", null);
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":cancel", null);
                return;
            }
            HashMap map = new HashMap();
            kotlin.jvm.internal.o.d(obj);
            map.put("selectTime", obj);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
    }
}
