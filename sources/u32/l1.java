package u32;

import android.view.View;
import java.util.ArrayList;
import wq4.e30;

/* loaded from: classes2.dex */
public final class l1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f369384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f369385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f369386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f369387g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e30 f369388h;

    public l1(w2 w2Var, c75.s0 s0Var, long j16, long j17, e30 e30Var) {
        this.f369384d = w2Var;
        this.f369385e = s0Var;
        this.f369386f = j16;
        this.f369387g = j17;
        this.f369388h = e30Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f369384d.E(this.f369385e, this.f369386f, this.f369387g, this.f369388h, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$handleImageLoadStatus$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
