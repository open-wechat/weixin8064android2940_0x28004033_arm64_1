package vi2;

import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f382435d;

    public x(u0 u0Var) {
        this.f382435d = u0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u0 u0Var = this.f382435d;
        RelativeLayout relativeLayout = u0Var.f382401m;
        if (relativeLayout == null) {
            kotlin.jvm.internal.o.o("shortTitleLayout");
            throw null;
        }
        AppCompatActivity activity = u0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class)).E3(relativeLayout, true);
    }
}
