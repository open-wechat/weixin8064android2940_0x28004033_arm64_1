package wf4;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes10.dex */
public final class u1 extends o3 {
    public final View L;
    public final View M;
    public final View N;
    public final View P;
    public int Q;
    public t1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(Context context) {
        super(context, 0, 3);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = View.inflate(context, R.layout.ddw, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        oj.o0(textView.getPaint(), 0.8f);
        textView.setText(context.getString(R.string.lhj));
        ((WeImageView) viewInflate.findViewById(R.id.aa_)).setOnClickListener(new o1(this));
        r(viewInflate);
        View viewInflate2 = View.inflate(context, R.layout.f45602de0, null);
        View viewFindViewById = viewInflate2.findViewById(R.id.f41948py4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.L = viewFindViewById;
        View viewFindViewById2 = viewInflate2.findViewById(R.id.f41946py2);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.M = viewFindViewById2;
        View viewFindViewById3 = viewInflate2.findViewById(R.id.f41947py3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.N = viewFindViewById3;
        View viewFindViewById4 = viewInflate2.findViewById(R.id.f41945py1);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.P = viewFindViewById4;
        j(viewInflate2);
        viewFindViewById.setOnClickListener(new p1(this));
        viewFindViewById4.setOnClickListener(new q1(this));
        viewFindViewById2.setOnClickListener(new r1(this));
        viewFindViewById3.setOnClickListener(new s1(this));
    }

    public final void B(int i16) {
        this.Q = i16;
        View view = this.L;
        view.setSelected(false);
        View view2 = this.P;
        view2.setSelected(false);
        View view3 = this.M;
        view3.setSelected(false);
        View view4 = this.N;
        view4.setSelected(false);
        int i17 = this.Q;
        if (i17 == 101) {
            view2.setSelected(true);
            return;
        }
        if (i17 == 201) {
            view3.setSelected(true);
        } else if (i17 != 301) {
            view.setSelected(true);
        } else {
            view4.setSelected(true);
        }
    }
}
