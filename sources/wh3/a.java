package wh3;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.h0;
import oh5.f0;
import vn.v1;

/* loaded from: classes13.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f392086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f392087e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(l lVar, h0 h0Var) {
        super(1);
        this.f392086d = lVar;
        this.f392087e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmapS0 = (Bitmap) obj;
        if (bitmapS0 != null) {
            v63.d dVar = this.f392086d.f392106q;
            kotlin.jvm.internal.o.d(dVar);
            float fB = dVar.b();
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_photo_align_long_side, true);
            int i16 = v1.f384941i.B;
            if (i16 != -1) {
                if (i16 == 0) {
                    zNa = false;
                } else if (i16 == 1) {
                    zNa = true;
                }
            }
            if (zNa) {
                if (bitmapS0.getHeight() > bitmapS0.getWidth()) {
                    if (bitmapS0.getHeight() > 1920.0f) {
                        float height = 1920.0f / bitmapS0.getHeight();
                        bitmapS0 = x.v0(bitmapS0, fB, height, height);
                    } else {
                        if (!(fB == 0.0f)) {
                            bitmapS0 = x.s0(bitmapS0, fB);
                        }
                    }
                } else if (bitmapS0.getWidth() > 1920.0f) {
                    float width = 1920.0f / bitmapS0.getWidth();
                    bitmapS0 = x.v0(bitmapS0, fB, width, width);
                } else {
                    if (!(fB == 0.0f)) {
                        bitmapS0 = x.s0(bitmapS0, fB);
                    }
                }
            } else if (bitmapS0.getHeight() > bitmapS0.getWidth()) {
                if (bitmapS0.getWidth() > 1080.0f) {
                    float width2 = 1080.0f / bitmapS0.getWidth();
                    bitmapS0 = x.v0(bitmapS0, fB, width2, width2);
                } else {
                    if (!(fB == 0.0f)) {
                        bitmapS0 = x.s0(bitmapS0, fB);
                    }
                }
            } else if (bitmapS0.getHeight() > 1080.0f) {
                float height2 = 1080.0f / bitmapS0.getHeight();
                bitmapS0 = x.v0(bitmapS0, fB, height2, height2);
            } else {
                if (!(fB == 0.0f)) {
                    bitmapS0 = x.s0(bitmapS0, fB);
                }
            }
            this.f392087e.f292782d = bitmapS0;
        }
        return f0.f319900a;
    }
}
