package k83;

import android.view.View;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;

/* loaded from: classes12.dex */
public final class l5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenCastBigView f287498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f287499e;

    public l5(ScreenCastBigView screenCastBigView, View view) {
        this.f287498d = screenCastBigView;
        this.f287499e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ScreenCastBigView", "dismiss ori dialog", null);
        ScreenCastBigView screenCastBigView = this.f287498d;
        View view = screenCastBigView.f141551h;
        View view2 = this.f287499e;
        if (kotlin.jvm.internal.o.b(view, view2)) {
            screenCastBigView.removeView(view2);
            screenCastBigView.f141551h = null;
            screenCastBigView.f141548e = 0;
        }
    }
}
