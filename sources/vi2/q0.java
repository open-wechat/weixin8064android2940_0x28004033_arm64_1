package vi2;

import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f382361d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f382361d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f382361d;
        kotlin.jvm.internal.o.g(activity, "activity");
        ScrollView scrollView = ((PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class)).f115610g;
        if (scrollView != null) {
            return scrollView;
        }
        kotlin.jvm.internal.o.o("scrollView");
        throw null;
    }
}
