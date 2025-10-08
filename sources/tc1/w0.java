package tc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class w0 extends y0 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f363574d;

    /* JADX WARN: Illegal instructions before constructor call */
    public w0(ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44202hc, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate, null);
        this.f363574d = (TextView) this.itemView.findViewById(R.id.ky5);
    }
}
