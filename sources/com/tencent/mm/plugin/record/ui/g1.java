package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import tw4.t4;
import wq4.zk0;

/* loaded from: classes7.dex */
public class g1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f146186d;

    public g1(h1 h1Var) {
        this.f146186d = h1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        rz4.a aVar;
        com.tencent.mm.vfs.x1 x1VarM;
        int itemId = menuItem.getItemId();
        int i17 = 1;
        h1 h1Var = this.f146186d;
        if (itemId != 0) {
            if (itemId == 1 && h1Var.f146190d.f146083z != null) {
                ((mx2.i) bv4.n0.c(mx2.i.class)).F5(h1Var.f146190d.f146083z);
                return;
            }
            return;
        }
        RecordMsgFileUI recordMsgFileUI = h1Var.f146190d;
        int i18 = RecordMsgFileUI.I;
        if (recordMsgFileUI.K6() == 8) {
            RecordMsgFileUI recordMsgFileUI2 = h1Var.f146190d;
            String strT = oh3.g2.t(recordMsgFileUI2.f146080w, recordMsgFileUI2.f146078u, recordMsgFileUI2.f146077t, 1);
            if (!w6.k(strT)) {
                m2.e("MicroMsg.RecordMsgFileUI", "share file failed, file not exists", null);
                RecordMsgFileUI recordMsgFileUI3 = h1Var.f146190d;
                co.a.makeText(recordMsgFileUI3, recordMsgFileUI3.getString(R.string.ccu), 1).show();
                return;
            }
            z7 z7VarA = z7.a(strT);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            long j16 = 0;
            if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                j16 = x1VarM.f199919c;
            }
            if (j16 > RecordMsgFileUI.H) {
                m2.e("MicroMsg.RecordMsgFileUI", "share file failed, file too large", null);
                RecordMsgFileUI recordMsgFileUI4 = h1Var.f146190d;
                co.a.makeText(recordMsgFileUI4, recordMsgFileUI4.getString(R.string.ccv), 1).show();
                return;
            }
        }
        RecordMsgFileUI recordMsgFileUI5 = h1Var.f146190d;
        recordMsgFileUI5.getClass();
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("mutil_select_is_ret", true);
        if (recordMsgFileUI5.K6() == 15) {
            intent.putExtra("image_path", recordMsgFileUI5.L6());
            aVar = new rz4.a();
            aVar.s(oh3.g2.t(recordMsgFileUI5.f146080w, recordMsgFileUI5.f146078u, recordMsgFileUI5.f146077t, 1));
            aVar.r(recordMsgFileUI5.f146080w.f416120y);
            aVar.o(recordMsgFileUI5.L6());
            i17 = 11;
        } else if (recordMsgFileUI5.K6() == 4) {
            intent.putExtra("image_path", recordMsgFileUI5.L6());
            aVar = new rz4.a();
            aVar.s(oh3.g2.t(recordMsgFileUI5.f146080w, recordMsgFileUI5.f146078u, recordMsgFileUI5.f146077t, 1));
            aVar.r(recordMsgFileUI5.f146080w.f416120y);
            aVar.o(recordMsgFileUI5.L6());
        } else {
            intent.putExtra("desc_title", recordMsgFileUI5.f146080w.f416077d);
            tx4.a aVar2 = new tx4.a();
            kp4.g.f293499a.b(recordMsgFileUI5.f146080w.f416077d, 202);
            aVar2.o(oh3.g2.t(recordMsgFileUI5.f146080w, recordMsgFileUI5.f146078u, recordMsgFileUI5.f146077t, 1));
            zk0 zk0Var = recordMsgFileUI5.f146080w;
            String str2 = zk0Var.f416077d;
            String str3 = zk0Var.K;
            long j17 = zk0Var.R;
            bn4.b bVar = new bn4.b();
            if (str2 == null) {
                str2 = "";
            }
            int i19 = bVar.f437858d;
            bVar.set(i19 + 2, str2);
            bn4.a aVar3 = new bn4.a();
            if (str3 == null) {
                str3 = "";
            }
            aVar3.M(str3);
            aVar3.set(aVar3.f437857d + 0, Long.valueOf(j17));
            bVar.set(bVar.f17155e + 8, aVar3);
            bVar.set(i19 + 6, 6);
            qn4.c cVar = new qn4.c();
            cVar.r(bVar);
            aVar2.m(cVar);
            aVar = aVar2;
            i17 = 3;
        }
        intent.putExtra("Retr_Msg_Type", i17);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(recordMsgFileUI5, aVar, ds2.r.a(1001));
    }
}
