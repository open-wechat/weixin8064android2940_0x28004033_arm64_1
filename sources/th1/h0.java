package th1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public class h0 extends ob3.a {

    /* renamed from: d */
    public ft4.f f364473d;

    /* renamed from: e */
    public final oh5.g f364474e;

    /* renamed from: f */
    public y f364475f;

    /* renamed from: g */
    public RecyclerView.LayoutManager f364476g;

    /* renamed from: h */
    public boolean f364477h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f364474e = oh5.h.a(new g0(this));
    }

    public Object I3(Continuation continuation) {
        return ph5.p0.f327427d;
    }

    public final ft4.f J3() {
        ft4.f fVar = this.f364473d;
        if (fVar != null) {
            return fVar;
        }
        ft4.f fVarD3 = D3();
        this.f364473d = fVarD3;
        return fVarD3;
    }

    public void K3() {
        d05.e.launch$default(this, null, null, new c0(this, r3.g(getActivity(), getString(R.string.mwe), true, 3, new d0(this)), null), 3, null);
    }

    public void L3(z item, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        K3();
        ft4.f fVarJ3 = J3();
        if (fVarJ3 != null) {
            fVarJ3.l3(getActivity(), new e0(this));
        }
        ft4.f fVarJ32 = J3();
        if (fVarJ32 != null) {
            fVarJ32.r(getActivity(), new f0(this));
        }
    }
}
