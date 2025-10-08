package dw1;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import h21.b5;

/* loaded from: classes3.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f216834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b5 f216835e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f216836f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f216837g;

    public t(TextView textView, b5 b5Var, WeImageView weImageView, a0 a0Var) {
        this.f216834d = textView;
        this.f216835e = b5Var;
        this.f216836f = weImageView;
        this.f216837g = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        b5 b5Var = this.f216835e;
        this.f216834d.setText(b5Var.field_nickname);
        int color = this.f216837g.getContext().getResources().getColor(R.color.a9e);
        WeImageView weImageView = this.f216836f;
        weImageView.setIconColor(color);
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417282c = true;
        vu0.a.b().h(b5Var.field_smallHeadURL, weImageView, fVar.a());
    }
}
