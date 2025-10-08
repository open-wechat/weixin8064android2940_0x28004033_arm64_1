package mg3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ProgressBar f304880d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f304881e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.kc8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f304880d = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.ilg);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f304881e = (ViewGroup) viewFindViewById2;
    }
}
