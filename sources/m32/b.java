package m32;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import kotlin.jvm.internal.o;
import l12.d;

/* loaded from: classes2.dex */
public final class b extends d {
    @Override // l12.d, l12.a
    public void g(Context context, FrameLayout headerLayout) {
        o.g(context, "context");
        o.g(headerLayout, "headerLayout");
        super.g(context, headerLayout);
        View view = this.f295092f;
        if (view == null) {
            o.o("header");
            throw null;
        }
        TextView textView = (TextView) view.findViewById(R.id.d4v);
        if (textView != null) {
            oj.n0(textView.getPaint());
        }
        View view2 = this.f295092f;
        if (view2 == null) {
            o.o("header");
            throw null;
        }
        View viewFindViewById = view2.findViewById(R.id.byz);
        if (viewFindViewById != null) {
            n().k(viewFindViewById);
            viewFindViewById.setOnClickListener(new a(this));
        }
    }

    @Override // l12.d
    public int o() {
        return R.layout.b5g;
    }
}
