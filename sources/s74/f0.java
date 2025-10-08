package s74;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class f0 implements qa0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f353586a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f353587b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f353588c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qa0.x f353589d;

    public f0(View view, String str, m0 m0Var, qa0.x xVar) {
        this.f353586a = view;
        this.f353587b = str;
        this.f353588c = m0Var;
        this.f353589d = xVar;
    }

    @Override // qa0.x
    public void a(qa0.z zVar) {
        View view = this.f353586a;
        boolean zB = kotlin.jvm.internal.o.b(view != null ? view.getTag(R.id.o9n) : null, this.f353587b);
        qa0.x xVar = this.f353589d;
        if (!zB) {
            if (xVar != null) {
                xVar.a(null);
            }
        } else {
            m0 m0Var = this.f353588c;
            m0Var.getClass();
            ah0.v.V(new k0(zVar, view, m0Var));
            if (xVar != null) {
                xVar.a(zVar);
            }
        }
    }
}
