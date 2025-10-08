package u32;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f369356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f369357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f369358f;

    public i0(View view, int i16, kj kjVar) {
        this.f369356d = view;
        this.f369357e = i16;
        this.f369358f = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f369356d;
        view.getHitRect(rect);
        rect.left -= this.f369357e;
        this.f369358f.a(new lj(rect, view));
    }
}
