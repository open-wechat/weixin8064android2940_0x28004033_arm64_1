package gq;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;

/* loaded from: classes10.dex */
public final class c0 extends r0 {

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f255180f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(View itemView, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.f40001a50);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f255180f = (ImageView) viewFindViewById;
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        dq.z zVar = (dq.z) this.f255256e;
        if (zVar != null) {
            ImageView imageView = this.f255180f;
            int i16 = zVar.f215416b;
            if (i16 == 0) {
                imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.emoji_add_custom, imageView.getContext().getResources().getColor(R.color.f36094ui)));
                imageView.setContentDescription(imageView.getContext().getString(R.string.iyb));
            } else if (i16 == 1) {
                imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.emoji_add_capture, imageView.getContext().getResources().getColor(R.color.f36094ui)));
                imageView.setContentDescription(imageView.getContext().getString(R.string.aql));
            }
        }
    }
}
