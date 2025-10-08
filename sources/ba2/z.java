package ba2;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: a */
    public final View f13892a;

    /* renamed from: b */
    public final TextView f13893b;

    /* renamed from: c */
    public final ImageView f13894c;

    /* renamed from: d */
    public final TextView f13895d;

    /* renamed from: e */
    public final TextView f13896e;

    /* renamed from: f */
    public qa2.k f13897f;

    /* renamed from: g */
    public xd2.p f13898g;

    /* renamed from: h */
    public final ViewGroup f13899h;

    /* renamed from: i */
    public final WeImageView f13900i;

    /* renamed from: j */
    public final TextView f13901j;

    /* renamed from: k */
    public boolean f13902k;

    public z(c0 c0Var, View root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f13892a = root;
        View viewFindViewById = root.findViewById(R.id.kw4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13893b = (TextView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.nzc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f13894c = (ImageView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.nze);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f13895d = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.nzf);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f13896e = textView;
        this.f13897f = qa2.k.f334070d;
        View viewFindViewById5 = root.findViewById(R.id.bx);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById5;
        this.f13899h = viewGroup;
        View viewFindViewById6 = root.findViewById(R.id.bo);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f13900i = (WeImageView) viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.c0);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f13901j = (TextView) viewFindViewById7;
        this.f13902k = true;
        viewGroup.setVisibility(8);
        textView.setOnClickListener(new x(this, c0Var));
    }

    public final void a(qa2.k teamType) {
        kotlin.jvm.internal.o.g(teamType, "teamType");
        this.f13897f = teamType;
        int i16 = y.f13890a[teamType.ordinal()];
        TextView textView = this.f13901j;
        WeImageView weImageView = this.f13900i;
        TextView textView2 = this.f13893b;
        View view = this.f13892a;
        if (i16 == 1) {
            textView2.setText(view.getContext().getResources().getString(R.string.eg8));
            textView2.setTextColor(view.getContext().getResources().getColor(R.color.px));
            weImageView.setIconColor(view.getContext().getResources().getColor(R.color.px));
            textView.setTextColor(view.getContext().getResources().getColor(R.color.px));
            return;
        }
        textView2.setText(view.getContext().getResources().getString(R.string.eg7));
        textView2.setTextColor(Color.parseColor("#6467F0"));
        weImageView.setIconColor(Color.parseColor("#6467F0"));
        textView.setTextColor(Color.parseColor("#6467F0"));
    }

    public final void b(boolean z16) {
        this.f13902k = z16;
        TextView textView = this.f13896e;
        if (z16) {
            textView.setTextColor(Color.parseColor("#576B95"));
        } else {
            textView.setTextColor(Color.parseColor("#80576B95"));
        }
    }
}
