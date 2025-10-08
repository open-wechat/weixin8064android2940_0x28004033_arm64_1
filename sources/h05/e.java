package h05;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class e extends s0 {

    /* renamed from: n */
    public final TextView f257287n;

    /* renamed from: o */
    public final TextView f257288o;

    /* renamed from: p */
    public final TextView f257289p;

    /* renamed from: q */
    public final ImageView f257290q;

    /* renamed from: r */
    public final TextView f257291r;

    /* renamed from: s */
    public final RelativeLayout f257292s;

    /* renamed from: t */
    public final RelativeLayout f257293t;

    /* renamed from: u */
    public final View f257294u;

    /* renamed from: v */
    public final ImageView f257295v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f257287n = (TextView) view.findViewById(R.id.cfx);
        TextView textView = (TextView) view.findViewById(R.id.kbq);
        this.f257288o = textView;
        this.f257289p = (TextView) view.findViewById(R.id.cut);
        this.f257290q = (ImageView) view.findViewById(R.id.a_4);
        this.f257291r = (TextView) view.findViewById(R.id.kjp);
        this.f257292s = (RelativeLayout) view.findViewById(R.id.cg5);
        this.f257293t = (RelativeLayout) view.findViewById(R.id.cfw);
        this.f257294u = view.findViewById(R.id.kbo);
        this.f257295v = (ImageView) view.findViewById(R.id.sj1);
        if (textView.getPaint() != null) {
            oj.o0(textView.getPaint(), 0.1f);
        }
    }
}
