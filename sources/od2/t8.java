package od2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.k91;

/* loaded from: classes.dex */
public final class t8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v8 f318589d;

    /* renamed from: e */
    public final /* synthetic */ q8 f318590e;

    public t8(v8 v8Var, q8 q8Var) {
        this.f318589d = v8Var;
        this.f318590e = q8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorRoleAdapter$bindVisitorModeViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() instanceof k91) {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveAliasInfo");
            k91 k91Var = (k91) tag;
            int integer = k91Var.getInteger(2);
            v8 v8Var = this.f318589d;
            v8Var.f318646g = integer;
            di5.l lVar = v8Var.f318643d;
            if (lVar != null) {
                lVar.invoke(k91Var);
            }
        } else {
            md2.k4 k4Var = md2.k4.f304092a;
            Context context = this.f318590e.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            k4Var.e3(context, "type error!");
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveVisitorRoleAdapter", "bindVisitorModeViewHolder it.tag:" + view.getTag(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveVisitorRoleAdapter$bindVisitorModeViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
