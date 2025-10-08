package com.tencent.mm.plugin.exdevice.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f93922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h21.b5 f93923e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f93924f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SportHistoryUI f93925g;

    public g7(TextView textView, h21.b5 b5Var, WeImageView weImageView, SportHistoryUI sportHistoryUI) {
        this.f93922d = textView;
        this.f93923e = b5Var;
        this.f93924f = weImageView;
        this.f93925g = sportHistoryUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h21.b5 b5Var = this.f93923e;
        TextView textView = this.f93922d;
        if (textView != null) {
            textView.setText(b5Var.field_nickname);
        }
        WeImageView weImageView = this.f93924f;
        if (weImageView != null) {
            weImageView.setIconColor(this.f93925g.getContext().getResources().getColor(R.color.a9e));
        }
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417282c = true;
        vu0.a.b().h(b5Var.field_smallHeadURL, weImageView, fVar.a());
    }
}
