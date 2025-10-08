package cm2;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.ui.kj;
import com.tencent.mm.ui.lj;

/* loaded from: classes2.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f25164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f25165e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f25166f;

    public h(View view, int i16, kj kjVar) {
        this.f25164d = view;
        this.f25165e = i16;
        this.f25166f = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f25164d;
        view.getHitRect(rect);
        int i16 = this.f25165e;
        rect.inset(-i16, -i16);
        this.f25166f.a(new lj(rect, view));
    }
}
