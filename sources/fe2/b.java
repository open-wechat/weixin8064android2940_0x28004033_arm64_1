package fe2;

import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.uc0;
import wq4.al2;

/* loaded from: classes3.dex */
public final class b extends w62.f {

    /* renamed from: f, reason: collision with root package name */
    public uc0 f228027f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f228028g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // w62.f
    public void i(td2.c baseRouter, al2 al2Var) {
        kotlin.jvm.internal.o.g(baseRouter, "baseRouter");
        super.i(baseRouter, al2Var);
        td2.c cVar = this.f389183c;
        if (cVar != null && this.f228027f == null) {
            this.f228027f = new uc0((ViewGroup) e(R.id.fot, cVar), cVar, al2Var);
        }
        uc0 uc0Var = this.f228027f;
        if (uc0Var != null) {
            uc0Var.K0(8);
        }
    }
}
