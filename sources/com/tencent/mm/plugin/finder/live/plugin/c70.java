package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class c70 implements com.tencent.xweb.o1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h70 f106194a;

    public c70(h70 h70Var) {
        this.f106194a = h70Var;
    }

    @Override // com.tencent.xweb.o1
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", "xfile on user cancel finish", null);
    }

    @Override // com.tencent.xweb.o1
    public void b(String str, HashMap map) {
    }

    @Override // com.tencent.xweb.o1
    public void c() {
    }

    @Override // com.tencent.xweb.o1
    public void d(int i16, Bitmap thumbnail) {
        kotlin.jvm.internal.o.g(thumbnail, "thumbnail");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", "xfile onThumbnailLoad " + i16, null);
    }

    @Override // com.tencent.xweb.o1
    public void e(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", "xfile onPageCountUpdate " + i16, null);
    }

    @Override // com.tencent.xweb.o1
    public void f(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", "xfile onPageChange " + i16 + " and pageWidth " + i17 + " and pageHeight " + i18, null);
        h70 h70Var = this.f106194a;
        com.tencent.xweb.r1.b(h70Var.f106829i, h70Var.f106830j);
        h70Var.getClass();
    }

    @Override // com.tencent.xweb.o1
    public void g(int i16, float f16, int i17, int i18, int i19, int i26) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveScreenShareWidget", "xfile onViewStatusChange " + i16 + " and pageWidth " + i17 + " and pageHeight " + i18 + " and scale " + f16 + " and transX " + i19 + " and " + i26, null);
    }

    @Override // com.tencent.xweb.o1
    public void h(MotionEvent motionEvent) {
    }

    @Override // com.tencent.xweb.o1
    public void i() {
    }

    @Override // com.tencent.xweb.o1
    public void onDoubleTap(MotionEvent motionEvent) {
    }
}
