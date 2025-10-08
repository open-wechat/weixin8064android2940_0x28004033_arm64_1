package tb4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class m0 extends q0 {

    /* renamed from: d */
    public final ImageView f363188d;

    /* renamed from: e */
    public final TextView f363189e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.hie);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f363188d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.hif);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f363189e = (TextView) viewFindViewById2;
    }

    @Override // tb4.q0
    public void h(jb4.e item) {
        kotlin.jvm.internal.o.g(item, "item");
        jb4.b bVar = item instanceof jb4.b ? (jb4.b) item : null;
        if (bVar != null) {
            fj0.a aVar = fj0.e.f229622b;
            String assertPath = bVar.f279040b.f279039b;
            aVar.getClass();
            kotlin.jvm.internal.o.g(assertPath, "assertPath");
            new gj0.b(new sj0.a(assertPath, sj0.b.ASSET_DATA), aVar.f229620a).c(this.f363188d);
            this.f363189e.setText(String.valueOf(bVar.f279044f));
        }
    }
}
