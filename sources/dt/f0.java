package dt;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.ad;

/* loaded from: classes7.dex */
public final class f0 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        String string = containerView.getContext().getString(R.string.o3v);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        TextView textView = (TextView) containerView.findViewById(R.id.tr9);
        if (textView == null) {
            return;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = containerView.getContext();
        float textSize = textView.getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize));
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ad.b(containerView.getContext()).inflate(R.layout.eab, (ViewGroup) containerView, true);
    }
}
