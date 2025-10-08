package od2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s4 f318400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f318401e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f318402f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z52.h f318403g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f318404h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g4 f318405i;

    public n4(s4 s4Var, boolean z16, kotlin.jvm.internal.c0 c0Var, z52.h hVar, boolean z17, g4 g4Var) {
        this.f318400d = s4Var;
        this.f318401e = z16;
        this.f318402f = c0Var;
        this.f318403g = hVar;
        this.f318404h = z17;
        this.f318405i = g4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveGiftGridAdapter$inflateGiftItem$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s4 s4Var = this.f318400d;
        boolean z16 = s4Var.f318537f;
        Context context = s4Var.f318535d;
        if (z16) {
            if (this.f318401e) {
                tw4.u7.makeText(context, context.getString(R.string.did), 0).show();
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveGiftGridAdapter$inflateGiftItem$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else if (this.f318402f.f292771d) {
                tw4.u7.i(context, context.getString(R.string.e4o), R.raw.icons_filled_error);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveGiftGridAdapter$inflateGiftItem$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        z52.h hVar = this.f318403g;
        if (ah0.v.y(hVar.field_flag, 256) && md2.k4.f304092a.x(context, "FinderLiveLegalPromot2", new m4(this.f318405i))) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveGiftGridAdapter$inflateGiftItem$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        i82.h hVar2 = s4Var.f318539h;
        if (hVar2 != null) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
            String field_rewardProductId = hVar.field_rewardProductId;
            kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
            hVar2.c((ViewGroup) view, field_rewardProductId, s4Var.f318537f, this.f318403g, this.f318404h);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveGiftGridAdapter$inflateGiftItem$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
