package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.os.Looper;
import android.view.MenuItem;
import c70.h3;
import com.tencent.mm.R;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.appbrand.appstorage.WxaNativeCrashTest;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONObject;
import tw4.t4;

/* loaded from: classes6.dex */
public class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f80946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f80947e;

    public i(j jVar, h7 h7Var, Context context) {
        this.f80946d = h7Var;
        this.f80947e = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        int itemId = menuItem.getItemId();
        Context context = this.f80947e;
        h7 h7Var = this.f80946d;
        switch (itemId) {
            case 1:
                new b71.f().A(h7Var.c1(), new JSONObject(), 10000);
                return;
            case 2:
            case 7:
            case 9:
                int itemId2 = menuItem.getItemId();
                String strO = h7Var.getFileSystem().getAbsoluteFile(itemId2 != 2 ? itemId2 != 7 ? itemId2 != 9 ? "wxfile://" : "wxfile://clientdata" : "wxfile://opendata" : "wxfile://usr", true).o();
                co.a.makeText(context, context.getString(R.string.f46006j1, strO), 0).show();
                com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, MimeTypes.BASE_TYPE_TEXT, strO, null);
                return;
            case 3:
                com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, MimeTypes.BASE_TYPE_TEXT, h7Var.getAppId(), null);
                co.a.makeText(context, context.getString(R.string.f46002ix, h7Var.getAppId()), 1).show();
                return;
            case 4:
            case 5:
            default:
                return;
            case 6:
                if (com.tencent.mm.plugin.appbrand.task.d.a()) {
                    m2.j("MicroMsg.AppBrandForcePreloadConfig", "[ForcePreload] disableForcePreload", null);
                    com.tencent.mm.plugin.appbrand.task.d.f83813a = false;
                    r4.H("appbrand_process_force_preload").x("appbrand_process_force_preload", -1);
                } else {
                    m2.j("MicroMsg.AppBrandForcePreloadConfig", "[ForcePreload] enableForcePreload", null);
                    com.tencent.mm.plugin.appbrand.task.d.f83813a = true;
                    r4.H("appbrand_process_force_preload").x("appbrand_process_force_preload", 1);
                }
                menuItem.setTitle(context.getString(R.string.f46004iz) + String.format("(cur:%b)", Boolean.valueOf(com.tencent.mm.plugin.appbrand.task.d.a())));
                co.a.makeText(context, "Restart Wechat!!", 1).show();
                return;
            case 8:
                String str = h7Var.T1().a0().f28810x;
                com.tencent.mm.sdk.platformtools.b0.d(a3.f181960a, MimeTypes.BASE_TYPE_TEXT, str, null);
                co.a.makeText(context, context.getString(R.string.f46009j4, str), 1).show();
                return;
            case 10:
                nh5.a.h("test errlog " + new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS, Locale.ENGLISH).format(new Date()));
                throw null;
            case 11:
                WxaNativeCrashTest.crashForTest();
                return;
            case 12:
                ((c2) ((h3) bv4.n0.c(h3.class))).getClass();
                com.tencent.mm.plugin.performance.watchdogs.b0.A.d(true);
                return;
            case 13:
                new q3(Looper.getMainLooper()).post(new h(this));
                return;
        }
    }
}
