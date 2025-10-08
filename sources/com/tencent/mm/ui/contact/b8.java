package com.tencent.mm.ui.contact;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import java.util.List;

/* loaded from: classes7.dex */
public class b8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c8 f193686d;

    public b8(c8 c8Var) {
        this.f193686d = c8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c8 c8Var = this.f193686d;
        List list = c8Var.f193709d.f193778f;
        if (list == null || list.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMListHeaderView", "openimIdList is null", null);
            return;
        }
        c8Var.f193709d.f193778f.remove("wework");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMListHeaderView", "openim list size = %s", Integer.valueOf(c8Var.f193709d.f193778f.size()));
        f8 f8Var = c8Var.f193709d;
        if (f8Var.f193777e == null) {
            View.inflate(f8Var.getContext(), R.layout.c8r, c8Var.f193709d);
            f8 f8Var2 = c8Var.f193709d;
            f8Var2.f193777e = (LinearLayout) f8Var2.findViewById(R.id.cg7);
        }
        c8Var.f193709d.f193777e.removeAllViews();
        for (int i16 = 0; i16 < c8Var.f193709d.f193778f.size(); i16++) {
            i8 i8Var = new i8(c8Var.f193709d.getContext(), (String) c8Var.f193709d.f193778f.get(i16));
            c8Var.f193709d.f193777e.addView(i8Var);
            if (i16 == c8Var.f193709d.f193778f.size() - 1) {
                View viewFindViewById = i8Var.findViewById(R.id.dgy);
                int paddingLeft = viewFindViewById.getPaddingLeft();
                viewFindViewById.setBackground(lk.d(c8Var.f193709d.f193776d, R.attr.gp));
                viewFindViewById.findViewById(R.id.dh0).setBackground(null);
                viewFindViewById.setPadding(paddingLeft, 0, 0, 0);
            } else {
                i8Var.findViewById(R.id.dgy).setBackground(null);
                i8Var.findViewById(R.id.dgy).findViewById(R.id.dh0).setBackground(lk.d(c8Var.f193709d.f193776d, R.attr.gp));
            }
        }
        f8 f8Var3 = c8Var.f193709d;
        f8Var3.f193779g.a(f8Var3.f193778f.size());
    }
}
