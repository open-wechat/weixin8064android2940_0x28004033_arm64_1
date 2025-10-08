package com.tencent.mm.plugin.component.editor;

import android.content.Intent;
import android.view.MenuItem;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import tw4.t4;
import wq4.zk0;

/* loaded from: classes7.dex */
public class t implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f91210d;

    public t(u uVar) {
        this.f91210d = uVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        rz4.a aVar;
        x1 x1VarM;
        int itemId = menuItem.getItemId();
        int i17 = 1;
        u uVar = this.f91210d;
        if (itemId != 0) {
            if (itemId == 1 && uVar.f91213d.f91050u != null) {
                ((mx2.i) bv4.n0.c(mx2.i.class)).F5(uVar.f91213d.f91050u);
                return;
            }
            return;
        }
        EditorFileUI editorFileUI = uVar.f91213d;
        int i18 = EditorFileUI.B;
        int iK6 = editorFileUI.K6();
        EditorFileUI editorFileUI2 = uVar.f91213d;
        if (iK6 == 8) {
            String strC = pp1.b.c(editorFileUI2.f91049t);
            if (!w6.k(strC)) {
                m2.e("MicroMsg.EditorFileUI", "share file failed, file not exists", null);
                Toast.makeText(editorFileUI2, editorFileUI2.getString(R.string.ccu), 1).show();
                return;
            }
            z7 z7VarA = z7.a(strC);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L) > EditorFileUI.A) {
                m2.e("MicroMsg.EditorFileUI", "share file failed, file too large", null);
                Toast.makeText(editorFileUI2, editorFileUI2.getString(R.string.ccv), 1).show();
                return;
            }
        }
        editorFileUI2.getClass();
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("select_is_ret", true);
        intent.putExtra("mutil_select_is_ret", true);
        if (editorFileUI2.K6() == 15) {
            intent.putExtra("image_path", pp1.b.e(editorFileUI2.f91049t));
            rz4.a aVar2 = new rz4.a();
            aVar2.s(pp1.b.c(editorFileUI2.f91049t));
            aVar2.r(editorFileUI2.f91049t.f416120y);
            aVar2.o(pp1.b.e(editorFileUI2.f91049t));
            aVar = aVar2;
            i17 = 11;
        } else if (editorFileUI2.K6() == 4) {
            intent.putExtra("image_path", pp1.b.e(editorFileUI2.f91049t));
            aVar = new rz4.a();
            aVar.s(pp1.b.c(editorFileUI2.f91049t));
            aVar.r(editorFileUI2.f91049t.f416120y);
            aVar.o(pp1.b.e(editorFileUI2.f91049t));
        } else {
            intent.putExtra("desc_title", editorFileUI2.f91049t.f416077d);
            tx4.a aVar3 = new tx4.a();
            aVar3.o(pp1.b.c(editorFileUI2.f91049t));
            zk0 zk0Var = editorFileUI2.f91049t;
            String str2 = zk0Var.f416077d;
            String str3 = zk0Var.K;
            long j16 = zk0Var.R;
            bn4.b bVar = new bn4.b();
            if (str2 == null) {
                str2 = "";
            }
            int i19 = bVar.f437858d;
            bVar.set(i19 + 2, str2);
            bn4.a aVar4 = new bn4.a();
            if (str3 == null) {
                str3 = "";
            }
            aVar4.M(str3);
            aVar4.set(aVar4.f437857d + 0, Long.valueOf(j16));
            bVar.set(bVar.f17155e + 8, aVar4);
            bVar.set(i19 + 6, 6);
            qn4.c cVar = new qn4.c();
            cVar.r(bVar);
            aVar3.m(cVar);
            aVar = aVar3;
            i17 = 3;
        }
        intent.putExtra("Retr_Msg_Type", i17);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(editorFileUI2, aVar, ds2.r.a(1001));
    }
}
