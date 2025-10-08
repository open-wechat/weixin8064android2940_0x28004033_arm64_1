package qz0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f341007d;

    public f4(g4 g4Var, h4 h4Var) {
        this.f341007d = g4Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/MobileFriendAdapterCaseB$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g4 g4Var = this.f341007d;
        y3 y3Var = g4Var.f341032k.f341041q;
        if (y3Var != null) {
            int i16 = g4Var.f341022a;
            String str = g4Var.f341023b;
            final a4 a4Var = (a4) y3Var;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileFriendAdapter", "[cpan] postion:%d md5:%s status:%d", Integer.valueOf(i16), str, Integer.valueOf(g4Var.f341024c));
            h4 h4Var = a4Var.f340967a;
            final rz0.a aVar = (rz0.a) h4Var.getItem(i16);
            if (aVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MobileFriendAdapter", "[cpan] mobile Friend is null. mobile:%s", str);
            } else if (aVar.f350860o == 1) {
                ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).da(h4Var.f196425e, new gr.j() { // from class: qz0.a4$$a
                    @Override // gr.j
                    public final void a(boolean z16) {
                        a4 a4Var2 = a4Var;
                        h4 h4Var2 = a4Var2.f340967a;
                        rz0.a aVar2 = aVar;
                        if (!z16) {
                            h4.t(h4Var2, aVar2);
                            return;
                        }
                        ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).fa(h4Var2.f196425e, 1, aVar2.i(), new b4(a4Var2, aVar2));
                    }
                });
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/MobileFriendAdapterCaseB$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
