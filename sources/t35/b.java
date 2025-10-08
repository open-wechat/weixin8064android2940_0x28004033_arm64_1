package t35;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import tw4.t4;

/* loaded from: classes3.dex */
public final class b implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f360649d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f360650e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t4 f360651f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.tipsbar.d f360652g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f360653h;

    public b(int i16, c cVar, t4 t4Var, com.tencent.mm.ui.tipsbar.d dVar, View view) {
        this.f360649d = i16;
        this.f360650e = cVar;
        this.f360651f = t4Var;
        this.f360652g = dVar;
        this.f360653h = view;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/BaseTipsBarConvert$bindLongClickMenu$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        o55.r rVar = new o55.r(view.getContext());
        rVar.f316748v = new a(this.f360653h);
        int i16 = this.f360649d;
        c cVar = this.f360650e;
        t4 t4Var = this.f360651f;
        int[] iArr = this.f360652g.f196713d;
        rVar.g(view, i16, 0L, cVar, t4Var, iArr[0], iArr[1]);
        ie0.a.i(true, this, "com/tencent/mm/ui/tipsbar/convert/BaseTipsBarConvert$bindLongClickMenu$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
