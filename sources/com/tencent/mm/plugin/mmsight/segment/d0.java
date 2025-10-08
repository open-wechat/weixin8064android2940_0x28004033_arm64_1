package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f140198d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f140199e;

    /* renamed from: f, reason: collision with root package name */
    public final q3 f140200f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakReference f140201g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f140202h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140203i;

    public d0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend, int i16, ImageView imageView, Bitmap bitmap, q3 handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f140203i = recyclerThumbSeekBarExtend;
        this.f140198d = i16;
        this.f140199e = bitmap;
        this.f140200f = handler;
        this.f140201g = new WeakReference(imageView);
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend = this.f140203i;
        if (this.f140202h) {
            com.tencent.mm.memory.u.f64973d.n(this.f140199e);
            return;
        }
        WeakReference weakReference = this.f140201g;
        if (((ImageView) weakReference.get()) == null) {
            com.tencent.mm.memory.u.f64973d.n(this.f140199e);
            return;
        }
        try {
            j jVarA = recyclerThumbSeekBarExtend.f140099u.a();
            if (this.f140199e == null) {
                this.f140199e = com.tencent.mm.memory.u.f64973d.m(new com.tencent.mm.memory.t(jVarA.getScaledWidth(), jVarA.getScaledHeight()));
            }
            jVarA.reuseBitmap(this.f140199e);
            if (!this.f140202h) {
                this.f140199e = jVarA.getFrameAtTime(this.f140198d);
            }
            recyclerThumbSeekBarExtend.f140099u.c(jVarA);
            if (this.f140199e == null || this.f140202h || weakReference.get() == null) {
                com.tencent.mm.memory.u.f64973d.n(this.f140199e);
            } else {
                this.f140200f.post(new c0(recyclerThumbSeekBarExtend, this.f140199e, (ImageView) weakReference.get(), this));
            }
        } catch (Exception e16) {
            m2.e("RecyclerThumbSeekBar", "get bitmap error " + e16.getMessage(), null);
            com.tencent.mm.memory.u.f64973d.n(this.f140199e);
        }
    }
}
