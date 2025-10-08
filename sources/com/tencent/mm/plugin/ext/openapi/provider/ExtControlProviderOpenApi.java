package com.tencent.mm.plugin.ext.openapi.provider;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.appbrand.service.t4;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherFolderUI;
import com.tencent.mm.plugin.appbrand.utils.p1;
import com.tencent.mm.plugin.ext.provider.ExtContentProviderBase;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import uy1.k;
import xo4.a;

/* loaded from: classes9.dex */
public class ExtControlProviderOpenApi extends ExtContentProviderBase {

    /* renamed from: t */
    public static final String[] f94321t = {"retCode", "selfId"};

    /* renamed from: u */
    public static final String[] f94322u = {"retCode", "sportConfig"};

    /* renamed from: v */
    public static final String[] f94323v = {Scopes.OPEN_ID, "avatar"};

    /* renamed from: w */
    public static final String[] f94324w = {"voiceType", "sampleRateInHz", "channelConfig", "audioFormat", AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH};

    /* renamed from: x */
    public static final String[] f94325x = {d4.COL_USERNAME, "appId", "versionType", "nickname", "shortNickname", "iconURL", "collection", "runningFlag", "wechatPkg", "action", "intentInfo"};

    /* renamed from: y */
    public static final String[] f94326y = {"token", "nickname", "iconURL"};

    /* renamed from: o */
    public q3 f94327o;

    /* renamed from: p */
    public final String[] f94328p;

    /* renamed from: q */
    public final String f94329q;

    /* renamed from: r */
    public final int f94330r;

    /* renamed from: s */
    public final Context f94331s;

    public ExtControlProviderOpenApi(String[] strArr, int i16, Context context, String str) {
        this.f94328p = null;
        this.f94329q = "";
        this.f94330r = -1;
        this.f94328p = strArr;
        this.f94330r = i16;
        this.f94331s = context;
        this.f94329q = str;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.database.Cursor n(java.lang.String[] r33, boolean r34) throws java.security.NoSuchAlgorithmException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi.n(java.lang.String[], boolean):android.database.Cursor");
    }

    public final Cursor o(String[] strArr) throws NumberFormatException {
        if (strArr == null || strArr.length == 0) {
            m2.s("MicroMsg.ExtControlProviderOpenApi", "hy: invalid arg length!", null);
            return a.a(2);
        }
        try {
            int i16 = Integer.parseInt(strArr[0]);
            String str = this.f94329q;
            if (1 == i16) {
                try {
                    int i17 = Integer.parseInt(strArr[1]);
                    if (1 != i17 && 2 != i17 && i17 != 0) {
                        return a.a(2);
                    }
                    t4 t4Var = (t4) n0.c(t4.class);
                    Context context = this.f94331s;
                    ((p1) t4Var).getClass();
                    int i18 = 1 == i17 ? 15 : (2 == i17 || i17 == 0) ? 14 : -1;
                    Intent intent = new Intent(context, (Class<?>) AppBrandLauncherFolderUI.class);
                    intent.putExtra("extra_use_system_default_enter_exit_anim", true);
                    intent.putExtra("extra_enter_scene", i18);
                    intent.putExtra("extra_enter_scene_note", str);
                    intent.putExtra("KEY_MODE", 1);
                    intent.addFlags(context instanceof Activity ? 0 : 268435456);
                    intent.addFlags(536870912);
                    intent.addFlags(134217728);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/utils/ExtOpenWxaDesktopFavoriteHelperImpl", "openWxaDesktop", "(Landroid/content/Context;ILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/appbrand/utils/ExtOpenWxaDesktopFavoriteHelperImpl", "openWxaDesktop", "(Landroid/content/Context;ILjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (NumberFormatException e16) {
                    m2.n("MicroMsg.ExtControlProviderOpenApi", e16, "", new Object[0]);
                    return a.a(2);
                }
            } else {
                if (2 != i16) {
                    return a.a(2);
                }
                t4 t4Var2 = (t4) n0.c(t4.class);
                Context context2 = this.f94331s;
                ((p1) t4Var2).getClass();
                Intent intent2 = new Intent(context2, (Class<?>) AppBrandLauncherFolderUI.class);
                intent2.putExtra("extra_use_system_default_enter_exit_anim", true);
                intent2.putExtra("extra_enter_scene", 4);
                intent2.putExtra("extra_enter_scene_note", str);
                intent2.putExtra("KEY_MODE", 2);
                intent2.addFlags(context2 instanceof Activity ? 0 : 268435456);
                intent2.addFlags(536870912);
                intent2.addFlags(134217728);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/utils/ExtOpenWxaDesktopFavoriteHelperImpl", "openWxaMyFavorite", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/appbrand/utils/ExtOpenWxaDesktopFavoriteHelperImpl", "openWxaMyFavorite", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
            return a.a(1);
        } catch (NumberFormatException e17) {
            m2.n("MicroMsg.ExtControlProviderOpenApi", e17, "", new Object[0]);
            return a.a(2);
        }
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public boolean onCreate() {
        this.f94327o = new q3();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.database.Cursor p(java.lang.String[] r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 1144
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi.p(java.lang.String[], java.lang.String):android.database.Cursor");
    }

    public final void q() {
        r2 r2VarDa = k.da();
        y2 y2Var = y2.USERINFO_EXT_SPORT_PKGNAME_STRING;
        String str = (String) r2VarDa.m(y2Var, null);
        String strD = d();
        m2.j("MicroMsg.ExtControlProviderOpenApi", "setSportBroadPkg: pkgNames: %s, pkg: %s", str, strD);
        if (str == null) {
            k.da().x(y2Var, d());
            return;
        }
        if (xn.a.b(str.split(";"), strD)) {
            return;
        }
        k.da().x(y2Var, str + ";" + d());
    }

    /* JADX WARN: Removed duplicated region for block: B:486:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:711:0x0934  */
    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.database.Cursor query(android.net.Uri r26, java.lang.String[] r27, java.lang.String r28, java.lang.String[] r29, java.lang.String r30) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi.query(android.net.Uri, java.lang.String[], java.lang.String, java.lang.String[], java.lang.String):android.database.Cursor");
    }

    @Override // com.tencent.mm.plugin.ext.provider.ExtContentProviderBase, android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
