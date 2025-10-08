package di4;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f211770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f211771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f211772f;

    public r(h0 h0Var, h0 h0Var2, h0 h0Var3) {
        this.f211770d = h0Var;
        this.f211771e = h0Var2;
        this.f211772f = h0Var3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout = (FrameLayout) this.f211770d.f292782d;
        int height = ((TextView) this.f211771e.f292782d).getHeight();
        kotlin.jvm.internal.o.d(this.f211772f.f292782d);
        frameLayout.setPadding(0, (int) (((height - ((WeImageView) r2).getHeight()) / 2.0f) + 0.5f), 0, 0);
    }
}
