package g24;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class p extends l {

    /* renamed from: m */
    public final TextView f235272m;

    /* renamed from: n */
    public final /* synthetic */ q f235273n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, View itemView) {
        super(qVar, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f235273n = qVar;
        View viewFindViewById = itemView.findViewById(R.id.nl5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f235272m = (TextView) viewFindViewById;
    }

    @Override // g24.l
    public View h() {
        View viewFindViewById = this.itemView.findViewById(R.id.nkm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // g24.l
    public void i(int i16, x14.a comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        super.i(i16, comment);
        boolean z16 = comment.f419403g;
        if (z16) {
            ah0.v.c(this.f235265e);
        }
        q qVar = this.f235273n;
        TextView textView = this.f235272m;
        if (z16) {
            textView.setVisibility(8);
        } else {
            boolean zD0 = x8.D0(v14.w.f377876t.e(), comment.f419397a);
            textView.setVisibility(0);
            if (zD0) {
                textView.setOnClickListener(new o(qVar, comment));
                textView.setText(this.itemView.getContext().getResources().getString(R.string.jlp));
                textView.setTextColor(-1);
                ah0.v.c(textView);
            } else {
                textView.setVisibility(8);
            }
        }
        this.itemView.setOnClickListener(new n(qVar, comment));
    }
}
