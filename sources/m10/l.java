package m10;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.feature.forward.ui.PreviewProfileUI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h0;
import lq1.v;
import nt0.x1;
import p53.u0;
import ph5.c1;

/* loaded from: classes.dex */
public final class l implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ List f301943d;

    /* renamed from: e */
    public final /* synthetic */ h0 f301944e;

    /* renamed from: f */
    public final /* synthetic */ PreviewProfileUI f301945f;

    public l(List list, h0 h0Var, PreviewProfileUI previewProfileUI) {
        this.f301943d = list;
        this.f301944e = h0Var;
        this.f301945f = previewProfileUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/forward/ui/PreviewProfileUI$onCreate$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        ((kq1.a) ((v) n0.c(v.class))).yc("forward_chat_group_avatar", "view_clk", c1.j(new oh5.l("forward_sid", com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196124b), new oh5.l("forw_confirm_screen_from", Integer.valueOf(com.tencent.mm.ui.mvvm.uic.conversation.recent.b.f196126d))), 32337);
        String str = (String) this.f301943d.get(i16);
        Intent intent = new Intent();
        h0 h0Var = this.f301944e;
        intent.putExtra("room_name", (String) h0Var.f292782d);
        intent.putExtra("Contact_User", str);
        u0 u0Var = (u0) n0.c(u0.class);
        String str2 = (String) h0Var.f292782d;
        ((o53.a) u0Var).getClass();
        intent.putExtra("Contact_RoomNickname", x1.d(str, str2));
        intent.putExtra("Contact_Scene", 14);
        oq4.l.j(this.f301945f.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/feature/forward/ui/PreviewProfileUI$onCreate$2", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
