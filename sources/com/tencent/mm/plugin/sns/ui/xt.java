package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import com.tencent.mm.ui.base.MMOverScrollView;
import java.util.List;

/* loaded from: classes4.dex */
public interface xt {
    void a();

    void b(pw3.p0 p0Var);

    void c(int i16, int i17);

    void d(AbsListView absListView, int i16);

    void e(boolean z16);

    void f(boolean z16, int i16, List list, List list2);

    void g();

    View getActionBar();

    View getMaskView();

    int getType();

    void h();

    ListView i();

    MMOverScrollView j();

    View k();

    void onPostEnd(int i16, boolean z16);
}
