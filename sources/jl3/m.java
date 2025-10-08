package jl3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoNineFragment;

/* loaded from: classes7.dex */
public final class m extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f280908d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(DemoNineFragment demoNineFragment, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.oko);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f280908d = (TextView) viewFindViewById;
    }
}
