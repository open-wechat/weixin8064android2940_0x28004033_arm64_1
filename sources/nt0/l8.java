package nt0;

import android.content.SharedPreferences;

/* loaded from: classes9.dex */
public class l8 extends vj0.h {

    /* renamed from: c */
    public static final l8 f314322c = new l8(vj0.h.f383360b);

    /* renamed from: d */
    public static final String f314323d = vj0.b.e() + "last_avatar_dir";

    public l8(vj0.h hVar) {
        super(hVar.f383361a);
    }

    public void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LastLoginInfo", "Save last avatar: " + str, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        String strSubstring = str.substring(str.lastIndexOf(47) + 1);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strSubstring)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        String str2 = f314323d;
        sb6.append(str2);
        sb6.append("/");
        sb6.append(strSubstring);
        String string = sb6.toString();
        com.tencent.mm.vfs.w6.v(str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LastLoginInfo", "delete old avatar path[%s], ret[%b]", string, Boolean.valueOf(com.tencent.mm.vfs.w6.h(string)));
        com.tencent.mm.vfs.w6.c(str, string);
        d("last_avatar_path", string);
        if (rg0.j1.a()) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LAST_LOGIN_AVATAR_PATH_STRING, string);
        }
    }

    public void c(String str, int i16, String str2) {
        int i17;
        if (i16 != 0) {
            d("last_login_bind_qq", String.valueOf(i16));
            i17 = 1;
        } else {
            i17 = 0;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            i17 |= 2;
            d("last_login_bind_email", String.valueOf(str2));
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            i17 |= 4;
            d("last_login_bind_mobile", str);
        }
        d("last_bind_info", i17 + "");
    }

    public void d(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LastLoginInfo", "save key : %s value : %s", str, str2);
        SharedPreferences.Editor editorEdit = this.f383361a.edit();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        editorEdit.putString(str, str2 == null ? "" : str2).commit();
        if (str.equals("login_weixin_username")) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("notify_key_pref_no_account", 4).edit().putString("login_weixin_username", str2).commit();
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("MMKV_Name_LastLoginInfo");
        if (str2 == null) {
            str2 = "";
        }
        r4VarH.putString(str, str2);
    }
}
