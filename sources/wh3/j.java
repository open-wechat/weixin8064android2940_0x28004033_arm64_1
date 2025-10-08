package wh3;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import iw1.d0;
import iw1.e0;
import oh5.f0;
import vn.v1;

/* loaded from: classes13.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f392098d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(1);
        this.f392098d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmapS0 = (Bitmap) obj;
        l lVar = this.f392098d;
        dn0.j jVar = lVar.f392105p;
        kotlin.jvm.internal.o.d(jVar);
        jVar.f215043b.s(false);
        if (bitmapS0 == null) {
            t63.i iVar = lVar.f392107r;
            if (iVar != null) {
                iVar.a();
            }
            int i16 = l.E;
            m2.e("MicroMsg.AppBrandCameraPluginLayout", "record picture error cause null bitmap ", null);
        } else if (lVar.f392102m != lVar.f392100h) {
            v63.d dVar = lVar.f392106q;
            kotlin.jvm.internal.o.d(dVar);
            float fB = dVar.b();
            boolean zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_photo_align_long_side, true);
            int i17 = v1.f384941i.B;
            if (i17 != -1) {
                if (i17 == 0) {
                    zNa = false;
                } else if (i17 == 1) {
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
            t63.i iVar2 = lVar.f392107r;
            if (iVar2 != null) {
                iVar2.b(bitmapS0);
            }
        } else {
            t63.i iVar3 = lVar.f392107r;
            if (iVar3 != null) {
                iVar3.b(bitmapS0);
            }
        }
        return f0.f319900a;
    }
}
