package cm2;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f25175d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f25176e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f25177f;

    public j0(View view, int i16, kj kjVar) {
        this.f25175d = view;
        this.f25176e = i16;
        this.f25177f = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f25175d;
        view.getHitRect(rect);
        int i16 = this.f25176e;
        rect.inset(-i16, -i16);
        this.f25177f.a(new lj(rect, view));
    }
}
