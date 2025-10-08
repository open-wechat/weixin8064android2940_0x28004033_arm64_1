package sz2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c2 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f359839d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f359840e;

    /* renamed from: f, reason: collision with root package name */
    public String f359841f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f359839d = oh5.h.a(new b2(this));
        this.f359840e = oh5.h.a(new z1(this));
        this.f359841f = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        super.onActivityResult(i16, i17, intent);
        oh5.g gVar = this.f359839d;
        if (i17 == -1 && i16 == 1 && intent != null && (stringExtra = intent.getStringExtra("Contact_User")) != null) {
            WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) gVar).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA != null) {
                mvvmListA.r(s25.j.G.a(stringExtra, s25.j.V, 0));
            }
        }
        ArrayList arrayListO2 = kz2.r.aa().o2((String) ((oh5.n) this.f359840e).getValue());
        if (x8.L0(arrayListO2) || arrayListO2.contains(this.f359841f)) {
            return;
        }
        WxRecyclerView wxRecyclerViewK2 = ((hl.i1) ((oh5.n) gVar).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
        MvvmList mvvmListA2 = pb3.u0.a(wxRecyclerViewK2);
        if (mvvmListA2 != null) {
            mvvmListA2.r(s25.j.G.a(this.f359841f, s25.j.V, 0));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new a2(this));
    }
}
