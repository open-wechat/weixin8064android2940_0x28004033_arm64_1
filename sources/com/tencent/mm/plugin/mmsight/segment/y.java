package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f140301d;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f140302e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f140303f = false;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f140304g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f140305h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RecyclerThumbSeekBar f140306i;

    public y(RecyclerThumbSeekBar recyclerThumbSeekBar, int i16, ImageView imageView, Bitmap bitmap, q3 q3Var) {
        this.f140306i = recyclerThumbSeekBar;
        this.f140301d = i16;
        this.f140302e = new WeakReference(imageView);
        this.f140304g = q3Var;
        this.f140305h = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        RecyclerThumbSeekBar recyclerThumbSeekBar = this.f140306i;
        if (this.f140303f) {
            com.tencent.mm.memory.u.f64973d.n(this.f140305h);
            return;
        }
        WeakReference weakReference = this.f140302e;
        if (((ImageView) weakReference.get()) == null) {
            com.tencent.mm.memory.u.f64973d.n(this.f140305h);
            return;
        }
        try {
            j jVarA = recyclerThumbSeekBar.f140081s.a();
            if (this.f140305h == null) {
                this.f140305h = com.tencent.mm.memory.u.f64973d.m(new com.tencent.mm.memory.t(jVarA.getScaledWidth(), jVarA.getScaledHeight()));
            }
            jVarA.reuseBitmap(this.f140305h);
            if (!this.f140303f) {
                this.f140305h = jVarA.getFrameAtTime(this.f140301d);
            }
            recyclerThumbSeekBar.f140081s.c(jVarA);
            if (this.f140305h == null || this.f140303f || weakReference.get() == null) {
                com.tencent.mm.memory.u.f64973d.n(this.f140305h);
            } else {
                this.f140304g.post(new x(recyclerThumbSeekBar, this.f140305h, (ImageView) weakReference.get(), this));
            }
        } catch (Exception e16) {
            m2.e("RecyclerThumbSeekBar", "get bitmap error " + e16.getMessage(), null);
            com.tencent.mm.memory.u.f64973d.n(this.f140305h);
        }
    }
}
