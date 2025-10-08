package j42;

import android.content.Context;
import android.widget.Scroller;

/* loaded from: classes9.dex */
public final class c1 extends Scroller {

    /* renamed from: a, reason: collision with root package name */
    public final int f276612a;

    public c1(Context context, int i16) {
        super(context);
        this.f276612a = i16;
    }

    @Override // android.widget.Scroller
    public void startScroll(int i16, int i17, int i18, int i19, int i26) {
        super.startScroll(i16, i17, i18, i19, this.f276612a);
    }
}
