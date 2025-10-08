package qz0;

import android.database.Cursor;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.GoogleFriendUI;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f341072d;

    public m3(n3 n3Var, o3 o3Var) {
        this.f341072d = n3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        rz0.r0 r0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/GoogleFriendAdapter$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n3 n3Var = this.f341072d;
        l3 l3Var = n3Var.f341085h.f341093q;
        if (l3Var != null) {
            int i16 = n3Var.f341078a;
            GoogleFriendUI googleFriendUI = (GoogleFriendUI) l3Var;
            o3 o3Var = googleFriendUI.f68838g;
            if (o3Var != null && (r0Var = (rz0.r0) o3Var.getItem(i16)) != null) {
                int i17 = r0Var.field_status;
                if (i17 == 0) {
                    gr.k kVar = (gr.k) bv4.n0.c(gr.k.class);
                    r3 r3Var = new r3(googleFriendUI);
                    ((fr.a) kVar).getClass();
                    xp4.a aVar = new xp4.a(googleFriendUI, r3Var);
                    String str = r0Var.field_googleitemid;
                    aVar.f425877v = true;
                    aVar.f425880y = str;
                    aVar.f425878w = false;
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(58);
                    aVar.b(r0Var.field_username, linkedList, true, "");
                    r0Var.field_googlecgistatus = 0;
                    ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                    nz0.k.ga().R0(r0Var);
                    googleFriendUI.f68838g.q();
                } else if (i17 == 1) {
                    String str2 = r0Var.field_googleid;
                    ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                    Cursor cursorO0 = nz0.k.ga().O0(str2);
                    if (cursorO0 == null || cursorO0.getCount() <= 1) {
                        googleFriendUI.L6(r0Var, null);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        cursorO0.moveToFirst();
                        int count = cursorO0.getCount();
                        for (int i18 = 0; i18 < count; i18++) {
                            rz0.r0 r0Var2 = new rz0.r0();
                            r0Var2.convertFrom(cursorO0);
                            arrayList2.add(r0Var2.field_googlegmail);
                            arrayList3.add(Integer.valueOf(i18));
                            arrayList4.add(r0Var2);
                            cursorO0.moveToNext();
                        }
                        arrayList3.add(-1);
                        tw4.e1.b(googleFriendUI.getContext(), googleFriendUI.getResources().getString(R.string.fqx), arrayList2, arrayList3, null, googleFriendUI.getResources().getString(R.string.f46319sg), true, new s3(googleFriendUI, arrayList4, r0Var), null);
                    }
                    if (cursorO0 != null) {
                        cursorO0.close();
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/GoogleFriendAdapter$ViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
