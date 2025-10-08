package g24;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class m extends l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, View itemView) {
        super(qVar, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }

    @Override // g24.l
    public View h() {
        View viewFindViewById = this.itemView.findViewById(R.id.nkf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    @Override // g24.l
    public void i(int i16, x14.a comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        super.i(i16, comment);
        if (comment.f419403g) {
            ah0.v.c(this.f235265e);
        }
    }
}
