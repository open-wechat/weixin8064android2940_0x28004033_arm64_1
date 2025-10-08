package vi2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f382455d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(AppCompatActivity appCompatActivity) {
        super(0);
        this.f382455d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f382455d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class)).N3();
    }
}
