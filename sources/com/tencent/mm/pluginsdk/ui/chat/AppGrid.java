package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.AttributeSet;
import android.widget.AdapterView;
import android.widget.GridView;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class AppGrid extends GridView {

    /* renamed from: d */
    public f f179627d;

    /* renamed from: e */
    public final Context f179628e;

    /* renamed from: f */
    public int f179629f;

    /* renamed from: g */
    public int f179630g;

    /* renamed from: h */
    public int f179631h;

    /* renamed from: i */
    public int f179632i;

    /* renamed from: m */
    public int f179633m;

    /* renamed from: n */
    public e f179634n;

    /* renamed from: o */
    public SharedPreferences f179635o;

    /* renamed from: p */
    public WeakReference f179636p;

    /* renamed from: q */
    public final AdapterView.OnItemClickListener f179637q;

    /* renamed from: r */
    public final AdapterView.OnItemLongClickListener f179638r;

    public AppGrid(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f179630g = 0;
        this.f179631h = 0;
        this.f179636p = null;
        this.f179637q = new a(this);
        this.f179638r = new b(this);
        this.f179628e = context;
    }

    public static y b(x xVar) {
        if (xVar == null) {
            return null;
        }
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        return "zh_CN".equals(strD) ? xVar.f180309i2 : "zh_TW".equals(strD) ? xVar.f180311k2 : "zh_HK".equals(strD) ? xVar.f180310j2 : xVar.f180312l2;
    }

    @Override // android.widget.AdapterView
    public int getCount() {
        return this.f179634n.getCount();
    }

    public void setChattingContextRef(nx4.c cVar) {
        this.f179636p = new WeakReference(cVar);
    }

    public void setOnAppSelectedListener(f fVar) {
        this.f179627d = fVar;
    }

    public AppGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179630g = 0;
        this.f179631h = 0;
        this.f179636p = null;
        this.f179637q = new a(this);
        this.f179638r = new b(this);
        this.f179628e = context;
    }
}
