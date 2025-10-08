package tc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class v0 extends y0 {

    /* renamed from: d, reason: collision with root package name */
    public final Button f363572d;

    /* JADX WARN: Illegal instructions before constructor call */
    public v0(ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44201hb, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate, null);
        this.f363572d = (Button) this.itemView.findViewById(R.id.f42235jb3);
    }
}
