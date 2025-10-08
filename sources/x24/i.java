package x24;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes.dex */
public final class i extends UIComponent {

    /* renamed from: d */
    public final oh5.g f419542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f419542d = oh5.h.a(h.f419541d);
    }

    public final String B3() {
        return (String) ((oh5.n) this.f419542d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ah0.v.J(null, new d(this));
    }
}
