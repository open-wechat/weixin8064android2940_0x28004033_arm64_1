package rf1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes14.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f344896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(0);
        this.f344896d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f344896d.a();
        o.d(viewA);
        return (WeImageView) viewA.findViewById(R.id.gxz);
    }
}
