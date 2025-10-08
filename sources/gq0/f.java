package gq0;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptionView f255307d;

    public f(CaptionView captionView) {
        this.f255307d = captionView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = CaptionView.f65237s;
        CaptionView captionView = this.f255307d;
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(captionView.getContext());
        f0Var.d(R.string.m_d);
        f0Var.f(R.string.m_c);
        int color = js4.m.a(captionView.getContext()).getColor(R.color.acu, null);
        com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
        aVar.W = color;
        aVar.E = new i(captionView);
        f0Var.e(R.string.apj);
        f0Var.h();
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/subviews/CaptionView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
