package wd1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes8.dex */
public final class k1 extends p1 {

    /* renamed from: g, reason: collision with root package name */
    public final TextView f390680g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f390681h;

    /* JADX WARN: Illegal instructions before constructor call */
    public k1(ViewGroup parent, List items, r1 itemAdapter) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(items, "items");
        kotlin.jvm.internal.o.g(itemAdapter, "itemAdapter");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.e_, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate, items, itemAdapter);
        View viewFindViewById = this.f390724d.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f390680g = (TextView) viewFindViewById;
        View viewFindViewById2 = this.f390724d.findViewById(R.id.mkg);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f390681h = (ImageView) viewFindViewById2;
    }

    @Override // wd1.p1
    public void h(h1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f390680g.setText(item.f390662b);
    }

    @Override // wd1.p1
    public void j(boolean z16) {
        TextView textView = this.f390680g;
        ImageView imageView = this.f390681h;
        if (z16) {
            textView.setContentDescription(textView.getText());
            imageView.setVisibility(0);
            imageView.setContentDescription(imageView.getContext().getString(R.string.f46274r5));
        } else {
            textView.setContentDescription(((Object) textView.getText()) + ' ' + imageView.getContext().getString(R.string.f46276r7));
            imageView.setVisibility(4);
        }
    }
}
