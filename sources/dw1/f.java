package dw1;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import h21.b5;

/* loaded from: classes7.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f216799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b5 f216800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f216801f;

    public f(b bVar, b5 b5Var, s sVar) {
        this.f216799d = bVar;
        this.f216800e = b5Var;
        this.f216801f = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f216799d;
        TextView textView = bVar.f216773d;
        b5 b5Var = this.f216800e;
        if (textView != null) {
            textView.setText(b5Var.field_nickname);
        }
        wu0.f fVar = new wu0.f();
        fVar.f417299t = true;
        fVar.f417282c = true;
        wu0.g gVarA = fVar.a();
        WeImageView weImageView = bVar.f216772c;
        if (weImageView != null) {
            weImageView.setIconColor(this.f216801f.getContext().getResources().getColor(R.color.a9e));
        }
        vu0.a.b().h(b5Var.field_smallHeadURL, bVar.f216772c, gVarA);
    }
}
