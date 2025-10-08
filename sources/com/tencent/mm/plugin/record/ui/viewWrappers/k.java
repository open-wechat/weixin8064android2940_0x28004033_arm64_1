package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.record.ui.c0;
import com.tencent.mm.plugin.record.ui.d0;
import com.tencent.mm.plugin.record.ui.e0;
import com.tencent.mm.sdk.platformtools.x8;
import oh3.g2;
import rd5.t0;
import rd5.u0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rh3.b f146306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f146307e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f146308f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f146309g;

    public k(m mVar, rh3.b bVar, ImageView imageView, ProgressBar progressBar) {
        this.f146309g = mVar;
        this.f146306d = bVar;
        this.f146307e = imageView;
        this.f146308f = progressBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmapB;
        Bitmap bitmapA;
        final Bitmap bitmap;
        rh3.a aVar = (rh3.a) this.f146306d;
        int i16 = aVar.f345984e;
        int i17 = (i16 != 0 ? !(i16 == 1 && x8.K0(aVar.f345980a.f416107s)) : !g2.k(aVar.f345980a, aVar.f345990k, aVar.f345982c)) ? -1 : R.raw.record_errpicture_icon;
        if (i17 == -1) {
            i17 = R.raw.fav_list_img_default;
        }
        final int i18 = i17;
        rh3.a aVar2 = (rh3.a) this.f146306d;
        m mVar = this.f146309g;
        e0 e0Var = mVar.f146318a;
        int i19 = mVar.f146319b;
        c0 c0Var = new c0();
        zk0 zk0Var = aVar2.f345980a;
        c0Var.f146138a = zk0Var;
        c0Var.f146142e = false;
        c0Var.f146141d = i19;
        d0 d0Var = new d0();
        d0Var.f146151a = zk0Var;
        int i26 = aVar2.f345984e;
        if (i26 == 0) {
            if (!g2.k(zk0Var, aVar2.f345990k, aVar2.f345982c)) {
                c0Var.f146139b = aVar2.f345982c;
                c0Var.f146140c = aVar2.f345990k;
                bitmapB = e0Var.b(c0Var);
                aVar2.f345979l = true;
                if (bitmapB == null) {
                    d0Var.f146152b = aVar2.f345982c;
                    d0Var.f146153c = aVar2.f345990k;
                    bitmapA = e0Var.a(d0Var);
                    aVar2.f345979l = false;
                    bitmap = bitmapA;
                }
                bitmap = bitmapB;
            }
            bitmap = null;
        } else {
            if (i26 == 1) {
                c0Var.f146139b = aVar2.f345981b.field_localId;
                bitmapB = e0Var.b(c0Var);
                aVar2.f345979l = true;
                if (bitmapB == null) {
                    d0Var.f146152b = aVar2.f345981b.field_localId;
                    bitmapA = e0Var.a(d0Var);
                    aVar2.f345979l = false;
                    bitmap = bitmapA;
                }
                bitmap = bitmapB;
            }
            bitmap = null;
        }
        u0 u0Var = t0.f344539d;
        final ImageView imageView = this.f146307e;
        final ProgressBar progressBar = this.f146308f;
        final rh3.b bVar = this.f146306d;
        ((t0) u0Var).B(new Runnable() { // from class: com.tencent.mm.plugin.record.ui.viewWrappers.k$$a
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                ImageView imageView2 = imageView;
                ProgressBar progressBar2 = progressBar;
                Bitmap bitmap2 = bitmap;
                int i27 = i18;
                m mVar2 = this.f146310d.f146309g;
                rh3.b bVar2 = bVar;
                mVar2.d(imageView2, progressBar2, bitmap2, ((rh3.a) bVar2).f345979l, i27, bVar2.f345980a.T);
            }
        });
    }

    public String toString() {
        return super.toString() + "|fillView";
    }
}
