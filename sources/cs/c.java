package cs;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXGameVideoFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tencent.mm.pluginsdk.model.app.j1;
import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;

@cv4.b
/* loaded from: classes9.dex */
public class c extends bv4.w implements ds.i0 {
    public String Ba(Context context, gl.l0 l0Var, String str) {
        return com.tencent.mm.pluginsdk.model.app.w.m(context, (com.tencent.mm.pluginsdk.model.app.m) l0Var, str);
    }

    public String Ca(Context context, String str) {
        return com.tencent.mm.pluginsdk.model.app.w.m(context, com.tencent.mm.pluginsdk.model.app.w.g(str), null);
    }

    public boolean Fa(Context context, long j16) {
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.pluginsdk.model.app.z zVarSa = qd3.p.sa();
        zVarSa.getClass();
        StringBuilder sb6 = new StringBuilder(256);
        sb6.append("select * from AppInfo where  ( appSupportContentType & ");
        sb6.append(j16);
        sb6.append(" ) != 0 and  ( svrAppSupportContentType & ");
        sb6.append(j16);
        sb6.append(" ) != 0 and  ( appInfoFlag & 8192 ) != 0 and status != 4");
        Cursor cursorRawQuery = zVarSa.rawQuery(sb6.toString(), new String[0]);
        if (cursorRawQuery == null) {
            m2.e("MicroMsg.AppInfoStorage", "getAppByStatus : cursor is null", null);
            cursorRawQuery = null;
        }
        if (cursorRawQuery != null) {
            while (cursorRawQuery.moveToNext()) {
                com.tencent.mm.pluginsdk.model.app.m mVar = new com.tencent.mm.pluginsdk.model.app.m();
                mVar.convertFrom(cursorRawQuery);
                if (mVar.field_status == 1) {
                    if (!com.tencent.mm.pluginsdk.model.app.w.q(context, mVar.field_appId)) {
                        mVar.field_status = 4;
                        ((a) rd3.e.a()).getClass();
                        qd3.p.sa().update(mVar, new String[0]);
                    } else if (!x8.K0(mVar.field_signature)) {
                        arrayList.add(mVar);
                    }
                } else if (mVar.field_signature != null) {
                    arrayList.add(mVar);
                }
            }
            cursorRawQuery.close();
        }
        return arrayList.size() != 0;
    }

    public boolean Ia(String str) {
        if (x8.D0("wx485a97c844086dc9", str) || x8.D0("wxaf060266bfa9a35c", str)) {
            return true;
        }
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        return (mVarG == null || x8.K0(mVarG.field_packageName) || x8.K0(mVarG.field_signature)) ? false : true;
    }

    public boolean Ka(Context context, Intent intent, String str, int i16, t4 t4Var, Bundle bundle) {
        return com.tencent.mm.pluginsdk.model.app.w.t(context, intent, str, i16, t4Var, bundle, null);
    }

