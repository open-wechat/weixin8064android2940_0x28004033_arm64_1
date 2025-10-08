package df4;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes6.dex */
public class v implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f211066a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ af4.n f211067b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f211068c;

    public v(y yVar, FragmentActivity fragmentActivity, af4.n nVar) {
        this.f211068c = yVar;
        this.f211066a = fragmentActivity;
        this.f211067b = nVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        af4.o oVar = this.f211067b.f2919d;
        if (oVar != null) {
            oVar.a(i16, i17, str);
        }
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        this.f211068c.a(this.f211066a, this.f211067b);
    }
}
