package f44;

import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;

/* loaded from: classes9.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f225876d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar) {
        super(0);
        this.f225876d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f225876d.getRoot().findViewById(R.id.ol0);
    }
}
