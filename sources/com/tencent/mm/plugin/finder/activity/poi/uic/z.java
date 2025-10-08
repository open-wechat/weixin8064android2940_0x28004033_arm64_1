package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.content.res.Resources;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f96310d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f96311e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f96312f;

    public z(TextView textView, u0 u0Var, TextView textView2) {
        this.f96310d = textView;
        this.f96311e = u0Var;
        this.f96312f = textView2;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() throws Resources.NotFoundException {
        u0 u0Var = this.f96311e;
        this.f96310d.setBackgroundColor(u0Var.getContext().getResources().getColor(R.color.a9e));
        this.f96312f.setBackgroundColor(u0Var.getContext().getResources().getColor(R.color.a9e));
    }
}
