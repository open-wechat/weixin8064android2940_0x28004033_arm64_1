package m83;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes13.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f303446a;

    /* renamed from: b, reason: collision with root package name */
    public final b f303447b;

    /* renamed from: c, reason: collision with root package name */
    public final k f303448c;

    /* renamed from: d, reason: collision with root package name */
    public final int f303449d;

    /* renamed from: e, reason: collision with root package name */
    public final int f303450e;

    /* renamed from: f, reason: collision with root package name */
    public View f303451f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f303452g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f303453h;

    /* renamed from: i, reason: collision with root package name */
    public int f303454i;

    /* renamed from: j, reason: collision with root package name */
    public final e4 f303455j;

    public j1(Context context, b statusManager, k kVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(statusManager, "statusManager");
        this.f303446a = context;
        this.f303447b = statusManager;
        this.f303448c = kVar;
        this.f303449d = 4;
        this.f303450e = 1;
        this.f303454i = 4;
        this.f303455j = new e4(new i1(this), true);
    }

    public final void a() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        Resources resources;
        TextView textView = this.f303452g;
        if (textView != null) {
            textView.setText(String.valueOf(this.f303454i));
        }
        TextView textView2 = this.f303453h;
        if (textView2 != null) {
            Context context = this.f303446a;
            textView2.setText((context == null || (resources = context.getResources()) == null) ? null : resources.getString(R.string.f48570hs4));
        }
        TextView textView3 = this.f303452g;
        if (textView3 != null) {
            textView3.setScaleX(1.5f);
        }
        TextView textView4 = this.f303452g;
        if (textView4 != null) {
            textView4.setScaleY(1.5f);
        }
        TextView textView5 = this.f303452g;
        if (textView5 == null || (viewPropertyAnimatorAnimate = textView5.animate()) == null || (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.0f)) == null || (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.0f)) == null || (duration = viewPropertyAnimatorScaleY.setDuration(200L)) == null) {
            return;
        }
        duration.start();
    }
}
