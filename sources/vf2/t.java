package vf2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f381377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f381378e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f381379f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(m0 m0Var, String str, String str2) {
        super(0);
        this.f381377d = m0Var;
        this.f381378e = str;
        this.f381379f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f381377d;
        m0Var.getClass();
        String title = this.f381378e;
        kotlin.jvm.internal.o.g(title, "title");
        m2.j("NearbyActionBarUIC", "setNearbyVideoTabTitle title:".concat(title), null);
        View viewFindViewById = m0Var.getActivity().findViewById(R.id.f43395nv3);
        if (viewFindViewById != null) {
            viewFindViewById.post(new j0(title, m0Var, viewFindViewById));
        }
        StringBuilder sb6 = new StringBuilder("setNearbyLiveTabTitle title:");
        String str = this.f381379f;
        sb6.append(str);
        m2.j("NearbyActionBarUIC", sb6.toString(), null);
        ah0.v.V(new i0(str, m0Var));
        return oh5.f0.f319900a;
    }
}
