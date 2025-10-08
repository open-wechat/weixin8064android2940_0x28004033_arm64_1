package wk2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f393123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(View view) {
        super(0);
        this.f393123d = view;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f393123d.findViewById(R.id.rra);
        TextView textView = (TextView) viewFindViewById;
        textView.setTextSize(1, 12.0f);
        sj.a(textView);
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        return (TextView) viewFindViewById;
    }
}
