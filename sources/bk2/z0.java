package bk2;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f16820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(ViewGroup viewGroup) {
        super(0);
        this.f16820d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f16820d.findViewById(R.id.cjv);
        oj.o0(textView.getPaint(), 0.8f);
        return textView;
    }
}
