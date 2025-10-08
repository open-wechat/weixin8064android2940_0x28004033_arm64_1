package qu1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;

/* loaded from: classes10.dex */
public abstract class g extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public i f340201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
    }

    public void h(i item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f340201d = item;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(i16, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate);
    }
}
