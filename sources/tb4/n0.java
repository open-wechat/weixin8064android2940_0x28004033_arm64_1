package tb4;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class n0 extends q0 {

    /* renamed from: d */
    public final ImageView f363215d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.hie);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f363215d = (ImageView) viewFindViewById;
    }

    @Override // tb4.q0
    public void h(jb4.e item) {
        kotlin.jvm.internal.o.g(item, "item");
        jb4.d dVar = item instanceof jb4.d ? (jb4.d) item : null;
        if (dVar != null) {
            fj0.a aVar = fj0.e.f229622b;
            String assertPath = dVar.f279047b.f279039b;
            aVar.getClass();
            kotlin.jvm.internal.o.g(assertPath, "assertPath");
            new gj0.b(new sj0.a(assertPath, sj0.b.ASSET_DATA), aVar.f229620a).c(this.f363215d);
        }
    }
}
