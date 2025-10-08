package s72;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.dk;
import com.tencent.mm.plugin.finder.live.widget.xj;

/* loaded from: classes3.dex */
public final class a1 extends u42.c implements u42.h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // u42.c
    public void D3() {
    }

    public final void M3(CharSequence text, View targetView, long j16, di5.a onShow) {
        kotlinx.coroutines.x0 x0Var;
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(targetView, "targetView");
        kotlin.jvm.internal.o.g(onShow, "onShow");
        u42.g gVar = this.f369882d;
        c75.s0 s0Var = gVar.f369890i;
        Context context = s0Var != null ? s0Var.f20431e : null;
        if (context == null) {
            return;
        }
        dk dkVar = new dk(context);
        dkVar.f111596b.setText(text);
        dkVar.f111603i = context.getResources().getColor(R.color.aaz);
        dkVar.f111602h = Color.parseColor("#404040");
        dkVar.f111598d = targetView;
        dkVar.f111597c = j16;
        dkVar.f111604j = xj.f113635d;
        dkVar.f111605k = 130;
        dkVar.f111606l = 16;
        dkVar.setOutsideTouchable(true);
        dkVar.setFocusable(true);
        dkVar.setOnDismissListener(new y0(this));
        dkVar.f111600f = new z0(this, onShow);
        dkVar.b();
        dkVar.setTouchInterceptor(new x0(targetView));
        c75.s0 s0Var2 = gVar.f369890i;
        if (s0Var2 == null || (x0Var = s0Var2.f20430d) == null) {
            return;
        }
        dkVar.c(x0Var);
    }
}
