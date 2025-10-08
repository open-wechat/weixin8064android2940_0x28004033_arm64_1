package tb4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class d1 extends q0 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f363063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.hig);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f363063d = (TextView) viewFindViewById;
    }

    @Override // tb4.q0
    public void h(jb4.e item) {
        kotlin.jvm.internal.o.g(item, "item");
        jb4.f fVar = item instanceof jb4.f ? (jb4.f) item : null;
        if (fVar != null) {
            this.f363063d.setText(fVar.f279049b);
        }
    }
}
