package da3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.pluginsdk.model.app.t4;
import java.net.URLDecoder;
import wq4.i72;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class h2 {

    /* renamed from: a */
    public static final h2 f209469a = new h2();

    public final void a(Context context, iv0.r wrapper, i72 i72Var, t4 t4Var) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(wrapper, "wrapper");
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = wrapper.f272620t;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
        Bundle bundle = null;
        if (TextUtils.isEmpty(wrapper.f272620t) || mVarG == null || TextUtils.isEmpty(mVarG.field_packageName)) {
            com.tencent.mm.sdk.platformtools.m2.e("MusicUIUtil", "doJumpToAppSongPage do nothing", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MusicUIUtil", "doJumpToAppSongPage launch third party app, package name:%s", mVarG.field_packageName);
        WXMusicVideoObject wXMusicVideoObject = new WXMusicVideoObject();
        wXMusicVideoObject.musicUrl = wrapper.f272616p;
        wXMusicVideoObject.musicDataUrl = wrapper.f272614n;
        String str2 = "";
        if (i72Var == null || (string = i72Var.getString(13)) == null) {
            string = "";
        }
        wXMusicVideoObject.identification = URLDecoder.decode(string);
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXMusicVideoObject);
        wXMediaMessage.sdkVer = Build.SDK_INT;
        if (i72Var != null && (string2 = i72Var.getString(12)) != null) {
            str2 = string2;
        }
        wXMediaMessage.messageExt = URLDecoder.decode(str2);
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        if (vh4Var != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("current_page_biz_info", vh4Var.f412525e);
            bundle2.putString("current_page_source_info", "music_operation_webview");
            bundle = bundle2;
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ma(context, wrapper.f272620t, wXMediaMessage, 0, t4Var, bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(android.content.Context r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, iv0.r r22, wq4.i72 r23, com.tencent.mm.pluginsdk.model.app.t4 r24) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: da3.h2.b(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, iv0.r, wq4.i72, com.tencent.mm.pluginsdk.model.app.t4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.content.Context r5, iv0.r r6, wq4.i72 r7) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "wrapper"
            kotlin.jvm.internal.o.g(r6, r0)
            r0 = 16
            r1 = 0
            if (r7 == 0) goto L15
            java.lang.String r2 = r7.getString(r0)
            goto L16
        L15:
            r2 = r1
        L16:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L33
            java.lang.String r2 = "MusicUIUtil"
            java.lang.String r3 = "use androdiDownloadUrl"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            java.lang.String r6 = r6.f272620t
            if (r7 == 0) goto L2c
            java.lang.String r1 = r7.getString(r0)
        L2c:
            kotlin.jvm.internal.o.d(r1)
            r4.d(r5, r6, r1)
            return
        L33:
            java.lang.String r7 = r6.f272620t
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto L73
            java.lang.String r7 = r6.f272620t
            java.lang.String r0 = "wx5aa333606550dfd5"
            boolean r7 = kotlin.jvm.internal.o.b(r0, r7)
            if (r7 == 0) goto L49
            java.lang.String r7 = "https://y.qq.com/m/download/index.html?channelId=2005000732"
            goto L75
        L49:
            java.lang.String r7 = r6.f272620t
            java.lang.String r0 = "wx8dd6ecd81906fd84"
            boolean r7 = kotlin.jvm.internal.o.b(r0, r7)
            if (r7 == 0) goto L57
            java.lang.String r7 = "https://a.app.qq.com/o/simple.jsp?pkgname=com.netease.cloudmusic"
            goto L75
        L57:
            java.lang.String r7 = r6.f272620t
            java.lang.String r0 = "wx79f2c4418704b4f8"
            boolean r7 = kotlin.jvm.internal.o.b(r0, r7)
            if (r7 == 0) goto L65
            java.lang.String r7 = "https://a.app.qq.com/o/simple.jsp?pkgname=com.kugou.android"
            goto L75
        L65:
            java.lang.String r7 = r6.f272620t
            java.lang.String r0 = "wxc305711a2a7ad71c"
            boolean r7 = kotlin.jvm.internal.o.b(r0, r7)
            if (r7 == 0) goto L73
            java.lang.String r7 = "https://a.app.qq.com/o/simple.jsp?pkgname=cn.kuwo.player"
            goto L75
        L73:
            java.lang.String r7 = ""
        L75:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r0 != 0) goto L81
            java.lang.String r6 = r6.f272620t
            r4.d(r5, r6, r7)
            return
        L81:
            java.lang.String r7 = r6.f272616p
            if (r7 != 0) goto L87
            java.lang.String r7 = r6.f272614n
        L87:
            java.lang.String r6 = r6.f272620t
            kotlin.jvm.internal.o.d(r7)
            r4.d(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: da3.h2.c(android.content.Context, iv0.r, wq4.i72):void");
    }

    public final void d(Context context, String str, String url) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        com.tencent.mm.sdk.platformtools.m2.j("MusicUIUtil", "launch H5 appId: %s, url:%s", str, url);
        if (kotlin.jvm.internal.o.b(str, "wx5aa333606550dfd5")) {
            zi4.f fVar = new zi4.f(context);
            fVar.f445103b = "mmdownloadapp_G5AaIuNdPtZyH1oCL8";
            ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", url);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
