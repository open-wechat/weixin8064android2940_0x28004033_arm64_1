package ky2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes.dex */
public abstract class z {
    public static boolean a(Context context, String str) {
        String string = context.getSharedPreferences("tinker_patch_share_config", 4).getString("tinker_before_install", "");
        m2.j("MicroMsg.Tinker.TinkerPatchSharedPreferencesUtil", "isBeforeDownloadDialogHaveCancel current patchID :%s patchID:%s", string, str);
        return (vs4.c.a() || x8.K0(string) || x8.K0(str) || !string.equalsIgnoreCase(str)) ? false : true;
    }

    public static void b(Context context) {
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("TinkerCheckUpdateInterval", 12);
        if (iB < 0) {
            m2.j("MicroMsg.Tinker.TinkerPatchSharedPreferencesUtil", "saveTinkerCheckUpdateTinker hours < 0 ", null);
        } else {
            m2.j("MicroMsg.Tinker.TinkerPatchSharedPreferencesUtil", "saveTinkerCheckUpdateTinker hours:%d", Integer.valueOf(iB));
            context.getSharedPreferences("tinker_patch_share_config", 4).edit().putInt("check_tinker_update_interval", iB).apply();
        }
    }
}
