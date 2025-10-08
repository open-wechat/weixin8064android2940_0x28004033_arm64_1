package ap2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x extends h3 {

    /* renamed from: d */
    public final TextView f8580d;

    /* renamed from: e */
    public final TextView f8581e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f8580d = (TextView) itemView.findViewById(R.id.p9a);
        this.f8581e = (TextView) itemView.findViewById(R.id.p9s);
    }
}
