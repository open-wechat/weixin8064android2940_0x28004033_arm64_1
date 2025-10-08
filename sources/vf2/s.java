package vf2;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;

/* loaded from: classes9.dex */
public final class s implements ea.c {

    /* renamed from: d */
    public final /* synthetic */ m0 f381375d;

    public s(m0 m0Var) {
        this.f381375d = m0Var;
    }

    @Override // ea.c
    public void W1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
    }

    @Override // ea.c
    public void j1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof q) {
            q qVar = (q) obj;
            TextView textView = qVar.f381368c;
            if (textView != null) {
                View view = qVar.f381366a.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.a0c));
            }
            qVar.a(true);
            m0 m0Var = this.f381375d;
            AppCompatActivity activity = m0Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            NearbyHomeUIC nearbyHomeUIC = (NearbyHomeUIC) d05.z.f207384a.a(activity).a(NearbyHomeUIC.class);
            int i16 = qVar.f381367b;
            nearbyHomeUIC.E3(i16);
            if (i16 != 1006) {
                switch (i16) {
                    case 1001:
                        m0.C3(m0Var, 1);
                        break;
                    case 1003:
                        m0.C3(m0Var, 3);
                        m0Var.D3();
                        break;
                }
            }
            m0.C3(m0Var, 2);
        }
    }

    @Override // ea.c
    public void m2(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof q) {
            q qVar = (q) obj;
            TextView textView = qVar.f381368c;
            if (textView != null) {
                View view = qVar.f381366a.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(R.color.jj));
            }
            qVar.a(false);
            if (qVar.f381367b == 1003) {
                this.f381375d.D3();
            }
        }
    }
}
