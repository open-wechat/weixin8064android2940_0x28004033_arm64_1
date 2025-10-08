package ck2;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.y70;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.jvm.internal.o;
import qd2.m0;
import sf2.j5;
import sf2.q2;
import x90.x;
import xj2.l1;
import zd2.c6;
import zd2.v0;

/* loaded from: classes3.dex */
public final class c extends l1 {

    /* renamed from: d */
    public final String f24586d;

    /* renamed from: e */
    public y70 f24587e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity context) {
        super(context);
        o.g(context, "context");
        this.f24586d = "FinderLiveShoppingReplayDecorateUIC";
    }

    public void e(boolean z16, boolean z17) {
        ((v0) c(v0.class)).l6(2);
        b32.g gVar = b32.h.f11556a;
        FinderObject finderObject = ((v0) c(v0.class)).f444180m;
        s1 s1VarB = gVar.b(finderObject != null ? finderObject.getUsername() : null);
        k0 k0Var = this.f424186c;
        TextView textView = k0Var != null ? (TextView) k0Var.findViewById(R.id.kbb) : null;
        if (s1VarB != null && textView != null) {
            x xVar = (x) n0.c(x.class);
            String strJ0 = s1VarB.J0();
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(a0.j(this.f424185b, strJ0, textSize));
        }
        j5 j5Var = ((c6) c(c6.class)).f443668w;
        if (j5Var instanceof m0 ? true : j5Var instanceof qd2.k0) {
            y70 y70Var = this.f24587e;
            if (y70Var != null) {
                y70Var.K0(0);
            }
            j5 j5Var2 = ((c6) c(c6.class)).f443668w;
            if (j5Var2 != null) {
                y70 y70Var2 = this.f24587e;
                if (y70Var2 != null) {
                    q2 q2Var = new q2();
                    q2Var.f355533a = false;
                    y70Var2.w1().setShoppingUIConfig(q2Var);
                }
                y70 y70Var3 = this.f24587e;
                if (y70Var3 != null) {
                    y70Var3.j(j5Var2);
                }
            }
        } else if (j5Var instanceof qd2.k0) {
            k0 k0Var2 = this.f424186c;
            if (k0Var2 != null) {
                aj0.c.e(k0Var2, aj0.b.f3755f2, null, 2, null);
            }
            y70 y70Var4 = this.f24587e;
            if (y70Var4 != null) {
                y70Var4.K0(0);
            }
        } else {
            y70 y70Var5 = this.f24587e;
            if (y70Var5 != null) {
                y70Var5.K0(8);
            }
        }
        k0 k0Var3 = this.f424186c;
        if (k0Var3 != null) {
            k0Var3.fillBlurBg(((v0) c(v0.class)).f444185n, true);
        }
    }

    public void f(k0 baseRouter) {
        o.g(baseRouter, "baseRouter");
        tb2.e buContext = baseRouter.getBuContext();
        o.g(buContext, "<set-?>");
        this.f389186a = buContext;
        this.f424186c = baseRouter;
        ViewGroup viewGroup = (ViewGroup) baseRouter.findViewById(R.id.oc0);
        if (viewGroup != null) {
            viewGroup.post(new a(viewGroup));
            viewGroup.setOnClickListener(new b(this, baseRouter));
        }
        ViewGroup viewGroup2 = (ViewGroup) baseRouter.findViewById(R.id.b1o);
        if (viewGroup2 != null) {
            this.f24587e = new y70(new FrameLayout(this.f424185b), viewGroup2, baseRouter, null, null);
        }
    }
}
