package g24;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class a extends h3 {

    /* renamed from: d */
    public final View f235225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.nlk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f235225d = viewFindViewById;
    }
}
