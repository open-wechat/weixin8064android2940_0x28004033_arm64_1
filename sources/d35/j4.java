package d35;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes.dex */
public class j4 extends rb3.b {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f207893d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f207894e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f207895f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f207896g;

    /* renamed from: h, reason: collision with root package name */
    public MvvmList f207897h;

    /* renamed from: i, reason: collision with root package name */
    public pb3.t0 f207898i;

    /* renamed from: m, reason: collision with root package name */
    public View f207899m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f207900n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f207901o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207893d = oh5.h.a(new i4(this));
        this.f207894e = oh5.h.a(new f4(activity));
        this.f207895f = oh5.h.a(new g4(this));
        this.f207896g = oh5.h.a(new h4(activity));
        this.f207901o = oh5.h.a(new e4(this));
    }

    public final hl.i1 J3() {
        return (hl.i1) ((oh5.n) this.f207893d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f stateCenter;
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.l3(getActivity(), w3.f207997d);
        }
        BaseMvvmActivity baseMvvmActivityC3 = C3();
        if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
            return;
        }
        stateCenter.r(getActivity(), new c4(this));
    }
}
