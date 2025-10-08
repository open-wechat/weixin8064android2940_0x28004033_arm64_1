package k83;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f287489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f287490e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f287491f;

    public l(View view, int i16, View view2) {
        this.f287489d = view;
        this.f287490e = i16;
        this.f287491f = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Rect rect = new Rect();
        View view = this.f287489d;
        view.getHitRect(rect);
        int i16 = rect.top;
        int i17 = this.f287490e;
        rect.top = i16 - i17;
        rect.bottom += i17;
        rect.left -= i17;
        rect.right += i17;
        this.f287491f.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
