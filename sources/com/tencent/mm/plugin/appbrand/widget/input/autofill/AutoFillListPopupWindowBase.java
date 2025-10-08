package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Locale;

/* loaded from: classes12.dex */
class AutoFillListPopupWindowBase {

    /* renamed from: a, reason: collision with root package name */
    public final Context f86025a;

    /* renamed from: b, reason: collision with root package name */
    public final PopupWindow f86026b;

    /* renamed from: c, reason: collision with root package name */
    public ListAdapter f86027c;

    /* renamed from: d, reason: collision with root package name */
    public v f86028d;

    /* renamed from: e, reason: collision with root package name */
    public int f86029e;

    /* renamed from: f, reason: collision with root package name */
    public int f86030f;

    /* renamed from: g, reason: collision with root package name */
    public int f86031g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f86032h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f86033i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f86034j;

    /* renamed from: k, reason: collision with root package name */
    public final int f86035k;

    /* renamed from: l, reason: collision with root package name */
    public DataSetObserver f86036l;

    /* renamed from: m, reason: collision with root package name */
    public View f86037m;

    /* renamed from: n, reason: collision with root package name */
    public final a0 f86038n;

    /* renamed from: o, reason: collision with root package name */
    public final z f86039o;

    /* renamed from: p, reason: collision with root package name */
    public final y f86040p;

    /* renamed from: q, reason: collision with root package name */
    public final w f86041q;

    /* renamed from: r, reason: collision with root package name */
    public final q3 f86042r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f86043s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f86044t;

    public AutoFillListPopupWindowBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f35158gj);
    }

    public void a() {
        PopupWindow popupWindow = this.f86026b;
        popupWindow.dismiss();
        popupWindow.setContentView(null);
        this.f86028d = null;
        this.f86042r.removeCallbacks(this.f86038n);
    }

    public boolean b() {
        return this.f86026b.isShowing();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.input.autofill.AutoFillListPopupWindowBase.c():void");
    }

    public AutoFillListPopupWindowBase(Context context, AttributeSet attributeSet, int i16) {
        this.f86029e = -2;
        this.f86030f = -2;
        this.f86033i = false;
        this.f86034j = false;
        this.f86035k = Integer.MAX_VALUE;
        this.f86038n = new a0(this, null);
        this.f86039o = new z(this, null);
        this.f86040p = new y(this, null);
        this.f86041q = new w(this, null);
        this.f86042r = new q3();
        this.f86043s = new Rect();
        this.f86025a = context;
        PopupWindow popupWindow = new PopupWindow(context);
        this.f86026b = popupWindow;
        popupWindow.setInputMethodMode(1);
        Locale locale = context.getResources().getConfiguration().locale;
    }
}
