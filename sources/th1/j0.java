package th1;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f364483d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f364484e;

    public j0(n0 n0Var, String str) {
        this.f364483d = n0Var;
        this.f364484e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/uic/RoamBottomContactAvatarUIC$SelectedAvatarAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n0 n0Var = this.f364483d;
        ft4.f fVarD3 = n0Var.f364504g;
        if (fVarD3 == null) {
            fVarD3 = n0Var.D3();
            n0Var.f364504g = fVarD3;
        }
        if (fVarD3 == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBottomContactAvatarUIC$SelectedAvatarAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Iterator it = ((b2) fVarD3.getState()).f364426m.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((z) next).f364565a, this.f364484e)) {
                    break;
                }
            }
        }
        z zVar = (z) next;
        if (zVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBottomContactAvatarUIC$SelectedAvatarAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            fVarD3.v(new g2(false, zVar, null, 4, null));
            ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/uic/RoamBottomContactAvatarUIC$SelectedAvatarAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
