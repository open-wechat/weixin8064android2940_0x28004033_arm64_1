package li4;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes9.dex */
public final class h extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f298308d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f298309e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f298308d = oh5.h.a(new g(this));
        this.f298309e = oh5.h.a(new f(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((c) ((oh5.n) this.f298309e).getValue()).c();
    }
}
