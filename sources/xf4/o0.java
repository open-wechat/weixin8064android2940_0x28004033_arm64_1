package xf4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public final class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f423102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f423103e;

    public o0(TextView textView, s0 s0Var) {
        this.f423102d = textView;
        this.f423103e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f423102d;
        textView.setSelected(true);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setTextColor(this.f423103e.f423155d.getResources().getColor(R.color.FG_0));
    }
}
