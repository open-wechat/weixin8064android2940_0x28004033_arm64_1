package jg3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.happybubble.LabelsView;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f279824d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f279825e;

    /* renamed from: f, reason: collision with root package name */
    public final LabelsView f279826f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.ana);
        o.f(viewFindViewById, "findViewById(...)");
        this.f279824d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.ank);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f279825e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.anu);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f279826f = (LabelsView) viewFindViewById3;
    }
}
