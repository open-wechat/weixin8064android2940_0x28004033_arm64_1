package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class th extends h42.d {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di f127925g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f127926h;

    public th(di diVar, AppCompatActivity appCompatActivity) {
        this.f127925g = diVar;
        this.f127926h = appCompatActivity;
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        int i16;
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        if ((event instanceof h42.s) && ((i16 = ((h42.s) event).f258965d) == 0 || i16 == 4 || i16 == 5 || i16 == 1 || i16 == 7)) {
            return true;
        }
        return (event instanceof g42.f) && ((g42.f) event).f236016d == 17;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        di diVar = this.f127925g;
        if (diVar.getContext().getResources().getConfiguration().orientation == 2 || (ev5 instanceof g42.f) || !(ev5 instanceof h42.s)) {
            return;
        }
        boolean z16 = diVar.f126120t;
        AppCompatActivity appCompatActivity = this.f127926h;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderVideoOrientationUIC", "onEventHappen: error, need to set orientation into android:configChanges in AndroidManifest.xml, activity = " + appCompatActivity, null);
            return;
        }
        int i16 = ((h42.s) ev5).f258965d;
        diVar.f126122v = i16 == 0;
        if (i16 == 1) {
            if (!diVar.f126119s) {
                diVar.getContext().setRequestedOrientation(1);
            }
            diVar.f126114n = null;
            diVar.f126119s = true;
            return;
        }
        diVar.f126119s = false;
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoOrientationUIC", "onEventHappen: ev = " + ev5 + ", isLandScapeVideo = " + diVar.C3("ScrollEvent") + ", activity = " + appCompatActivity.getClass().getSimpleName(), null);
    }
}
