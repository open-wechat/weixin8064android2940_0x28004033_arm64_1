package p62;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class n2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f324983d;

    /* renamed from: e, reason: collision with root package name */
    public final ProgressBar f324984e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(b3 b3Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f324983d = (TextView) itemView.findViewById(R.id.bdc);
        this.f324984e = (ProgressBar) itemView.findViewById(R.id.bdb);
    }
}
