package rz0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f350943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f350944e;

    public j0(m0 m0Var, int i16) {
        this.f350944e = m0Var;
        this.f350943d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/model/FriendAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f350944e;
        int i16 = m0Var.f350967m;
        int i17 = this.f350943d;
        if (i16 == 1) {
            m0Var.f350966i[i17] = 1;
        } else if (i16 == 2) {
            m0Var.f350966i[i17] = 2;
        }
        m0Var.notifyDataSetChanged();
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/model/FriendAdapter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
