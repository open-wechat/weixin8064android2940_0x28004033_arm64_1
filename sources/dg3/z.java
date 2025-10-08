package dg3;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.LinkedList;
import wq4.jr3;

/* loaded from: classes3.dex */
public final class z extends UIComponent {

    /* renamed from: d */
    public final oh5.g f211202d;

    /* renamed from: e */
    public final oh5.g f211203e;

    /* renamed from: f */
    public int f211204f;

    /* renamed from: g */
    public r3 f211205g;

    /* renamed from: h */
    public final oh5.g f211206h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f211202d = oh5.h.a(new s(activity));
        this.f211203e = oh5.h.a(new w(activity));
        this.f211204f = 1;
        this.f211206h = oh5.h.a(new v(activity));
    }

    public final RecyclerView B3() {
        return (RecyclerView) ((oh5.n) this.f211202d).getValue();
    }

    public final Button C3() {
        return (Button) ((oh5.n) this.f211203e).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        if (cg3.o.f23687m == null) {
            m2.j("NewBizInfoAuthScopeUIC", "staticResp == null", null);
            getActivity().finish();
        } else {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.Q(1);
            B3().setLayoutManager(linearLayoutManager);
            RecyclerView recyclerViewB3 = B3();
            jr3 jr3Var = cg3.o.f23687m;
            kotlin.jvm.internal.o.d(jr3Var);
            LinkedList privacy_scope_item_list = jr3Var.f402648f;
            kotlin.jvm.internal.o.f(privacy_scope_item_list, "privacy_scope_item_list");
            recyclerViewB3.setAdapter(new r(privacy_scope_item_list, this));
        }
        C3().post(new u(this));
        C3().setOnClickListener(new t(this));
    }
}
