package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.res.Resources;
import android.view.View;
import android.widget.PopupWindow;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class n0 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f96265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f96266e;

    public n0(View view, u0 u0Var) {
        this.f96265d = view;
        this.f96266e = u0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() throws Resources.NotFoundException {
        this.f96265d.setBackgroundColor(this.f96266e.getContext().getResources().getColor(R.color.a9e));
    }
}
