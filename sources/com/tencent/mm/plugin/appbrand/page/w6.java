package com.tencent.mm.plugin.appbrand.page;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import java.util.Map;

/* loaded from: classes8.dex */
public interface w6 extends db1.d {
    void A(View view);

    void D(nb1.g gVar);

    boolean b();

    View c(LayoutInflater layoutInflater);

    boolean f();

    ba getCustomViewContainer();

    cb j();

    boolean k(String str, qd qdVar);

    void l();

    void n();

    void o();

    default void q(rd1.b bVar) {
    }

    RelativeLayout.LayoutParams r(View view, View view2);

    Object s(Class cls);

    boolean u();

    void w(Map map, qd qdVar);

    void x();

    void z();
}
