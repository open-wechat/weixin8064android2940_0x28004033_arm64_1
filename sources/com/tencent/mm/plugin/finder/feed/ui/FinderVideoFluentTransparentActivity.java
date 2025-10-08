package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.fluent.ViewFluentTransparentActivity;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderVideoFluentTransparentActivity;", "Lcom/tencent/mm/ui/fluent/ViewFluentTransparentActivity;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes3.dex */
public final class FinderVideoFluentTransparentActivity extends ViewFluentTransparentActivity {

    /* renamed from: h, reason: collision with root package name */
    public ImageView f103845h;

    @Override // com.tencent.mm.ui.fluent.ViewFluentTransparentActivity
    public boolean B6(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        activity.hashCode();
        return true;
    }

    @Override // com.tencent.mm.ui.fluent.ViewFluentTransparentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (com.tencent.mm.ui.oj.C()) {
            setTheme(R.style.f49893la);
        } else {
            setTheme(R.style.f49893la);
        }
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            kotlin.jvm.internal.o.f(attributes, "getAttributes(...)");
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) decorView;
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.b();
        }
        ImageView imageView = new ImageView(this);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f103845h = imageView;
        viewGroup.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        ImageView imageView2 = this.f103845h;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("bgView");
            throw null;
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = this.f103845h;
        if (imageView3 != null) {
            imageView3.setImageDrawable(new ColorDrawable(-16777216));
        } else {
            kotlin.jvm.internal.o.o("bgView");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.fluent.ViewFluentTransparentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
