package te2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class d3 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f363894d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f363895e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f363894d = (ImageView) itemView.findViewById(R.id.q6q);
        this.f363895e = (TextView) itemView.findViewById(R.id.q6a);
    }
}
