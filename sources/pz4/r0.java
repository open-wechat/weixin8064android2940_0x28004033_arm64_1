package pz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Set;

/* loaded from: classes6.dex */
public final class r0 extends UIComponent {

    /* renamed from: d */
    public final oh5.g f332011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f332011d = oh5.h.a(q0.f332007d);
    }

    public final void B3() {
        m2.j(d05.o.TAG, "clearSer: " + C3().size(), null);
        C3().clear();
    }

    public final Set C3() {
        return (Set) ((oh5.n) this.f332011d).getValue();
    }
}
