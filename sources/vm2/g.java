package vm2;

import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import sf2.w4;
import sf2.y4;
import sf2.z4;

/* loaded from: classes2.dex */
public final class g implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ m f384649a;

    /* renamed from: b */
    public final /* synthetic */ AppCompatActivity f384650b;

    public g(m mVar, AppCompatActivity appCompatActivity) {
        this.f384649a = mVar;
        this.f384650b = appCompatActivity;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        m mVar = this.f384649a;
        m2.j("Finder.FinderChooseProductWidget", "onReceiveValue value" + str, null);
        try {
            w4 w4Var = y4.f355686i;
            kotlin.jvm.internal.o.d(str);
            y4 y4VarA = w4Var.a(str, z4.f355705d);
            mVar.f384641f = y4VarA != null ? y4VarA.a(this.f384650b) : null;
            mVar.f384656h = y4VarA != null ? y4VarA.f355687a : null;
        } catch (Throwable th6) {
            m2.n("Finder.FinderChooseProductWidget", th6, "", new Object[0]);
            mVar.f384641f = null;
        }
        mVar.h(mVar.f384641f);
    }
}
