package iz2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegSuccessUI;
import oh5.f0;

/* loaded from: classes12.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchRegSuccessUI f275204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(KidsWatchRegSuccessUI kidsWatchRegSuccessUI) {
        super(0);
        this.f275204d = kidsWatchRegSuccessUI;
    }

    @Override // di5.a
    public Object invoke() {
        jz2.a aVar = jz2.a.f284892a;
        KidsWatchRegSuccessUI kidsWatchRegSuccessUI = this.f275204d;
        AppCompatActivity context = kidsWatchRegSuccessUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String str = kidsWatchRegSuccessUI.f134702e;
        if (str != null) {
            aVar.a(context, str, false);
            return f0.f319900a;
        }
        kotlin.jvm.internal.o.o("loginUrl");
        throw null;
    }
}
