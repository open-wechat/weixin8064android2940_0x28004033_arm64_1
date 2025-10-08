package um3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final f f374346d = new f();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        rm3.m mVar = rm3.m.f347136a;
        w6.f(mVar.c("wechat_rtos_service"));
        r4.G().putString("patch_id", "");
        m2.j("MicroMsg.Rtos.RepairerRtosWatchUI", "clean so " + mVar.c("wechat_rtos_service"), null);
        ie0.a.h(this, "com/tencent/mm/plugin/rtos/ui/RepairerRtosWatchUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
