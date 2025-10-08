package com.tencent.mm.ui;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.f96;

/* loaded from: classes9.dex */
public class gg implements com.tencent.mm.plugin.newtips.model.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f195537d;

    /* renamed from: e, reason: collision with root package name */
    public final eg f195538e;

    /* renamed from: f, reason: collision with root package name */
    public View f195539f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f195540g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f195541h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f195542i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f195543m;

    /* renamed from: n, reason: collision with root package name */
    public View f195544n;

    public gg(Context context, eg egVar) {
        this.f195537d = context;
        this.f195538e = egVar;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public String getPath() {
        return this.f195538e.f195442b.f195491e;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public View h() {
        return this.f195539f;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean i(boolean z16) {
        if (z16) {
            View view = this.f195544n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        View view2 = this.f195544n;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/PlusSubMenuHelper$MenuItemView", "showRedPoint", "(Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean j(boolean z16) {
        return com.tencent.mm.plugin.newtips.model.i.l(z16, this);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean k(boolean z16, f96 f96Var) {
        if (!z16) {
            this.f195543m.setVisibility(8);
            return true;
        }
        this.f195543m.setVisibility(0);
        if (f96Var.f398894d > 99) {
            this.f195543m.setText("");
            this.f195543m.setBackgroundResource(R.raw.badge_count_more);
            return true;
        }
        this.f195543m.setText("" + f96Var.f398894d);
        this.f195543m.setBackgroundResource(com.tencent.mm.ui.tools.tb.b(this.f195537d, f96Var.f398894d));
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void l(boolean z16, com.tencent.mm.plugin.newtips.model.q qVar) {
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean m(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean n(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean o(boolean z16) {
        if (z16) {
            this.f195542i.setVisibility(0);
            return true;
        }
        this.f195542i.setVisibility(8);
        return true;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public void p(com.tencent.mm.plugin.newtips.model.q qVar, boolean z16) {
        com.tencent.mm.plugin.newtips.model.i.b(this, qVar, z16);
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean q(boolean z16, f96 f96Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.newtips.model.a
    public boolean r() {
        return false;
    }
}
