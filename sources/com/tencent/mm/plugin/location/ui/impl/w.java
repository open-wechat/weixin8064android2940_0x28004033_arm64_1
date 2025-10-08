package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mapsdk.raster.model.LatLng;

/* loaded from: classes13.dex */
public abstract class w extends c13.e {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f136238d;

    /* renamed from: e, reason: collision with root package name */
    public c13.h f136239e;

    /* renamed from: f, reason: collision with root package name */
    public int f136240f = 0;

    /* renamed from: g, reason: collision with root package name */
    public float f136241g = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    public float f136242h = 0.0f;

    public w(Activity activity) {
        this.f136238d = activity;
    }

    @Override // c13.e
    public boolean b(MotionEvent motionEvent) {
        return false;
    }

    @Override // c13.e
    public void d() {
    }

    @Override // c13.e
    public boolean g(int i16, KeyEvent keyEvent) {
        return false;
    }

    public View j(int i16) {
        return this.f136238d.findViewById(i16);
    }

    public Intent k() {
        return this.f136238d.getIntent();
    }

    public abstract void l(LatLng latLng);

    public abstract void m();
}
