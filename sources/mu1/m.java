package mu1;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class m extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final o0 f307043d;

    /* renamed from: e, reason: collision with root package name */
    public n0 f307044e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(View itemView, o0 o0Var) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f307043d = o0Var;
        itemView.setOnClickListener(new l(this));
    }

    public void h(n0 item, List payloads) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        this.f307044e = item;
    }
}
