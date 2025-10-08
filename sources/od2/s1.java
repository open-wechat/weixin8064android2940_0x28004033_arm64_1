package od2;

import android.view.View;
import java.util.ArrayList;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class s1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u1 f318525d;

    /* renamed from: e */
    public final /* synthetic */ int f318526e;

    /* renamed from: f */
    public final /* synthetic */ q1 f318527f;

    public s1(u1 u1Var, int i16, q1 q1Var) {
        this.f318525d = u1Var;
        this.f318526e = i16;
        this.f318527f = q1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorStickerTextSelectorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        u1 u1Var = this.f318525d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(u1Var.f318601e, "view holder click too fast,position:" + this.f318526e, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorStickerTextSelectorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int adapterPosition = this.f318527f.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < u1Var.getItemCount()) {
            Object obj = u1Var.v().get(adapterPosition);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            ux3 ux3Var = (ux3) obj;
            com.tencent.mm.sdk.platformtools.m2.j(u1Var.f318601e, "click position:" + adapterPosition + ", select element:" + ah0.b0.g(ux3Var), null);
            u1Var.f318604h = adapterPosition;
            di5.p pVar = u1Var.f318605i;
            if (pVar != null) {
                pVar.invoke(ux3Var, Integer.valueOf(adapterPosition));
            }
            u1Var.notifyDataSetChanged();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(u1Var.f318601e, "view holder click error,position:" + adapterPosition, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveAnchorStickerTextSelectorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
