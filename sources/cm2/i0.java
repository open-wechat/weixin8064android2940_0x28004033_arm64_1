package cm2;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f25171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f25172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f25173f;

    public i0(View view, int i16, kj kjVar) {
        this.f25171d = view;
        this.f25172e = i16;
        this.f25173f = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f25171d;
        view.getHitRect(rect);
        int i16 = this.f25172e;
        rect.inset(-i16, -i16);
        this.f25173f.a(new lj(rect, view));
    }
}
