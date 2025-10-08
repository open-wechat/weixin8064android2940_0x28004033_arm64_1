package ea2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import tw4.u7;
import wq4.th1;
import zd2.d4;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f220005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f220006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ga2.i f220007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f220008g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ th1 f220009h;

    public k(l lVar, TextView textView, ga2.i iVar, int i16, th1 th1Var) {
        this.f220005d = lVar;
        this.f220006e = textView;
        this.f220007f = iVar;
        this.f220008g = i16;
        this.f220009h = th1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f220005d;
        if (((d4) lVar.f220010e.a(d4.class)).b4() >= 8) {
            TextView textView = this.f220006e;
            u7.makeText(textView.getContext(), textView.getContext().getResources().getString(R.string.m37), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            ga2.h hVar = ga2.h.f236967e;
            ga2.i iVar = this.f220007f;
            iVar.getClass();
            iVar.f236970d = hVar;
            lVar.f220011f.a(this.f220008g, this.f220009h);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/MicVisitorInviteUserConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
