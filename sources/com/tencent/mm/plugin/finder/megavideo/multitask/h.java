package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.content.Context;
import android.graphics.Bitmap;
import b93.v;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public final class h extends v {
    public static final c B = new c(null);
    public static final b C = new b();
    public di5.a A;

    /* renamed from: x, reason: collision with root package name */
    public final Context f113939x;

    /* renamed from: y, reason: collision with root package name */
    public di5.a f113940y;

    /* renamed from: z, reason: collision with root package name */
    public di5.a f113941z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, s83.c cVar) {
        super(cVar);
        kotlin.jvm.internal.o.g(context, "context");
        this.f113939x = context;
    }

    public static void c0(h hVar, Bitmap bitmap, int[] iArr, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bitmap = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        s83.c cVar = hVar.f13431d;
        if (cVar != null) {
            if (bitmap == null) {
                bitmap = z16 ? hVar.f13443p : hVar.h(cVar.getBitmap());
            }
            hVar.l(bitmap, true);
        }
    }

    @Override // b93.b
    public void B(boolean z16) {
        super.B(z16);
    }

    @Override // b93.b
    public boolean E() {
        di5.a aVar = this.A;
        return !(aVar != null && !((Boolean) aVar.invoke()).booleanValue());
    }

    @Override // b93.v
    public void Q(boolean z16) {
        super.Q(true);
    }

    @Override // b93.v
    public boolean U(int i16, boolean z16) {
        return super.U(i16, z16);
    }

    @Override // b93.v
    public boolean Z() {
        di5.a aVar = this.f113941z;
        return !(aVar != null && !((Boolean) aVar.invoke()).booleanValue());
    }

    public final void d0(boolean z16) {
        if (z16) {
            v83.f fVar = this.f13435h;
            if (fVar != null) {
                ((v83.e) fVar).c();
                return;
            }
            return;
        }
        v83.f fVar2 = this.f13435h;
        if (fVar2 != null) {
            v83.e eVar = (v83.e) fVar2;
            m2.j("MicroMsg.FloatMultiTaskIndicatorController", "stop FloatIndicatorController", null);
            x3.h(new v83.b(eVar));
            eVar.f380225b.h(null);
        }
    }

    @Override // b93.b, b93.e
    public void j() {
        di5.a aVar = this.f113940y;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // b93.b
    public boolean x() {
        return true;
    }

    @Override // b93.v, b93.b
    public void y(int i16, String str) {
        super.y(i16, str);
        this.f13437j = new e(this);
    }
}
