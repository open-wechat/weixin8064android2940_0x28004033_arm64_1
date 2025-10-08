package rf3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f344929d;

    /* renamed from: e */
    public final /* synthetic */ f f344930e;

    public a(s0 s0Var, f fVar) {
        this.f344929d = s0Var;
        this.f344930e = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageAddItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s0 s0Var = this.f344929d;
        Context context = s0Var.f20431e;
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            int itemCount = s0Var.f20432f.getItemCount() - 1;
            f fVar = this.f344930e;
            fVar.getClass();
            i1 i1Var = new i1((Context) activity, 1, true);
            i1Var.f198461i = new d(activity);
            i1Var.f198469q = new e(fVar, activity, itemCount);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/half_screen/desc_image/DescImageAddItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
