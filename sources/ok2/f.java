package ok2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.q;
import oh5.n;

/* loaded from: classes2.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f320341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f320341d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) ((View) ((n) this.f320341d.f320344w).getValue()).findViewById(R.id.cut);
    }
}
