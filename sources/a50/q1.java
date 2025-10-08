package a50;

import android.view.View;
import java.lang.ref.WeakReference;
import xp4.l3;

/* loaded from: classes7.dex */
public class q1 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f1173e;

    /* renamed from: f */
    public final /* synthetic */ String f1174f;

    /* renamed from: g */
    public final /* synthetic */ String f1175g;

    /* renamed from: h */
    public final /* synthetic */ long f1176h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, int i16, l3 l3Var, WeakReference weakReference, String str, String str2, long j16) {
        super(i16, l3Var);
        this.f1173e = weakReference;
        this.f1174f = str;
        this.f1175g = str2;
        this.f1176h = j16;
    }

    @Override // p53.a
    public void a(View view) {
        try {
            if (this.f1173e.get() != null) {
                ph0.g gVar = new ph0.g();
                gVar.f327125a = 2;
                gVar.f327126b = this.f1174f;
                gVar.f327130f = this.f1175g;
                gVar.f327127c = this.f1176h;
                gVar.f327131g = 1;
                gVar.a();
            }
        } catch (Throwable unused) {
        }
    }
}
