package j43;

import android.database.Cursor;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.vfs.w6;
import nt0.n8;
import tw4.t4;

/* loaded from: classes7.dex */
public class r0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ s0 f276753d;

    public r0(s0 s0Var) {
        this.f276753d = s0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            s0 s0Var = this.f276753d;
            h43.y yVar = (h43.y) s0Var.f276759e.f139752g.getItem(s0Var.f276758d);
            if (yVar == null) {
                return;
            }
            String strC = yVar.c();
            MassSendHistoryUI massSendHistoryUI = s0Var.f276759e;
            if (strC.equals(massSendHistoryUI.f139752g.f276709q)) {
                massSendHistoryUI.L6();
            }
            h43.z zVarDa = h43.k0.da();
            String strC2 = yVar.c();
            xu4.a0 a0Var = zVarDa.f259068d;
            Cursor cursorA = a0Var.a("select * from massendinfo ORDER BY createtime DESC  limit 2", null, 0);
            if (cursorA != null) {
                if (cursorA.getCount() == 0) {
                    cursorA.close();
                } else if (cursorA.getCount() == 1) {
                    cursorA.moveToFirst();
                    h43.y yVar2 = new h43.y();
                    yVar2.b(cursorA);
                    cursorA.close();
                    p3 p3Var = new p3();
                    p3Var.e2("masssendapp");
                    p3Var.t1(a3.f181960a.getResources().getString(R.string.bex));
                    p3Var.u1(yVar2.f259049f);
                    p3Var.P1(0);
                    p3Var.b2(0);
                    ((q3) n8.b().s()).Y(p3Var, "masssendapp");
                } else {
                    cursorA.moveToPosition(1);
                    h43.y yVar3 = new h43.y();
                    yVar3.b(cursorA);
                    cursorA.close();
                    p3 p3Var2 = new p3();
                    p3Var2.e2("masssendapp");
                    p3Var2.t1(zVarDa.x0(yVar3));
                    p3Var2.u1(yVar3.f259049f);
                    p3Var2.P1(0);
                    p3Var2.b2(0);
                    ((q3) n8.b().s()).Y(p3Var2, "masssendapp");
                }
            }
            if (a0Var.delete("massendinfo", "clientid= ?", new String[]{"" + strC2}) > 0) {
                zVarDa.doNotify();
            }
            massSendHistoryUI.getClass();
            String strD = yVar.d();
            int i17 = yVar.f259055o;
            if (i17 == 3) {
                String str = h43.f0.a() + strD;
                if (str.equals("") || !w6.k(str)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendHistoryUI", "deleteImg : imgPath is null", null);
                    return;
                } else {
                    w6.h(str);
                    return;
                }
            }
            if (i17 == 34) {
                String strVb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).vb(v55.p.f378949j, strD, false);
                if (!w6.k(strVb)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MassSendHistoryUI", "delete, file %s not exist!, fullPath: %s", strD, strVb);
                }
                w6.h(strVb);
                return;
            }
            if (i17 != 43) {
                return;
            }
            String strCb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, yVar.d(), false);
            if (!w6.k(strCb)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MassSendHistoryUI", "delete, file %s not exist!, fullPath: %s", yVar.d(), strCb);
            }
            w6.h(strCb);
            String strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, yVar.d(), false);
            if (!w6.k(strLb)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MassSendHistoryUI", "delete, file %s not exist!, fullPath: %s", yVar.d(), strLb);
            }
            w6.h(strLb);
        }
    }
}
