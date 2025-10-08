package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes3.dex */
public final class c3 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public di5.l f110525d;

    /* renamed from: e, reason: collision with root package name */
    public Button f110526e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f110527f;

    /* renamed from: g, reason: collision with root package name */
    public qp2.f f110528g;

    /* renamed from: h, reason: collision with root package name */
    public int f110529h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.e4 f110530i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110529h = 3;
        this.f110530i = new com.tencent.mm.sdk.platformtools.e4(new b3(this), true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        Button button = this.f110526e;
        if (button != null) {
            return button.performClick();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f110526e = (Button) getActivity().findViewById(R.id.etp);
        this.f110527f = (TextView) getActivity().findViewById(R.id.f41168ew3);
        ProgressBar progressBar = (ProgressBar) getActivity().findViewById(R.id.f7v);
        kotlin.jvm.internal.o.d(progressBar);
        qp2.f fVar = new qp2.f();
        fVar.f338743c = 1000L;
        qp2.r rVar = new qp2.r();
        rVar.f338766b = progressBar;
        fVar.f338742b = rVar;
        this.f110528g = fVar;
        Button button = this.f110526e;
        if (button != null) {
            button.setOnClickListener(new a3(this));
        }
        qp2.f fVar2 = this.f110528g;
        if (fVar2 != null) {
            fVar2.b();
        }
        TextView textView = this.f110527f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f110527f;
        if (textView2 != null) {
            textView2.setText(String.valueOf(this.f110529h));
        }
        this.f110530i.c(1000L, 1000L);
        qp2.f fVar3 = this.f110528g;
        if (fVar3 != null) {
            fVar3.b();
        }
    }
}
