package iq4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class j extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f272040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.hjn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f272040d = (TextView) viewFindViewById;
    }
}
