package e94;

import android.view.View;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes14.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f219892d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(0);
        this.f219892d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        View viewA = this.f219892d.a();
        o.d(viewA);
        return viewA.findViewById(R.id.f41689gy1);
    }
}
