package co2;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class f extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f25570d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(0);
        this.f25570d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f25570d.a();
        o.d(viewA);
        return viewA.findViewById(R.id.f41689gy1);
    }
}
