package jq4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigFileSelectorPermission;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f282343d;

    public r(s sVar) {
        this.f282343d = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/SystemFileSelectorUIC$intView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iC = qy1.d.g().c(new RepairerConfigFileSelectorPermission());
        s sVar = this.f282343d;
        if (iC == 0) {
            sVar.B3();
        } else {
            ((g70.f) ((h70.j) n0.c(h70.j.class))).Ca(145, new q(sVar), "android.permission.READ_EXTERNAL_STORAGE");
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/SystemFileSelectorUIC$intView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
