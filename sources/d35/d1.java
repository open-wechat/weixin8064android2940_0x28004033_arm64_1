package d35;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class d1 extends ob3.a {

    /* renamed from: d */
    public final oh5.g f207836d;

    /* renamed from: e */
    public final oh5.g f207837e;

    /* renamed from: f */
    public final oh5.g f207838f;

    /* renamed from: g */
    public final oh5.g f207839g;

    /* renamed from: h */
    public final oh5.g f207840h;

    /* renamed from: i */
    public final oh5.g f207841i;

    /* renamed from: m */
    public com.tencent.mm.ui.tools.z3 f207842m;

    /* renamed from: n */
    public ObjectAnimator f207843n;

    /* renamed from: o */
    public final oh5.g f207844o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207836d = oh5.h.a(new a1(this));
        this.f207837e = oh5.h.a(new r0(activity, this));
        this.f207838f = oh5.h.a(new q0(activity));
        this.f207839g = oh5.h.a(new y0(activity));
        this.f207840h = oh5.h.a(new z0(activity));
        this.f207841i = oh5.h.a(new x0(this));
        this.f207844o = oh5.h.a(new u0(this));
    }

    public final hl.i1 I3() {
        return (hl.i1) ((oh5.n) this.f207836d).getValue();
    }

    public void J3(boolean z16) {
        I3().o().setVisibility(z16 ? 0 : 8);
        I3().o().post(new b1(this, z16));
        I3().n().setVisibility(8);
        if (z16) {
            I3().f().setOnClickListener(new c1(this));
        }
    }

    public final void K3(x25.l0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        LinkedList linkedList = state.f419610o;
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (true ^ x8.K0((String) next)) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactBottomMenuUIC", "updateMenu: " + size, null);
        oh5.g gVar = this.f207837e;
        if (size > 0) {
            I3().f().setText(((String) ((oh5.n) gVar).getValue()) + '(' + size + ')');
        } else {
            I3().f().setText((String) ((oh5.n) gVar).getValue());
        }
        Button buttonF = I3().f();
        oh5.g gVar2 = this.f207838f;
        if (((Number) ((oh5.n) gVar2).getValue()).intValue() == 1) {
            buttonF.setTextColor(buttonF.getContext().getResources().getColorStateList(R.drawable.cvh));
            buttonF.setBackgroundResource(R.drawable.jw);
        } else if (((Number) ((oh5.n) gVar2).getValue()).intValue() == 0) {
            buttonF.setTextColor(buttonF.getContext().getResources().getColorStateList(R.color.io));
            buttonF.setBackgroundResource(R.drawable.jo);
        }
        I3().f().setEnabled(size > state.f419608m);
        I3().e().setVisibility((!((Boolean) ((oh5.n) this.f207839g).getValue()).booleanValue() || size <= 0) ? 8 : 0);
        I3().c().setVisibility(((Boolean) ((oh5.n) this.f207840h).getValue()).booleanValue() ? 0 : 8);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        if (((Boolean) ((oh5.n) this.f207840h).getValue()).booleanValue()) {
            I3().c().setOnContactDeselectListener((p0) ((oh5.n) this.f207841i).getValue());
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new w0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ObjectAnimator objectAnimator = this.f207843n;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        com.tencent.mm.ui.tools.z3 z3Var = this.f207842m;
        if (z3Var != null) {
            z3Var.d();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.ui.tools.z3 z3Var = this.f207842m;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        com.tencent.mm.ui.tools.z3 z3Var;
        super.onWindowFocusChanged(z16);
        if (!z16 || (z3Var = this.f207842m) == null) {
            return;
        }
        z3Var.e();
    }
}
