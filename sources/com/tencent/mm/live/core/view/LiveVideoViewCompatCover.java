package com.tencent.mm.live.core.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wi0.g;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/live/core/view/LiveVideoViewCompatCover;", "Landroid/widget/FrameLayout;", "Lcom/tencent/rtmp/ui/TXCloudVideoView;", "getVideoView", "Landroid/graphics/Bitmap;", "bitmap", "Loh5/f0;", "setCoverImage", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class LiveVideoViewCompatCover extends FrameLayout {

    /* renamed from: d */
    public ImageView f64625d;

    /* renamed from: e */
    public LiveVideoView f64626e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVideoViewCompatCover(Context context) {
        super(context);
        o.g(context, "context");
        b();
    }

    public final void a() {
        ImageView imageView;
        ImageView imageView2 = this.f64625d;
        boolean z16 = false;
        if (imageView2 != null && imageView2.isShown()) {
            z16 = true;
        }
        m2.j("LiveVideoViewCompatCover", "hideCoverImage coverShown=" + z16, null);
        if (z16 && (imageView = this.f64625d) != null) {
            imageView.post(new g(this));
        }
    }

    public final void b() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        LiveVideoView liveVideoView = new LiveVideoView(context);
        liveVideoView.a(false).getHolder().setFormat(-3);
        this.f64626e = liveVideoView;
        addView(liveVideoView);
        ImageView imageView = new ImageView(getContext());
        this.f64625d = imageView;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView2 = this.f64625d;
        if (imageView2 != null) {
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        ImageView imageView3 = this.f64625d;
        if (imageView3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(imageView3, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            a.d(imageView3, arrayList2.toArray(), "com/tencent/mm/live/core/view/LiveVideoViewCompatCover", "initCoverImageView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(imageView3, "com/tencent/mm/live/core/view/LiveVideoViewCompatCover", "initCoverImageView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a.f(imageView3, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    public final TXCloudVideoView getVideoView() {
        LiveVideoView liveVideoView = this.f64626e;
        if (liveVideoView != null) {
            return liveVideoView;
        }
        o.o("liveVideoView");
        throw null;
    }

    public final void setCoverImage(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        m2.j("LiveVideoViewCompatCover", "setCoverImage", null);
        addView(this.f64625d);
        ImageView imageView = this.f64625d;
        if (imageView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(imageView, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            a.d(imageView, arrayList2.toArray(), "com/tencent/mm/live/core/view/LiveVideoViewCompatCover", "setCoverImage", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            imageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(imageView, "com/tencent/mm/live/core/view/LiveVideoViewCompatCover", "setCoverImage", "(Landroid/graphics/Bitmap;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            a.f(imageView, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LiveVideoView liveVideoView = this.f64626e;
        if (liveVideoView == null) {
            o.o("liveVideoView");
            throw null;
        }
        liveVideoView.setAlpha(0.0f);
        ImageView imageView2 = this.f64625d;
        if (imageView2 != null) {
            imageView2.setImageBitmap(bitmap);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVideoViewCompatCover(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        b();
    }
}
