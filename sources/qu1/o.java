package qu1;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes10.dex */
public final class o extends g {

    /* renamed from: e, reason: collision with root package name */
    public final y f340214e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f340215f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f340216g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ViewGroup parent, y clickListener) {
        super(parent, R.layout.a6s);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(clickListener, "clickListener");
        this.f340214e = clickListener;
        this.f340215f = (ImageView) this.itemView.findViewById(R.id.f40793dc3);
        this.f340216g = (TextView) this.itemView.findViewById(R.id.f40794dc4);
        WeButton weButton = (WeButton) this.itemView.findViewById(R.id.f40792dc2);
        this.itemView.setOnClickListener(new m(this));
        weButton.setOnClickListener(new n(this));
    }

    @Override // qu1.g
    public void h(i item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f340201d = item;
        p pVar = (p) item;
        boolean zB = ru1.k.b(item.b());
        ImageView imageView = this.f340215f;
        if (zB) {
            imageView.setImageResource(R.drawable.icon_002_cover);
        } else {
            fj0.e eVar = fj0.e.f229621a;
            gj0.c cVarA = fj0.e.f229622b.a(pVar.a());
            ij0.f fVar = new ij0.f();
            fVar.f270468b = true;
            cVarA.f247284c = fVar.a();
            kotlin.jvm.internal.o.d(imageView);
            ((gj0.b) cVarA).c(imageView);
        }
        this.f340216g.setText(pVar.c());
    }
}
