package od2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import qb2.ee;

/* loaded from: classes3.dex */
public final class m1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f318378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ee f318379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f318380f;

    public m1(o1 o1Var, ee eeVar, int i16) {
        this.f318378d = o1Var;
        this.f318379e = eeVar;
        this.f318380f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$onBindSingSongHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o1 o1Var = this.f318378d;
        Boolean bool = (Boolean) ((zd2.e6) o1Var.f318418d.a(zd2.e6.class)).f443754i.getValue();
        if (bool == null) {
            bool = Boolean.FALSE;
        }
        if (bool.booleanValue()) {
            ee eeVar = this.f318379e;
            if (eeVar.a()) {
                if (eeVar.f334315e) {
                    int i16 = 0;
                    for (Object obj : o1Var.f318422h) {
                        int i17 = i16 + 1;
                        if (i16 < 0) {
                            ph5.c0.p();
                            throw null;
                        }
                        if (i16 == this.f318380f) {
                            o1Var.notifyItemChanged(i16, Boolean.TRUE);
                        } else {
                            o1Var.notifyItemChanged(i16, Boolean.FALSE);
                        }
                        i16 = i17;
                    }
                } else {
                    Context context = o1Var.f318419e;
                    tw4.u7.g(context, context.getResources().getString(R.string.eba));
                }
            }
        } else {
            Context context2 = o1Var.f318419e;
            tw4.u7.g(context2, context2.getResources().getString(R.string.d89));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorSingSongListAdapter$onBindSingSongHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
