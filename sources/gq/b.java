package gq;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class b extends r0 {

    /* renamed from: f */
    public final View f255176f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View itemView, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.b6o);
        this.f255176f = viewFindViewById;
        itemView.setOnClickListener(null);
        viewFindViewById.setOnClickListener(new a(this));
        viewFindViewById.setContentDescription(viewFindViewById.getContext().getString(R.string.aqo));
    }
}
