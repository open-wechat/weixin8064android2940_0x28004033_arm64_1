package d35;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class s3 extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207963d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f207964e;

    /* renamed from: f, reason: collision with root package name */
    public List f207965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207963d = oh5.h.a(new p3(this));
        this.f207964e = true;
        this.f207965f = new ArrayList();
    }

    public static final void J3(s3 s3Var, boolean z16, String str) {
        if (z16) {
            s3Var.getClass();
            if (wk5.n0.K(str)) {
                if (!(!s3Var.f207965f.isEmpty())) {
                    s3Var.K3().j().setVisibility(8);
                    WxRecyclerView wxRecyclerViewK = s3Var.K3().k();
                    if (wxRecyclerViewK == null) {
                        return;
                    }
                    wxRecyclerViewK.setImportantForAccessibility(0);
                    return;
                }
                s3Var.K3().j().setVisibility(0);
                s3Var.K3().a().r(null, s3Var.f207965f);
                WxRecyclerView wxRecyclerViewK2 = s3Var.K3().k();
                if (wxRecyclerViewK2 == null) {
                    return;
                }
                wxRecyclerViewK2.setImportantForAccessibility(4);
                return;
            }
        }
        s3Var.K3().j().setVisibility(8);
        WxRecyclerView wxRecyclerViewK3 = s3Var.K3().k();
        if (wxRecyclerViewK3 == null) {
            return;
        }
        wxRecyclerViewK3.setImportantForAccessibility(0);
    }

    public final hl.i1 K3() {
        return (hl.i1) ((oh5.n) this.f207963d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        ft4.f fVarD3;
        x25.l0 l0Var;
        super.onActivityResult(i16, i17, intent);
        if (intent == null || i16 != 3) {
            return;
        }
        String stringExtra = intent.getStringExtra("Select_Contact");
        if ((stringExtra == null || wk5.n0.K(stringExtra)) || (fVarD3 = D3()) == null || (l0Var = (x25.l0) fVarD3.getState()) == null) {
            return;
        }
        if (l0Var.e()) {
            ft4.f fVarD32 = D3();
            if (fVarD32 != null) {
                fVarD32.v(new x25.h0(wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null), i16));
                return;
            }
            return;
        }
        ft4.f fVarD33 = D3();
        if (fVarD33 != null) {
            fVarD33.v(new x25.a0(wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null), i16));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new o3(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f207964e) {
            this.f207964e = false;
            ah0.v.J(null, new r3(this));
        }
    }
}
