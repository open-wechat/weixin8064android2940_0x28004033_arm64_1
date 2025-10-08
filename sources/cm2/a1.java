package cm2;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f25128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f25129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f25130f;

    public a1(View view, int i16, kj kjVar) {
        this.f25128d = view;
        this.f25129e = i16;
        this.f25130f = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f25128d;
        view.getHitRect(rect);
        int i16 = this.f25129e;
        rect.inset(-i16, -i16);
        this.f25130f.a(new lj(rect, view));
    }
}
