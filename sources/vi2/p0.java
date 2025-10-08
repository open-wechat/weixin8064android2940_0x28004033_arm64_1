package vi2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f382333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(AppCompatActivity appCompatActivity) {
        super(0);
        this.f382333d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f382333d;
        kotlin.jvm.internal.o.g(activity, "activity");
        return ((PostMainUIC) d05.z.f207384a.a(activity).a(PostMainUIC.class)).N3();
    }
}
