package qi1;

import android.content.Context;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.s1;

/* loaded from: classes8.dex */
public class k implements s1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nq3.b f337264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f337265b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f337266c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f337267d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f337268e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m90.f f337269f;

    public k(nq3.b bVar, Context context, boolean z16, int i16, String str, r1 r1Var, m90.f fVar) {
        this.f337264a = bVar;
        this.f337265b = context;
        this.f337266c = z16;
        this.f337267d = str;
        this.f337268e = r1Var;
        this.f337269f = fVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.s1
    public void a(boolean z16, String str, boolean z17) {
        boolean z18 = this.f337266c;
        String str2 = this.f337267d;
        if (z16) {
            this.f337264a.c(this.f337265b);
            if (z18) {
                g0.INSTANCE.c(15783, 2, 0, str2);
            }
        } else {
            d.b(this.f337268e, 2, str2, z18);
        }
        this.f337269f.a(z17, str2, 2);
    }
}
