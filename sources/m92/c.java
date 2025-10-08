package m92;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c extends a {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f303622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f303622d = (TextView) itemView.findViewById(R.id.f6j);
    }
}
