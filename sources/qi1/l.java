package qi1;

import android.content.Context;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.s1;

/* loaded from: classes8.dex */
public class l implements s1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f337270a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f337271b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m90.e f337272c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f337273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f337274e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m90.f f337275f;

    public l(Context context, int i16, String str, m90.e eVar, r1 r1Var, boolean z16, m90.f fVar) {
        this.f337270a = context;
        this.f337271b = str;
        this.f337272c = eVar;
        this.f337273d = r1Var;
        this.f337274e = z16;
        this.f337275f = fVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.s1
    public void a(boolean z16, String str, boolean z17) {
        String str2 = this.f337271b;
        if (z16) {
            d.a(this.f337270a, false, 4, str2, this.f337272c);
        } else {
            d.b(this.f337273d, 4, str2, this.f337274e);
        }
        this.f337275f.a(z17, str2, 4);
    }
}
