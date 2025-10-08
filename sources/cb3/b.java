package cb3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class b extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f21762d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f21762d = (TextView) itemView.findViewById(R.id.j7m);
        itemView.setOnClickListener(new a(dVar, this));
    }
}
