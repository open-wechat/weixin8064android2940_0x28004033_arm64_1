package nt0;

import android.content.SharedPreferences;

/* loaded from: classes9.dex */
public abstract class r8 {
    public static SharedPreferences a() {
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auth_info_key_prefs", 4);
        if (!sharedPreferences.getBoolean("key_auth_info_prefs_created", false)) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(148L, 12L, 1L, true);
            com.tencent.mm.storage.n2 n2Var = new com.tencent.mm.storage.n2(com.tencent.mm.storage.z2.f184811a + "autoauth.cfg");
            if (!n2Var.f183637c && n2Var.a(3) != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean("key_auth_info_prefs_created", true);
                editorEdit.putInt("key_auth_update_version", ((Integer) n2Var.a(1)).intValue());
                editorEdit.putInt("_auth_uin", ((Integer) n2Var.a(2)).intValue());
                editorEdit.putString("_auth_key", (String) n2Var.a(3));
                editorEdit.putString("server_id", (String) n2Var.a(4));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuthComm", "summerauth auth_info_key_prefs not exit! use autoauthcfg now commit[%b] create[%b], ver[%d], uin[%d], aak[%s], sid[%s]", Boolean.valueOf(editorEdit.commit()), Boolean.valueOf(sharedPreferences.getBoolean("key_auth_info_prefs_created", false)), Integer.valueOf(sharedPreferences.getInt("key_auth_update_version", 0)), Integer.valueOf(sharedPreferences.getInt("_auth_uin", 0)), sharedPreferences.getString("_auth_key", ""), sharedPreferences.getString("server_id", ""));
                fVar.idkeyStat(148L, 51L, 1L, true);
                return sharedPreferences;
            }
            SharedPreferences sharedPreferences2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("auto_auth_key_prefs", 4);
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            if (com.tencent.mm.sdk.platformtools.x8.K0(sharedPreferences2.getString("_auth_key", ""))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuthComm", "summerauth auth_info_key_prefs not exit! neither autoauthcfg nor oldAAKsp existed just install! stack[%s]", new com.tencent.mm.sdk.platformtools.c4());
            } else {
                editorEdit2.putBoolean("key_auth_info_prefs_created", true);
                editorEdit2.putInt("key_auth_update_version", sharedPreferences2.getInt("key_auth_update_version", 0));
                editorEdit2.putInt("_auth_uin", sharedPreferences2.getInt("_auth_uin", 0));
                editorEdit2.putString("_auth_key", sharedPreferences2.getString("_auth_key", ""));
                editorEdit2.putString("server_id", com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("server_id_prefs", 4).getString("server_id", ""));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuthComm", "summerauth auth_info_key_prefs not exit! use oldAAKsp now commit[%b] create[%b], ver[%d], uin[%d], aak[%s], sid[%s]", Boolean.valueOf(editorEdit2.commit()), Boolean.valueOf(sharedPreferences.getBoolean("key_auth_info_prefs_created", false)), Integer.valueOf(sharedPreferences.getInt("key_auth_update_version", 0)), Integer.valueOf(sharedPreferences.getInt("_auth_uin", 0)), sharedPreferences.getString("_auth_key", ""), sharedPreferences.getString("server_id", ""));
            }
        }
        return sharedPreferences;
    }
}
