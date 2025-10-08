package wf3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import d05.z;
import dv0.j0;
import java.util.List;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import rg0.j1;
import wq4.a83;
import yf3.e7;

/* loaded from: classes3.dex */
public final class f extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final i2 f391606d;

    /* renamed from: e, reason: collision with root package name */
    public final e3 f391607e;

    /* renamed from: f, reason: collision with root package name */
    public String f391608f;

    /* renamed from: g, reason: collision with root package name */
    public List f391609g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        i2 i2VarA = h3.a(l.f391614a);
        this.f391606d = i2VarA;
        this.f391607e = kotlinx.coroutines.flow.l.b(i2VarA);
    }

    public final void B3(i intent) {
        o.g(intent, "intent");
        m2.j("MVI_Model", "dispatchIntent() called with: intent = " + intent, null);
        if (intent instanceof h) {
            if (this.f391609g != null) {
                a83 a83Var = new a83();
                a83Var.f394523d = this.f391608f;
                a83Var.b().j().I(getActivity()).K(new e(this));
                return;
            }
            return;
        }
        if (intent instanceof g) {
            AppCompatActivity activity = getActivity();
            o.g(activity, "activity");
            e7 e7Var = (e7) z.f207384a.a(activity).a(e7.class);
            c cVar = new c(this);
            e7Var.getClass();
            List list = ((g) intent).f391610a;
            if (x8.L0(list)) {
                return;
            }
            e7Var.f435516f = cVar;
            m2.j("MicroMsg.DeleteContactUIC", "deleteContact() called with: userNameList = " + list, null);
            AppCompatActivity activity2 = e7Var.getActivity();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(activity2);
            b4Var.f198353c = e7Var.getString(R.string.oae);
            b4Var.f198357g = 2;
            b4Var.f198355e = true;
            e7Var.f435514d = b4Var.c();
            j1.n().f345592b.g(new j0(list, 1, 2, e7Var.f435515e));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("INTENT_KEY_LAST_CGI_CONTEXT");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f391608f = stringExtra;
    }
}
