package aa2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import md2.n4;

/* loaded from: classes3.dex */
public final class p extends com.tencent.mm.plugin.finder.live.widget.d0 {
    public final di5.a H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, di5.a confirm) {
        super(context, false, null, 0.0f, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(confirm, "confirm");
        this.H = confirm;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        Button button = (Button) rootView.findViewById(R.id.hrn);
        kotlin.jvm.internal.o.d(button);
        sj.a(button);
        button.setOnClickListener(new o(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.drx;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View r(n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return LayoutInflater.from(this.f111497e).inflate(R.layout.drx, (ViewGroup) m(), false);
    }
}
