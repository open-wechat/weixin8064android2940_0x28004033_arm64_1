package r54;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f342571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f342572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f342573f;

    public o0(TextView textView, int i16, View view) {
        this.f342571d = textView;
        this.f342572e = i16;
        this.f342573f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        TextView textView = this.f342571d;
        textView.getHitRect(rect);
        int i16 = rect.top;
        int i17 = this.f342572e;
        rect.top = i16 - i17;
        rect.bottom += i17;
        rect.left -= i17;
        rect.right += i17;
        this.f342573f.setTouchDelegate(new TouchDelegate(rect, textView));
    }
}
