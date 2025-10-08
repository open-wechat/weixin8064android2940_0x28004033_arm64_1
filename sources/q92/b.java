package q92;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import wq4.th1;

/* loaded from: classes3.dex */
public interface b {
    View a();

    void b(boolean z16);

    void f(l92.a aVar);

    void g(String str);

    void h();

    void i(String str, boolean z16);

    View j();

    View k();

    default View l() {
        return null;
    }

    default View m() {
        return null;
    }

    void n(boolean z16, boolean z17);

    ImageView o();

    void p(int i16, String str);

    void q();

    View r();

    void s(th1 th1Var);

    void statusChange(aj0.b bVar, Bundle bundle);

    void t(String str, boolean z16);

    ArrayList u();

    View v();

    void w(LinkedHashMap linkedHashMap, l92.b bVar);

    void x(String str);
}
