package rd1;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* loaded from: classes8.dex */
public abstract class q extends LinearLayout {

    /* renamed from: d */
    public int f344435d;

    /* renamed from: e */
    public Bitmap f344436e;

    /* renamed from: f */
    public Bitmap f344437f;

    /* renamed from: g */
    public ImageView f344438g;

    /* renamed from: h */
    public di5.l f344439h;

    public final void a(String url, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        wt0.d0.f417016a.m(new p(z16, this), url, null);
    }

    public final void b(int i16) {
        if (i16 == -1) {
            Bitmap bitmap = this.f344436e;
            if (bitmap != null) {
                getIcon().setImageBitmap(bitmap);
                return;
            }
            return;
        }
        Bitmap bitmap2 = this.f344437f;
        if (bitmap2 != null) {
            getIcon().setImageBitmap(bitmap2);
        }
    }

    public final ImageView getIcon() {
        ImageView imageView = this.f344438g;
        if (imageView != null) {
            return imageView;
        }
        kotlin.jvm.internal.o.o("icon");
        throw null;
    }

    public final Bitmap getMDmBitmap() {
        return this.f344436e;
    }

    public final Bitmap getMLmBitmap() {
        return this.f344437f;
    }

    public final di5.l getMOnViewCreated() {
        di5.l lVar = this.f344439h;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.o.o("mOnViewCreated");
        throw null;
    }

    public final int getMStyleColor() {
        return this.f344435d;
    }

    public void setColor(int i16) {
        if (this.f344435d == i16) {
            return;
        }
        b(i16);
        this.f344435d = i16;
    }

    public final void setIcon(ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "<set-?>");
        this.f344438g = imageView;
    }

    public final void setMDmBitmap(Bitmap bitmap) {
        this.f344436e = bitmap;
    }

    public final void setMLmBitmap(Bitmap bitmap) {
        this.f344437f = bitmap;
    }

    public final void setMOnViewCreated(di5.l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<set-?>");
        this.f344439h = lVar;
    }

    public final void setMStyleColor(int i16) {
        this.f344435d = i16;
    }
}