    public boolean Ma(Context context, String str, WXMediaMessage wXMediaMessage, int i16, t4 t4Var, Bundle bundle) {
        if (context == null) {
            m2.e("MicroMsg.AppInfoLogic", "launch app failed: context is null", null);
            if (t4Var == null) {
                return false;
            }
            t4Var.a(false, false);
            return false;
        }
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppInfoLogic", "launch app failed: appid is null or nil", null);
            if (t4Var == null) {
                return false;
            }
            t4Var.a(false, false);
            return false;
        }
        if (wXMediaMessage == null) {
            m2.e("MicroMsg.AppInfoLogic", "launch app failed: wxMsg is null", null);
            if (t4Var == null) {
                return false;
            }
            t4Var.a(false, false);
            return false;
        }
        com.tencent.mm.pluginsdk.model.app.m mVarH = Looper.myLooper() == Looper.getMainLooper() ? com.tencent.mm.pluginsdk.model.app.w.h(str, Integer.MAX_VALUE) : com.tencent.mm.pluginsdk.model.app.w.j(str, false);
        if (mVarH == null) {
            m2.e("MicroMsg.AppInfoLogic", "get appinfo is null, appid is : [%s]", str);
            if (t4Var == null) {
                return false;
            }
            t4Var.a(false, false);
            return false;
        }
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new IDKey(2088, 0));
        try {
            if (mVarH.field_status == 3) {
                if (x8.v0(context)) {
                    arrayList.add(new IDKey(2088, 4));
                } else {
                    arrayList.add(new IDKey(2088, 1));
                    boolean zA = j1.a(context, mVarH, mVarH.field_packageName);
                    m2.j("MicroMsg.AppInfoLogic", "requestAppShow, app is in blacklist, retry check signature, packageName:%s, isAppValid:%b", mVarH.field_packageName, Boolean.valueOf(zA));
                    if (zA) {
                        arrayList.add(new IDKey(2088, 2));
                        mVarH = ((a) rd3.e.a()).aa(str);
                    } else {
                        arrayList.add(new IDKey(2088, 3));
                    }
                }
            }
            if (mVarH.field_status != 3) {
                arrayList.add(new IDKey(2088, 5));
                if (x8.v0(context)) {
                    arrayList.add(new IDKey(2088, 6));
                }
                return com.tencent.mm.pluginsdk.model.app.w.v(context, mVarH.field_packageName, wXMediaMessage, str, mVarH.field_openId, i16, t4Var, bundle);
            }
            m2.e("MicroMsg.AppInfoLogic", "requestAppShow fail, app is in blacklist, packageName = " + mVarH.field_packageName, null);
            if (t4Var != null) {
                t4Var.a(false, false);
            }
            return false;
        } finally {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, false, false);
        }
    }

    public boolean Na(String str) {
        return (str == null || str.trim().length() == 0 || str.equals("weixinfile") || str.equals("invalid_appname")) ? false : true;
    }

    public boolean Pa(com.tencent.mm.pluginsdk.model.app.m mVar) {
        return (mVar == null || x8.K0(mVar.field_appId) || (mVar.field_appInfoFlag & 1) <= 0) ? false : true;
    }

    public boolean Ra(com.tencent.mm.pluginsdk.model.app.m mVar) {
        return mVar == null || (mVar.field_appInfoFlag & 2) == 0;
    }

    public boolean aa(String str) {
        com.tencent.mm.pluginsdk.model.app.m mVarG;
        if (x8.K0(str) || (mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str)) == null || x8.K0(mVarG.field_appId)) {
            return false;
        }
        return mVarG.field_appId.equals("wx7fa037cc7dfabad5") || (mVarG.field_appInfoFlag & 8) > 0;
    }

    public boolean da(String str) {
        com.tencent.mm.pluginsdk.model.app.m mVarG;
        return (x8.K0(str) || (mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str)) == null || x8.K0(mVarG.field_appId) || (mVarG.field_appInfoFlag & 32) <= 0) ? false : true;
    }

    public boolean fa(WXMediaMessage wXMediaMessage) {
        if (wXMediaMessage == null) {
            return false;
        }
        qd3.p.aa();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(qd3.p.da());
        sb6.append("content_");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage.mediaObject;
        if (iMediaObject instanceof WXImageObject) {
            WXImageObject wXImageObject = (WXImageObject) iMediaObject;
            String str = wXImageObject.imagePath;
            if (!com.tencent.mm.pluginsdk.model.app.w.d(str)) {
                m2.e("MicroMsg.AppInfoLogic", "copyFileIfNeed file invalid: %s", str);
                return false;
            }
            m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filePath: %s", str);
            if (com.tencent.mm.pluginsdk.model.app.w.e(str)) {
                m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filename: %s, type: %d, ret: %d", string, Integer.valueOf(wXMediaMessage.getType()), Long.valueOf(w6.d(str, string, false)));
                wXImageObject.imagePath = string;
            }
        } else if (iMediaObject instanceof WXFileObject) {
            WXFileObject wXFileObject = (WXFileObject) iMediaObject;
            String str2 = wXFileObject.filePath;
            if (!com.tencent.mm.pluginsdk.model.app.w.d(str2)) {
                m2.e("MicroMsg.AppInfoLogic", "copyFileIfNeed file invalid: %s", str2);
                return false;
            }
            m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filePath: %s", str2);
            if (com.tencent.mm.pluginsdk.model.app.w.e(str2)) {
                String strO = w6.o(str2);
                if (!x8.K0(strO)) {
                    string = string + "." + strO;
                }
                m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filename: %s, type: %d, ret: %d", string, Integer.valueOf(wXMediaMessage.getType()), Long.valueOf(w6.d(str2, string, false)));
                wXFileObject.filePath = string;
            }
        } else if (iMediaObject instanceof WXEmojiObject) {
            WXEmojiObject wXEmojiObject = (WXEmojiObject) iMediaObject;
            String str3 = wXEmojiObject.emojiPath;
            if (!com.tencent.mm.pluginsdk.model.app.w.d(str3)) {
                m2.e("MicroMsg.AppInfoLogic", "copyFileIfNeed file invalid: %s", str3);
                return false;
            }
            m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filePath: %s", str3);
            if (com.tencent.mm.pluginsdk.model.app.w.e(str3)) {
                m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filename: %s, type: %d, ret: %d", string, Integer.valueOf(wXMediaMessage.getType()), Long.valueOf(w6.d(str3, string, false)));
                wXEmojiObject.emojiPath = string;
            }
        } else if (iMediaObject instanceof WXVideoFileObject) {
            WXVideoFileObject wXVideoFileObject = (WXVideoFileObject) iMediaObject;
            String str4 = wXVideoFileObject.filePath;
            if (!com.tencent.mm.pluginsdk.model.app.w.d(str4)) {
                m2.e("MicroMsg.AppInfoLogic", "copyFileIfNeed file invalid: %s", str4);
                return false;
            }
            m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filePath: %s", str4);
            if (com.tencent.mm.pluginsdk.model.app.w.e(str4)) {
                m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filename: %s, type: %d, ret: %d", string, Integer.valueOf(wXMediaMessage.getType()), Long.valueOf(w6.d(str4, string, false)));
                wXVideoFileObject.filePath = string;
            }
        } else if (iMediaObject instanceof WXGameVideoFileObject) {
            WXGameVideoFileObject wXGameVideoFileObject = (WXGameVideoFileObject) iMediaObject;
            String str5 = wXGameVideoFileObject.filePath;
            if (!com.tencent.mm.pluginsdk.model.app.w.d(str5)) {
                m2.e("MicroMsg.AppInfoLogic", "copyFileIfNeed file invalid: %s", str5);
                return false;
            }
            m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filePath: %s", str5);
            if (com.tencent.mm.pluginsdk.model.app.w.e(str5)) {
                m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filename: %s, type: %d, ret: %d", string, Integer.valueOf(wXMediaMessage.getType()), Long.valueOf(w6.d(str5, string, false)));
                wXGameVideoFileObject.filePath = string;
            }
        } else if (iMediaObject instanceof WXAppExtendObject) {
            WXAppExtendObject wXAppExtendObject = (WXAppExtendObject) iMediaObject;
            String str6 = wXAppExtendObject.filePath;
            if (!com.tencent.mm.pluginsdk.model.app.w.d(str6)) {
                m2.e("MicroMsg.AppInfoLogic", "copyFileIfNeed file invalid: %s", str6);
                return false;
            }
            m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filePath: %s", str6);
            if (com.tencent.mm.pluginsdk.model.app.w.e(str6)) {
                m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filename: %s, type: %d, ret: %d", string, Integer.valueOf(wXMediaMessage.getType()), Long.valueOf(w6.d(str6, string, false)));
                wXAppExtendObject.filePath = string;
            }
        } else {
            if (!(iMediaObject instanceof WXMusicVideoObject)) {
                return false;
            }
            WXMusicVideoObject wXMusicVideoObject = (WXMusicVideoObject) iMediaObject;
            String str7 = wXMusicVideoObject.hdAlbumThumbFilePath;
            if (str7 != null) {
                if (!com.tencent.mm.pluginsdk.model.app.w.d(str7)) {
                    m2.e("MicroMsg.AppInfoLogic", "copyFileIfNeed file invalid: %s", str7);
                    return false;
                }
                m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filePath: %s", str7);
                if (com.tencent.mm.pluginsdk.model.app.w.e(str7)) {
                    m2.j("MicroMsg.AppInfoLogic", "copyFileIfNeed filename: %s, type: %d, ret: %d", string, Integer.valueOf(wXMediaMessage.getType()), Long.valueOf(w6.d(str7, string, false)));
                    wXMusicVideoObject.hdAlbumThumbFilePath = string;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0185  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap ga(java.lang.String r18, int r19, float r20) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cs.c.ga(java.lang.String, int, float):android.graphics.Bitmap");
    }

    public com.tencent.mm.pluginsdk.model.app.m ma(String str) {
        return com.tencent.mm.pluginsdk.model.app.w.g(str);
    }

    public void sa(String str, String str2, ds.h0 h0Var) {
        if (!x8.K0(str) && !x8.K0(str2) && h0Var != null) {
            ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.pluginsdk.model.app.n(h0Var, str, str2), "GetAppInfoASyncThread");
        } else {
            m2.e("MicroMsg.AppInfoLogic", "getAppInfoASync, appId is null", null);
            if (h0Var != null) {
                h0Var.a(null);
            }
        }
    }

    public String ya(Context context, gl.l0 l0Var) {
        return com.tencent.mm.pluginsdk.model.app.w.m(context, (com.tencent.mm.pluginsdk.model.app.m) l0Var, null);
    }
}
