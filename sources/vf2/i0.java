package vf2;

import android.text.TextUtils;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes9.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f381329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f381330e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, m0 m0Var) {
        super(0);
        this.f381329d = str;
        this.f381330e = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        q qVar;
        ea.i iVarK;
        String str = this.f381329d;
        if (!TextUtils.isEmpty(str)) {
            TabLayout tabLayoutE3 = this.f381330e.E3();
            if (tabLayoutE3 == null || (iVarK = tabLayoutE3.k(1)) == null) {
                qVar = null;
            } else {
                Object obj = iVarK.f219935a;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.NearbyActionBarUIC.NearbyTab");
                qVar = (q) obj;
            }
            TextView textView = qVar != null ? qVar.f381368c : null;
            if (textView != null) {
                textView.setText(str);
            }
        }
        return oh5.f0.f319900a;
    }
}
