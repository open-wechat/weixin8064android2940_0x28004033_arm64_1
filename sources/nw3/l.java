package nw3;

import android.graphics.Bitmap;
import android.util.Size;
import androidx.appcompat.widget.AppCompatImageView;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import r90.j4;

/* loaded from: classes4.dex */
public final class l implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatImageView f314897a;

    /* renamed from: b, reason: collision with root package name */
    public di5.l f314898b;

    /* renamed from: c, reason: collision with root package name */
    public iw3.i f314899c;

    public l(AppCompatImageView host) {
        kotlin.jvm.internal.o.g(host, "host");
        this.f314897a = host;
    }

    public final void a(Bitmap bitmap, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("blurBitmap", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("xlab");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("xlabeffect");
        ((kz.a) ((lz.h) n0.c(lz.h.class))).ga("pag");
        o65.d dVar = new o65.d();
        o65.p pVar = dVar.f316908e;
        pVar.f316973r.f316977b = 1;
        dVar.b(bitmap);
        SnsMethodCalculate.markStartTimeMs("clamSize", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$Companion");
        if (i16 > 1080) {
            i17 = fi5.d.a(((1080 * 1.0d) / i16) * i17);
            i16 = 1080;
        }
        Size size = new Size(i16, i17);
        SnsMethodCalculate.markEndTimeMs("clamSize", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$Companion");
        int width = size.getWidth();
        int height = size.getHeight();
        dVar.f316905b = width;
        dVar.f316906c = height;
        pVar.f316957b.d();
        dVar.a(new g(this, bitmap));
        SnsMethodCalculate.markEndTimeMs("blurBitmap", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
    }

    public final AppCompatImageView b() {
        SnsMethodCalculate.markStartTimeMs("getHost", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        SnsMethodCalculate.markEndTimeMs("getHost", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        return this.f314897a;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.String r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nw3.l.c(java.lang.String, boolean):void");
    }
}
