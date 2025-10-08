package com.tencent.mm.plugin.exdevice.ui;

import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class h7 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SportHistoryUI f93951a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f93952b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeImageView f93953c;

    public h7(SportHistoryUI sportHistoryUI, TextView textView, WeImageView weImageView) {
        this.f93951a = sportHistoryUI;
        this.f93952b = textView;
        this.f93953c = weImageView;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(h21.b5 b5Var) {
        if (b5Var != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new g7(this.f93952b, b5Var, this.f93953c, this.f93951a));
        }
        AppCompatActivity context = this.f93951a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s65.a1.f(new ew1.f(this.f93952b, b5Var != null ? is4.a.d(context, R.color.Link_100) : is4.a.d(context, R.color.FG_2), null));
    }
}
