package vs2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bi4.e;
import bv4.n0;
import ft4.f;
import ji4.i;
import ki4.h;
import kotlin.jvm.internal.o;
import mh4.o0;

/* loaded from: classes9.dex */
public final class c extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final rh4.a f385885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        o0 o0Var = (o0) n0.c(o0.class);
        a aVar = new a(activity, this);
        ((e) o0Var).getClass();
        this.f385885d = new i(aVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ((ci4.e) this.f385885d).c();
        f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.o0(getActivity(), new b(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        i iVar = (i) this.f385885d;
        if (iVar.f280274g) {
            iVar.f280274g = false;
            return;
        }
        if (!iVar.f().f280307l) {
            h hVar = iVar.f().f280299d;
            if (hVar != null) {
                hVar.h(false);
            }
            iVar.f().h();
        }
        iVar.f().f280307l = false;
    }
}
