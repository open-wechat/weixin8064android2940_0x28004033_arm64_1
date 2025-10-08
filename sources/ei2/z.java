package ei2;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public final class z extends UIComponent {

    /* renamed from: d */
    public TextView f221605d;

    /* renamed from: e */
    public TextView f221606e;

    /* renamed from: f */
    public final int f221607f;

    /* renamed from: g */
    public final int f221608g;

    /* renamed from: h */
    public final int f221609h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity act) {
        super(act);
        kotlin.jvm.internal.o.g(act, "act");
        this.f221607f = lk.a(a3.f181960a, 8);
        this.f221608g = lk.a(a3.f181960a, 16);
        this.f221609h = nk.b(a3.f181960a).x - lk.a(a3.f181960a, 48);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = getContext().findViewById(R.id.ho6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f221605d = (TextView) viewFindViewById;
        View viewFindViewById2 = getContext().findViewById(R.id.hnx);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f221606e = (TextView) viewFindViewById2;
    }
}
