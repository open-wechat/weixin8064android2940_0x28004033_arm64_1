package w92;

import android.view.View;
import java.util.ArrayList;
import r82.o2;
import wa2.k0;
import wa2.m0;
import wa2.o0;
import xd2.p;

/* loaded from: classes3.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f389922d;

    /* renamed from: e */
    public final /* synthetic */ m0 f389923e;

    /* renamed from: f */
    public final /* synthetic */ o0 f389924f;

    public c(g gVar, m0 m0Var, o0 o0Var) {
        this.f389922d = gVar;
        this.f389923e = m0Var;
        this.f389924f = o0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/ktv/widget/FinderLiveKTVRoomAnchorWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g gVar = this.f389922d;
        if (gVar.E()) {
            m0 m0Var = this.f389923e;
            k0 k0VarY = m0Var.Y();
            p bindLinkMicUser = gVar.getBindLinkMicUser();
            if (bindLinkMicUser == null || (str = bindLinkMicUser.f422719a) == null) {
                str = "";
            }
            if (k0VarY.h(str)) {
                n92.b bVarB = this.f389924f.b();
                if (bVarB != null) {
                    ((o2) bVarB).o4(4);
                }
                g72.a aVar = (g72.a) m0Var.l(g72.a.class);
                if (aVar != null) {
                    aVar.N3(2, 4);
                }
            }
        } else {
            gVar.R();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/ktv/widget/FinderLiveKTVRoomAnchorWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
