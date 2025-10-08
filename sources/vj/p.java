package vj;

import android.content.Intent;
import wq4.ok5;
import wq4.uj5;

/* loaded from: classes7.dex */
public abstract class p {
    public static void a(Intent intent, uj5 uj5Var, int i16) {
        ((nt0.h0) ((s6) bv4.n0.c(s6.class))).da(intent, uj5Var, i16);
    }

    public static void b(Intent intent, ok5 ok5Var, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(ok5Var.f406636r)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BuildContactInfoIntent", "FinderUsername is empty", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BuildContactInfoIntent", "FinderUsername is " + ok5Var.f406636r, null);
        }
        intent.putExtra("Contact_User", ok5Var.f406625d);
        intent.putExtra("Contact_Nick", ok5Var.f406626e);
        intent.putExtra("Contact_PyInitial", ok5Var.f406627f);
        intent.putExtra("Contact_QuanPin", ok5Var.f406628g);
        intent.putExtra("Contact_Sex", ok5Var.f406629h);
        intent.putExtra("Contact_Scene", i16);
        intent.putExtra("Contact_KHideExpose", true);
        intent.putExtra("AntispamTicket", ok5Var.f406635q);
        intent.putExtra("key_add_contact_openim_appid", ok5Var.f406632n);
        intent.putExtra("key_add_contact_openim_finder_username", ok5Var.f406636r);
        intent.putExtra("key_add_contact_match_type", ok5Var.f406633o);
        intent.putExtra("key_add_contact_custom_detail_visible", ok5Var.f406634p.f400930d);
        intent.putExtra("key_add_contact_custom_detail", ok5Var.f406634p.f400931e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BuildContactInfoIntent", "[tomys] anti, content: %s", ok5Var.f406635q);
    }
}
