package co2;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g f25569d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(0);
        this.f25569d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f25569d.a();
        o.d(viewA);
        return viewA.findViewById(R.id.gxy);
    }
}
