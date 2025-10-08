package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Intent;
import android.view.MenuItem;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.plugin.fav.ui.s5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import tw4.t4;
import vz1.o4;

/* loaded from: classes13.dex */
public class b0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f95100d;

    public b0(c0 c0Var) {
        this.f95100d = c0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws NoSuchAlgorithmException, ClassNotFoundException {
        int i17;
        com.tencent.mm.vfs.x1 x1VarM;
        int itemId = menuItem.getItemId();
        c0 c0Var = this.f95100d;
        switch (itemId) {
            case 0:
                FavoriteFileDetailUI favoriteFileDetailUI = c0Var.f95108g;
                int i18 = FavoriteFileDetailUI.f95022l1;
                int iR6 = favoriteFileDetailUI.R6();
                FavoriteFileDetailUI favoriteFileDetailUI2 = c0Var.f95108g;
                if (iR6 == 8) {
                    String strX = vz1.o1.x(favoriteFileDetailUI2.G);
                    if (!w6.k(strX)) {
                        m2.e("MicroMsg.FavoriteFileDetailUI", "share file failed, file not exists", null);
                        Toast.makeText(favoriteFileDetailUI2, favoriteFileDetailUI2.getString(R.string.ccu), 1).show();
                        return;
                    }
                    z7 z7VarA = z7.a(strX);
                    String str = z7VarA.f199965f;
                    if (str != null) {
                        String strK = e8.k(str, false, false);
                        if (!str.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    if (((z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L) > FavoriteFileDetailUI.f95023y0) {
                        m2.e("MicroMsg.FavoriteFileDetailUI", "share file failed, file too large", null);
                        Toast.makeText(favoriteFileDetailUI2, favoriteFileDetailUI2.getString(R.string.ccv), 1).show();
                        return;
                    }
                }
                favoriteFileDetailUI2.f95016h.f387318l++;
                vz1.f2.d(favoriteFileDetailUI2.F.field_localId, 1, 0, -1);
                Intent intent = new Intent();
                intent.putExtra("Select_Conv_Type", 3);
                intent.putExtra("select_is_ret", true);
                intent.putExtra("mutil_select_is_ret", true);
                if (favoriteFileDetailUI2.R6() == 15) {
                    intent.putExtra("image_path", q5.d(favoriteFileDetailUI2.G));
                    i17 = 11;
                } else if (favoriteFileDetailUI2.R6() == 4) {
                    intent.putExtra("image_path", q5.d(favoriteFileDetailUI2.G));
                    i17 = 1;
                } else {
                    intent.putExtra("desc_title", favoriteFileDetailUI2.G.f416077d);
                    e00.j jVar = (e00.j) bv4.n0.c(e00.j.class);
                    String str2 = favoriteFileDetailUI2.G.f416077d;
                    ((kp4.e) jVar).getClass();
                    kp4.g.f293499a.b(str2, 301);
                    i17 = 3;
                }
                intent.putExtra("Retr_Msg_Type", i17);
                oq4.l.v(favoriteFileDetailUI2, ".ui.transmit.SelectConversationUI", intent, 1);
                favoriteFileDetailUI2.L6(3);
                return;
            case 1:
                FavoriteFileDetailUI favoriteFileDetailUI3 = c0Var.f95108g;
                favoriteFileDetailUI3.f95016h.f387319m++;
                MMActivity context = favoriteFileDetailUI3.getContext();
                FavoriteFileDetailUI favoriteFileDetailUI4 = c0Var.f95108g;
                r3 r3VarP = tw4.e1.P(context, "", favoriteFileDetailUI4.getString(R.string.cax), true, false, null);
                MMActivity context2 = favoriteFileDetailUI4.getContext();
                vz1.d2 d2Var = favoriteFileDetailUI4.F;
                y yVar = new y(this, r3VarP);
                LinkedList linkedList = new LinkedList();
                linkedList.add(Integer.valueOf(d2Var.field_id));
                rg0.j1.d().g(new o4("", 2, linkedList, new s5(d2Var, context2, yVar), d2Var.field_type));
                favoriteFileDetailUI4.L6(4);
                return;
            case 2:
                MMActivity context3 = c0Var.f95108g.getContext();
                FavoriteFileDetailUI favoriteFileDetailUI5 = c0Var.f95108g;
                tw4.e1.t(context3, favoriteFileDetailUI5.getString(R.string.f46340t2), "", new a0(this), null);
                favoriteFileDetailUI5.L6(6);
                return;
            case 3:
                c0Var.f95108g.f95016h.f387321o++;
                Intent intent2 = new Intent();
                intent2.putExtra("key_fav_scene", 2);
                FavoriteFileDetailUI favoriteFileDetailUI6 = c0Var.f95108g;
                intent2.putExtra("key_fav_item_id", favoriteFileDetailUI6.F.field_localId);
                vz1.o1.C0(favoriteFileDetailUI6.getContext(), ".ui.FavTagEditUI", intent2, null);
                favoriteFileDetailUI6.L6(7);
                return;
            case 4:
                FavoriteFileDetailUI favoriteFileDetailUI7 = c0Var.f95108g;
                String strX2 = vz1.o1.x(favoriteFileDetailUI7.G);
                ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ga(favoriteFileDetailUI7.getContext(), strX2, new n(favoriteFileDetailUI7, strX2));
                c0Var.f95108g.L6(5);
                return;
            case 5:
                y02.a aVar = c0Var.f95108g.V;
                if (aVar != null) {
                    aVar.B(true);
                    return;
                }
                return;
            case 6:
                if (c0Var.f95108g.T != null) {
                    ((mx2.i) bv4.n0.c(mx2.i.class)).F5(c0Var.f95108g.T);
                    break;
                }
                break;
            case 7:
                break;
            default:
                return;
        }
        if (FavoriteFileDetailUI.W6(c0Var.f95108g.G)) {
            FavoriteFileDetailUI favoriteFileDetailUI8 = c0Var.f95108g;
            FavoriteFileDetailUI.O6(favoriteFileDetailUI8, vz1.o1.x(favoriteFileDetailUI8.G));
        }
    }
}
