package mr2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class n extends UIComponent {

    /* renamed from: d */
    public boolean f306336d;

    /* renamed from: e */
    public boolean f306337e;

    /* renamed from: f */
    public we2.q f306338f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        kotlin.jvm.internal.o.d(strC);
        this.f306338f = new we2.q(strC);
    }

    public final void B3(boolean z16) {
        m2.j("MicroMsg.MegaVideo19943ReportUIC", "isCreate from " + this.f306337e + " to " + z16, null);
        this.f306337e = z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        B3(true);
        we2.q qVar = this.f306338f;
        if (qVar != null) {
            qVar.e();
        }
        we2.q qVar2 = this.f306338f;
        if (qVar2 != null) {
            qVar2.b();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f306338f = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        we2.q qVar;
        super.onPause();
        we2.q qVar2 = this.f306338f;
        if (qVar2 != null) {
            qVar2.c();
        }
        if (this.f306336d || (qVar = this.f306338f) == null) {
            return;
        }
        qVar.f();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        we2.q qVar;
        if (!this.f306337e) {
            we2.q qVar2 = this.f306338f;
            if (qVar2 != null) {
                qVar2.b();
            }
            if (!this.f306336d && (qVar = this.f306338f) != null) {
                qVar.e();
            }
        }
        B3(false);
        this.f306336d = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        we2.q qVar = this.f306338f;
        if (qVar != null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            qVar.d("onStart ".concat(activity.getClass().getName()));
            qVar.f391397c = activity;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        we2.q qVar = this.f306338f;
        if (qVar != null) {
            qVar.a(getActivity());
        }
    }
}
