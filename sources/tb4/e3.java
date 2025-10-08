package tb4;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f363090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.o1_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = itemView.findViewById(R.id.o0w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f363090d = itemView.findViewById(R.id.mkl);
    }
}
