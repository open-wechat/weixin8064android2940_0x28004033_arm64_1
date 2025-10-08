package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import b13.g;
import bv4.n0;
import c13.h;
import com.tencent.mapsdk.raster.model.Circle;
import com.tencent.mm.R;
import ru0.c;
import ru0.e;
import ru0.p;

/* loaded from: classes11.dex */
public class MyPoiPoint extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public h f135943d;

    /* renamed from: e, reason: collision with root package name */
    public e f135944e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f135945f;

    /* renamed from: g, reason: collision with root package name */
    public Circle f135946g;

    /* renamed from: h, reason: collision with root package name */
    public final c f135947h;

    public MyPoiPoint(Context context, h hVar) {
        super(context);
        this.f135945f = false;
        this.f135947h = new g(this);
        a(context);
        this.f135943d = hVar;
    }

    public final void a(Context context) {
        LayoutInflater.from(context).inflate(R.layout.c_3, (ViewGroup) this, true);
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        p pVarD = p.d();
        this.f135944e = pVarD;
        pVarD.h(this.f135947h, true);
    }

    public void setIMapView(h hVar) {
        this.f135943d = hVar;
    }

    public MyPoiPoint(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135945f = false;
        this.f135947h = new g(this);
        a(context);
    }

    public MyPoiPoint(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f135945f = false;
        this.f135947h = new g(this);
        a(context);
    }
}
