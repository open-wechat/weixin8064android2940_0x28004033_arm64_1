package s44;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class o0 {

    /* renamed from: a */
    public final String f351846a;

    /* renamed from: b */
    public e64.j0 f351847b;

    public o0(String str) {
        this.f351846a = str;
    }

    public d1 a() {
        return null;
    }

    public boolean b(Context context) {
        return false;
    }

    public boolean c(Context context) {
        return d(context, null);
    }

    public abstract boolean d(Context context, Bundle bundle);

    public void e(e64.w wVar) {
    }

    public CharSequence f() {
        return "";
    }

    public String g() {
        return this.f351846a;
    }

    public String h() {
        return "";
    }

    public CharSequence i() {
        return "";
    }

    public abstract boolean j();

    public boolean k() {
        return true;
    }

    public boolean l() {
        return true;
    }

    public void m(String str, e64.j0 j0Var) {
        m2.j("TextStatusThreadIStatusCustomParts", "onAttach() called with: textStatusID = [" + str + "], jumpInfo = [" + j0Var + "]", null);
        this.f351847b = j0Var;
    }

    public abstract void n();

    public boolean o(FrameLayout frameLayout) {
        return false;
    }

    public boolean p(FrameLayout frameLayout) {
        return false;
    }

    public boolean q(FrameLayout frameLayout) {
        return false;
    }
}
