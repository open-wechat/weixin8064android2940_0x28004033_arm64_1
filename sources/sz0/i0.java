package sz0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.friend.ui.InviteFriendUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import rz0.o1;
import tw4.g4;
import tw4.h4;

/* loaded from: classes13.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InviteFriendUI f359740d;

    public i0(InviteFriendUI inviteFriendUI) {
        this.f359740d = inviteFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        InviteFriendUI inviteFriendUI = this.f359740d;
        int i16 = inviteFriendUI.f68919e;
        if (i16 != 0) {
            if (i16 == 1) {
                String str = (String) rg0.j1.u().d().l(42, "");
                if (str == null || str.length() == 0) {
                    str = (String) rg0.j1.u().d().l(2, "");
                }
                String string = inviteFriendUI.getString(R.string.g26, str);
                Uri uri = Uri.parse("smsto:" + inviteFriendUI.f68920f);
                Intent intent = new Intent("android.intent.action.SENDTO", uri);
                intent.putExtra("sms_body", string);
                PackageManager packageManager = inviteFriendUI.getPackageManager();
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
                HashMap map = new HashMap();
                if (listQueryIntentActivities != null) {
                    for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                        if (!resolveInfo.activityInfo.packageName.equals("com.whatsapp")) {
                            map.put(resolveInfo.activityInfo.name, resolveInfo);
                        }
                    }
                }
                if (map.size() == 1) {
                    Iterator it = map.keySet().iterator();
                    if (it.hasNext()) {
                        String str2 = (String) it.next();
                        Intent intent2 = new Intent();
                        intent2.setComponent(new ComponentName(((ResolveInfo) map.get(str2)).activityInfo.packageName, ((ResolveInfo) map.get(str2)).activityInfo.name));
                        intent2.setAction("android.intent.action.SENDTO");
                        intent2.setData(uri);
                        intent2.putExtra("sms_body", string);
                        InviteFriendUI inviteFriendUI2 = this.f359740d;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent2);
                        Collections.reverse(arrayList2);
                        ie0.a.d(inviteFriendUI2, arrayList2.toArray(), "com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        inviteFriendUI2.startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(inviteFriendUI2, "com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        InviteFriendUI.K6(inviteFriendUI);
                    }
                } else if (map.size() > 1) {
                    LayoutInflater.from(inviteFriendUI);
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) inviteFriendUI, 1, false);
                    ArrayList arrayList3 = new ArrayList();
                    new ArrayList();
                    d0 d0Var = new d0(this, map, packageManager);
                    e0 e0Var = new e0(this, map);
                    f0 f0Var = new f0(this, map, uri, string);
                    Iterator it5 = arrayList3.iterator();
                    while (it5.hasNext()) {
                        h4 h4Var = (h4) ((MenuItem) it5.next());
                        h4Var.f367668x = null;
                        h4Var.f367669y = null;
                    }
                    arrayList3.clear();
                    g4 g4Var = new g4(inviteFriendUI);
                    e0Var.onCreateMMMenu(g4Var);
                    if (g4Var.z()) {
                        m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                    } else {
                        i1Var.f198461i = e0Var;
                        i1Var.f198469q = f0Var;
                        i1Var.f198453d = null;
                        i1Var.E = d0Var;
                        i1Var.u();
                    }
                    InviteFriendUI.K6(inviteFriendUI);
                } else {
                    co.a.makeText(inviteFriendUI, R.string.igz, 1).show();
                }
            } else if (i16 == 2) {
                f1 f1Var = new f1(inviteFriendUI, new h0(this));
                String str3 = inviteFriendUI.f68922h;
                String str4 = inviteFriendUI.f68920f;
                rg0.j1.d().a(489, f1Var);
                ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
                Cursor cursorO0 = nz0.k.ga().O0(str3);
                if (cursorO0 == null || cursorO0.getCount() <= 1) {
                    f1Var.a(str4);
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    cursorO0.moveToFirst();
                    int count = cursorO0.getCount();
                    for (int i17 = 0; i17 < count; i17++) {
                        rz0.r0 r0Var = new rz0.r0();
                        r0Var.convertFrom(cursorO0);
                        arrayList4.add(r0Var.field_googlegmail);
                        arrayList5.add(Integer.valueOf(i17));
                        arrayList6.add(r0Var);
                        cursorO0.moveToNext();
                    }
                    arrayList5.add(-1);
                    Context context = f1Var.f359730d;
                    tw4.e1.b(context, context.getResources().getString(R.string.fqx), arrayList4, arrayList5, null, context.getResources().getString(R.string.f46319sg), true, new b1(f1Var, arrayList6), null);
                }
                if (cursorO0 != null) {
                    cursorO0.close();
                }
            }
        } else {
            int[] iArr = {rj.v.b(inviteFriendUI.f68920f)};
            a1 a1Var = new a1(inviteFriendUI, new g0(this));
            rg0.j1.d().a(116, a1Var);
            o1 o1Var = new o1(iArr);
            rg0.j1.d().g(o1Var);
            if (a1Var.f359703g) {
                a1Var.f359702f = tw4.e1.P(inviteFriendUI, inviteFriendUI.getString(R.string.g2a), inviteFriendUI.getString(R.string.g29), true, true, new x0(a1Var, o1Var));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
