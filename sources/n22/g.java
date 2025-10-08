package n22;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.ki;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class g implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ki f308278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f308279e;

    public g(ki kiVar, AppCompatActivity appCompatActivity) {
        this.f308278d = kiVar;
        this.f308279e = appCompatActivity;
    }

    @Override // w65.d
    public void a(float f16) {
        m2.j("MicroMsg.FinderFlutterPOIActivity", "halfScreen Translation", null);
    }

    @Override // w65.d
    public void b() {
        this.f308278d.F3(this);
        this.f308279e.finish();
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        m2.j("MicroMsg.FinderFlutterPOIActivity", "halfScreen Open", null);
    }
}
