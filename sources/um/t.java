package um;

import android.view.View;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f374218d;

    public t(a0 a0Var) {
        this.f374218d = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/uic/ChatroomSearchMemberUIC$onCreate$2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseMvvmActivity baseMvvmActivityC3 = this.f374218d.C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.finish();
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/uic/ChatroomSearchMemberUIC$onCreate$2$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
