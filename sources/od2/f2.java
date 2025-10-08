package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.fd;

/* loaded from: classes3.dex */
public final class f2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fd f318111d;

    /* renamed from: e */
    public final /* synthetic */ i2 f318112e;

    /* renamed from: f */
    public final /* synthetic */ int f318113f;

    /* renamed from: g */
    public final /* synthetic */ b2 f318114g;

    public f2(fd fdVar, i2 i2Var, int i16, b2 b2Var) {
        this.f318111d = fdVar;
        this.f318112e = i2Var;
        this.f318113f = i16;
        this.f318114g = b2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b2 b2Var = this.f318114g;
        int i16 = this.f318113f;
        fd fdVar = this.f318111d;
        i2 i2Var = this.f318112e;
        if (fdVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "onLikeIconClickListener: topComment,content:" + fdVar.j() + ",position:" + i16, null);
            di5.q qVar = i2Var.f318259o;
            if (qVar != null) {
                kotlin.jvm.internal.o.d(view);
                qVar.invoke(fdVar, view, b2Var);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(i2Var.f318256i, "onLikeIconClickListener: OnClick IndexOutOfBounds! position:" + i16 + " commentList.size:" + i2Var.f318257m.size() + " view:" + b2Var.itemView, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
