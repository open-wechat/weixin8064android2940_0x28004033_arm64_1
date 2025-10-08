package jg3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f279827d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f279828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.ana);
        o.f(viewFindViewById, "findViewById(...)");
        this.f279827d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.ank);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f279828e = (TextView) viewFindViewById2;
    }
}
