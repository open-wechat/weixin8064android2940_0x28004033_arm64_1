package jl3;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFiveFragment;

/* loaded from: classes9.dex */
public final class e extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f280897d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(DemoFiveFragment demoFiveFragment, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.h8d);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f280897d = (ImageView) viewFindViewById;
    }
}
