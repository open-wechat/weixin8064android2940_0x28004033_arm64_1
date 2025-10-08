package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class sr extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f127793d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f127794e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127793d = oh5.h.a(new rr(this));
    }

    public final void B3(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (this.f127794e) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskSnapshotUIC", "dismissSnapshot: success, source = ".concat(source), null);
            this.f127794e = false;
            View decorView = getActivity().getWindow().getDecorView();
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup != null) {
                viewGroup.removeView(C3());
            }
            C3().setImageDrawable(null);
        }
    }

    public final ImageView C3() {
        return (ImageView) ((oh5.n) this.f127793d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Throwable {
        String stringExtra = getIntent().getStringExtra("KEY_VIDEO_THUMB_LOCAL_PATH");
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskSnapshotUIC", "onCreate: snapshotPath = " + stringExtra, null);
        Bitmap bitmapA = s93.b.f354099a.a(stringExtra, null);
        if (bitmapA == null || bitmapA.isRecycled() || bitmapA.getWidth() == 0 || bitmapA.getHeight() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderMultiTaskSnapshotUIC", "onCreate: snapshot error, contentViewBitmap = " + bitmapA, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderMultiTaskSnapshotUIC", "onCreate: add snapshot to decor, width = " + bitmapA.getWidth() + "  height = " + bitmapA.getHeight(), null);
        C3().setImageBitmap(bitmapA);
        C3().setBackgroundColor(-16777216);
        View decorView = getActivity().getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            viewGroup.addView(C3(), -1, -1);
            this.f127794e = true;
        }
        ah0.v.T(3000L, new qr(this));
    }
}
