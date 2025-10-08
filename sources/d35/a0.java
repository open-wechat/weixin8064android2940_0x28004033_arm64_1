package d35;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class a0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f207805d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.storage.e2 f207806e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f207807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207805d = "";
        this.f207807f = oh5.h.a(new z(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public boolean onClickDialogSpaceOnHalfScreenMode() {
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        getIntent().getStringExtra("msgQuoteName");
        String stringExtra = getIntent().getStringExtra("chatroomName");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f207805d = stringExtra;
        this.f207806e = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(this.f207805d);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.r(getActivity(), new x(this, h0Var));
        }
        BaseMvvmActivity baseMvvmActivityC32 = C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.l3(getActivity(), new y(this));
    }
}
