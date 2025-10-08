package od2;

import android.view.View;
import java.util.ArrayList;
import qb2.fd;

/* loaded from: classes3.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fd f318186d;

    /* renamed from: e */
    public final /* synthetic */ i2 f318187e;

    /* renamed from: f */
    public final /* synthetic */ int f318188f;

    /* renamed from: g */
    public final /* synthetic */ b2 f318189g;

    public g2(fd fdVar, i2 i2Var, int i16, b2 b2Var) {
        this.f318186d = fdVar;
        this.f318187e = i2Var;
        this.f318188f = i16;
        this.f318189g = b2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = this.f318188f;
        fd fdVar = this.f318186d;
        i2 i2Var = this.f318187e;
        if (fdVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(i2Var.f318256i, "onChatButtonClickListener: topComment,content:" + fdVar.j() + ",position:" + i16, null);
            di5.l lVar = i2Var.f318260p;
            if (lVar != null) {
                kotlin.jvm.internal.o.d(view);
                lVar.invoke(view);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(i2Var.f318256i, "onLikeIconClickListener: OnClick IndexOutOfBounds! position:" + i16 + " commentList.size:" + i2Var.f318257m.size() + " view:" + this.f318189g.itemView, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCommentAdapter$_onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
