package cl3;

import android.view.View;
import com.tencent.mm.plugin.repairer.ui.RepairerChatroomDebugUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f24789d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RepairerChatroomDebugUI f24790e;

    public d0(String str, RepairerChatroomDebugUI repairerChatroomDebugUI) {
        this.f24789d = str;
        this.f24790e = repairerChatroomDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerChatroomDebugUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r80.e eVar = (r80.e) ((s80.e) bv4.n0.c(s80.e.class));
        String str = this.f24789d;
        com.tencent.mm.roomsdk.model.factory.a aVarM = eVar.aa(str).m(str);
        aVarM.f181771d = new c0(this.f24790e);
        aVarM.b();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerChatroomDebugUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
