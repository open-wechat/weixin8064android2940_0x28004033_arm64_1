package com.tencent.mm.plugin.performance.watchdogs;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public final class w {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f144339b;

    /* renamed from: d, reason: collision with root package name */
    public static long f144341d;

    /* renamed from: a, reason: collision with root package name */
    public static final w f144338a = new w();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f144340c = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public static long f144342e = 367001600;

    /* renamed from: f, reason: collision with root package name */
    public static final long f144343f = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f144344g = oh5.h.a(v.f144333d);

    public static final String a(w wVar, long j16) {
        wVar.getClass();
        double d16 = 1024;
        String str = String.format("%.02f", Arrays.copyOf(new Object[]{Double.valueOf((j16 / d16) / d16)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }

    public static final void b(w wVar, int i16, long j16, String str) {
        wVar.getClass();
        Context context = a3.f181960a;
        if (!x8.E0(str)) {
            m2.e("MicroMsg.MemoryLimitPublisher", "Check HPROF file failed, filePath is refer to private file.", null);
            return;
        }
        long jL = w6.l(str);
        if (jL == 0) {
            m2.e("MicroMsg.MemoryLimitPublisher", "Check HPROF file failed, file size is zero.", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
        bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
        bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = null;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXFileObject(str));
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        wXMediaMessage.title = strSubstring;
        wXMediaMessage.description = x8.e0(jL);
        req.message = wXMediaMessage;
        req.toBundle(bundle);
        int i17 = SelectConversationUI.f197614v2;
        Intent intent = new Intent(context, (Class<?>) SelectConversationUI.class);
        int i18 = SendAppMessageWrapperUI.C;
        Intent intent2 = new Intent(context, (Class<?>) SendAppMessageWrapperUI.class);
        intent2.putExtras(bundle);
        intent2.putExtra("animation_pop_in", true);
        intent.putExtra("Select_Conv_NextStep", intent2);
        ((rd5.t0) rd5.t0.f344539d).B(new t(context, i16, j16, intent));
    }

    public static final void c(w wVar, String str, s sVar, long j16, String str2) {
        wVar.getClass();
        ql3.f.INSTANCE.c(18573, str, str2, Integer.valueOf(sVar.f144319d), 32, Long.valueOf(j16), com.tencent.mm.sdk.platformtools.z.f182616a, com.tencent.mm.sdk.platformtools.z.f182620e);
    }

    public static final boolean d(long j16, long j17) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!vs4.c.a() && !pg.a.h(iw1.d0.clicfg_memory_watchdog_trigger_dump_hprof_enable, false, false)) {
            m2.j("MicroMsg.MemoryLimitPublisher", "Skip hprof dump and publish: NOT enabled.", null);
            return false;
        }
        if (!pg.d.c()) {
            m2.e("MicroMsg.MemoryLimitPublisher", "skip hprof dump and publish: Matrix NOT installed", null);
            return false;
        }
        if (((com.tencent.matrix.resource.x) pg.d.d().a(com.tencent.matrix.resource.x.class)) != null && ji.c.f280108d) {
            m2.j("MicroMsg.MemoryLimitPublisher", "Skip hprof dump and publish: Matrix is analyzing resources.", null);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f144341d < f144343f) {
            m2.j("MicroMsg.MemoryLimitPublisher", "Skip hprof dump for frequency limit", null);
            return false;
        }
        if (j16 <= f144342e || !f144340c.compareAndSet(false, true)) {
            return false;
        }
        f144341d = jCurrentTimeMillis;
        f144342e += 52428800;
        ((rd5.t0) rd5.t0.f344539d).g(new u(j16));
        return true;
    }
}
