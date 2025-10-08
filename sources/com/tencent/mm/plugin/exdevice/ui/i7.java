package com.tencent.mm.plugin.exdevice.ui;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class i7 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SportHistoryUI f93974a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f93975b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeImageView f93976c;

    public i7(SportHistoryUI sportHistoryUI, TextView textView, WeImageView weImageView) {
        this.f93974a = sportHistoryUI;
        this.f93975b = textView;
        this.f93976c = weImageView;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(h21.b5 b5Var) {
        AppCompatActivity context = this.f93974a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s65.a1.f(new ew1.f(this.f93975b, b5Var != null ? is4.a.d(context, R.color.Link_100) : is4.a.d(context, R.color.FG_2), this.f93976c));
    }
}
