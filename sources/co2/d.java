package co2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f25568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar) {
        super(0);
        this.f25568d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f25568d.a();
        o.d(viewA);
        return (WeImageView) viewA.findViewById(R.id.gxz);
    }
}
