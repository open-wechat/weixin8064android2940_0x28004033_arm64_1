package dj3;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f211934d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.d9z);
        o.f(viewFindViewById, "findViewById(...)");
        this.f211934d = viewFindViewById;
    }
}
