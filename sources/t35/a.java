package t35;

import android.view.MenuItem;
import android.view.View;
import bv4.n0;
import tw4.r4;

/* loaded from: classes3.dex */
public final class a implements r4 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f360646a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f360647b;

    public a(View view) {
        this.f360647b = view;
    }

    @Override // tw4.r4
    public void a(View view, int i16, MenuItem menuItem) {
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        if (menuItem.getItemId() == 0) {
            kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
            aVar.pe(view, "group_msg_set_top_bar_delete");
            aVar.ae(view, 40, 26356);
            aVar.se(view, this.f360647b);
            if (this.f360646a) {
                return;
            }
            this.f360646a = true;
            aVar.hc("view_exp", view, null, 26356);
        }
    }
}
