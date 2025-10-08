package nz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.pluginsdk.ui.tools.p3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;
import dl.ej;
import dl.s2;
import java.util.List;
import tw4.u7;

/* loaded from: classes6.dex */
public final class s0 extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public p3 f315743d;

    /* renamed from: e, reason: collision with root package name */
    public ra1.z0 f315744e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f315745f;

    /* renamed from: g, reason: collision with root package name */
    public final List f315746g;

    /* renamed from: h, reason: collision with root package name */
    public final List f315747h;

    /* renamed from: i, reason: collision with root package name */
    public final List f315748i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f315746g = ph5.c0.i(new m0("fts_template", ".zip", R.string.bqr, 25, false, false, 48, null), new m0("fts_template", ".7z", R.string.bqr, 25, false, false, 48, null), new m0("was_template", ".zip", R.string.br6, 26, false, false, 48, null), new m0("fts_feature", ".zip", R.string.bqq, 27, false, false, 48, null), new m0("wrd_template", ".zip", R.string.bqo, 28, false, false, 48, null), new m0("pardus", ".zip", R.string.bqy, 212, false, false, 48, null), new m0("box_template", ".zip", R.string.bqm, 210, false, false, 48, null), new m0("box_flight_number", ".txt", R.string.bqn, 211, false, false, 48, null), new m0("popup_scan", ".zip", R.string.bqz, 213, false, false, 48, null), new m0("fs_kw_main", ".zip", R.string.bqt, 215, false, false, 48, null), new m0("73.1.data", "", R.string.bqt, 215, false, false, 48, null), new m0("tsc", ".zip", R.string.f47018br1, 216, false, false, 48, null), new m0("ocr", ".zip", R.string.bqu, 218, false, false, 48, null), new m0("mv_default_video", ".zip", R.string.bqv, 219, false, false, 48, null), new m0("mv_transition", ".zip", R.string.bqx, TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, false, false, 48, null), new m0("mv_app_icon", ".zip", R.string.bqw, 222, false, false, 48, null), new m0("TextState", ".zip", R.string.f47021br4, 220, false, false, 48, null), new m0("ftshotsearch", ".zip", R.string.bqs, 223, false, false, 48, null), new m0("webcompt", ".wcpkg", R.string.br5, x61.a1.CTRL_INDEX, false, false, 48, null), new m0("esc", ".zip", R.string.bqp, la.CTRL_INDEX, false, false, 48, null), new m0("biztestcase", ".zip", R.string.bql, 233, false, false, 48, null), new m0("selecttext", ".zip", R.string.f47017br0, 234, false, false, 48, null), new m0("runtime_package", ".zip", R.string.br7, 239, false, false, 48, null), new m0("pinusruntime", ".zip", R.string.br7, 239, false, false, 48, null), new m0("xwebruntime", ".zip", R.string.br7, 239, false, false, 48, null));
        this.f315747h = ph5.c0.i(new m0("webtimeline", ".wspkg", R.string.bqj, 224, false, true, 16, null), new m0(oa.b.INDEX, ".wspkg", R.string.bqk, 225, false, true, 16, null), new m0("basic", ".wspkg", R.string.bqj, com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX, false, true, 16, null), new m0("wx9e221f7828fa7482", ".wspkg", R.string.bqk, 227, false, true, 16, null), new m0("wx2f3fb5db9f226462", ".wspkg", R.string.bqj, x61.z0.CTRL_INDEX, false, true, 16, null), new m0("wxe208ce76dfa39515", ".wspkg", R.string.bqk, x61.b0.CTRL_INDEX, false, true, 16, null), new m0("wxf337cbaa27790mb2", ".wspkg", R.string.f47020br3, 235, false, true, 16, null));
        this.f315748i = ph5.c0.i(new m0("MagicBrandService", ".wspkg", R.string.bqk, 237, true, true), new m0("MagicEcsTimeline", ".wspkg", R.string.nbx, 248, true, true), new m0("MagicAdPublicService", ".wspkg", R.string.f47019br2, i6.CTRL_INDEX, true, true), new m0("MagicEcsPublicService", ".wspkg", R.string.nbw, mc.CTRL_INDEX, true, true), new m0("MagicAdBrandService", ".wspkg", R.string.bqk, 238, true, true), new m0("MagicFinderCard", ".wspkg", R.string.bqk, 240, true, true), new m0("MagicEmojiCocos", ".wspkg", R.string.bqk, 245, true, true), new m0("MagicSclNativeDemo", ".wspkg", R.string.ldf, 241, true, true), new m0("MagicAdPlayableBasic", ".wspkg", R.string.lde, 242, true, true), new m0("MagicNewAdPlayableBasic", ".wspkg", R.string.mft, 246, true, true), new m0("MagicGameLoading", ".wspkg", R.string.ldd, 243, true, true), new m0("MagicBrushDemo", ".wspkg", R.string.nbz, 250, true, true));
    }

    public final void I3() throws Throwable {
        String str;
        boolean z16;
        jy4.e eVarN3 = N3();
        if (eVarN3 == null || (str = eVarN3.E) == null) {
            return;
        }
        String targetDir = vj0.b.D() + "biztest/";
        kotlin.jvm.internal.o.g(targetDir, "targetDir");
        try {
            if (!w6.k(targetDir)) {
                w6.v(targetDir);
            }
            w6.h(targetDir + "");
            w6.R(str, targetDir);
            z16 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachApplyToUIC", "performFileOperation error: " + e16.getMessage(), null);
            z16 = false;
        }
        if (z16) {
            O3("Done");
        }
    }

    public final void J3(boolean z16) {
        String str;
        boolean z17;
        jy4.e eVarN3 = N3();
        if (eVarN3 == null || (str = eVarN3.E) == null) {
            return;
        }
        String targetDir = vj0.b.D() + "jsengine/pkg/";
        String str2 = z16 ? "webtimeline.wspkg" : "index.wspkg";
        kotlin.jvm.internal.o.g(targetDir, "targetDir");
        try {
            if (!w6.k(targetDir)) {
                w6.v(targetDir);
            }
            String strConcat = targetDir.concat(str2);
            w6.h(strConcat);
            w6.c(str, strConcat);
            z17 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachApplyToUIC", "performFileOperation error: " + e16.getMessage(), null);
            z17 = false;
        }
        if (z17) {
            O3("Done");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachApplyToUIC", "applyToCanvas failed", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K3(int i16, int i17) {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent;
        jy4.e eVarN3 = N3();
        String str = (8 & 4) == 0 ? eVarN3 != null ? eVarN3.E : null : null;
        if ((8 & 8) != 0) {
            LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent = new LocalCheckResUpdateCacheFileEvent();
            ej ejVar = localCheckResUpdateCacheFileEvent.f51827g;
            ejVar.f212721a = i16;
            ejVar.f212722b = i17;
            ejVar.f212723c = str;
            checkResUpdateCacheFileEvent = localCheckResUpdateCacheFileEvent;
        } else {
            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent2 = new CheckResUpdateCacheFileEvent();
            s2 s2Var = checkResUpdateCacheFileEvent2.f51400g;
            s2Var.f214046a = i16;
            s2Var.f214047b = i17;
            s2Var.f214048c = str;
            checkResUpdateCacheFileEvent = checkResUpdateCacheFileEvent2;
        }
        checkResUpdateCacheFileEvent.e();
        O3("apply to mv");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:20:0x0071, B:22:0x0077, B:23:0x007a), top: B:39:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L3(java.lang.String r11) throws java.lang.Throwable {
        /*
            r10 = this;
            jy4.e r0 = r10.N3()
            java.lang.String r1 = "MicroMsg.File.AppAttachApplyToUIC"
            r2 = 0
            if (r0 == 0) goto Lc9
            java.lang.String r0 = r0.E
            if (r0 == 0) goto Lc9
            java.lang.Class<com.tencent.mm.plugin.magicbrush.j4> r3 = com.tencent.mm.plugin.magicbrush.j4.class
            bv4.m r3 = bv4.n0.c(r3)
            com.tencent.mm.plugin.magicbrush.j4 r3 = (com.tencent.mm.plugin.magicbrush.j4) r3
            com.tencent.mm.plugin.magicbrush.t6 r3 = (com.tencent.mm.plugin.magicbrush.t6) r3
            java.lang.String r3 = r3.ga()
            java.lang.String r4 = "mbpkgs/"
            java.lang.String r3 = r3.concat(r4)
            r4 = 1
            r5 = 0
            if (r11 == 0) goto L3c
            int r6 = r11.length()
            if (r6 <= 0) goto L2d
            r6 = r4
            goto L2e
        L2d:
            r6 = r5
        L2e:
            if (r6 == 0) goto L31
            goto L32
        L31:
            r11 = r2
        L32:
            if (r11 == 0) goto L3c
            java.lang.String r6 = ".wspkg"
            java.lang.String r11 = r11.concat(r6)
            if (r11 != 0) goto L6b
        L3c:
        */
        //  java.lang.String r11 = ".*/"
        /*
            java.util.regex.Pattern r11 = java.util.regex.Pattern.compile(r11)
            java.lang.String r6 = "compile(...)"
            kotlin.jvm.internal.o.f(r11, r6)
            java.util.regex.Matcher r11 = r11.matcher(r0)
            java.lang.String r7 = ""
            java.lang.String r11 = r11.replaceAll(r7)
            java.lang.String r8 = "replaceAll(...)"
            kotlin.jvm.internal.o.f(r11, r8)
            java.lang.String r9 = ".*_"
            java.util.regex.Pattern r9 = java.util.regex.Pattern.compile(r9)
            kotlin.jvm.internal.o.f(r9, r6)
            java.util.regex.Matcher r11 = r9.matcher(r11)
            java.lang.String r11 = r11.replaceAll(r7)
            kotlin.jvm.internal.o.f(r11, r8)
        L6b:
            java.lang.String r6 = "targetDir"
            kotlin.jvm.internal.o.g(r3, r6)
            boolean r6 = com.tencent.mm.vfs.w6.k(r3)     // Catch: java.lang.Exception -> L85
            if (r6 != 0) goto L7a
            com.tencent.mm.vfs.w6.v(r3)     // Catch: java.lang.Exception -> L85
        L7a:
            java.lang.String r3 = r3.concat(r11)     // Catch: java.lang.Exception -> L85
            com.tencent.mm.vfs.w6.h(r3)     // Catch: java.lang.Exception -> L85
            com.tencent.mm.vfs.w6.c(r0, r3)     // Catch: java.lang.Exception -> L85
            goto L9d
        L85:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "performFileOperation error: "
            r3.<init>(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r2)
            r4 = r5
        L9d:
            if (r4 == 0) goto Lb9
            r0 = 46
            r3 = 2
            boolean r5 = wk5.n0.z(r11, r0, r5, r3, r2)
            if (r5 == 0) goto Lb9
            java.lang.Class<x33.i> r5 = x33.i.class
            bv4.m r5 = bv4.n0.c(r5)
            x33.i r5 = (x33.i) r5
            java.lang.String r11 = wk5.n0.n0(r11, r0, r2, r3, r2)
            w33.e r5 = (w33.e) r5
            r5.Sa(r11)
        Lb9:
            if (r4 == 0) goto Lc1
            java.lang.String r11 = "Done"
            r10.O3(r11)
            goto Lc6
        Lc1:
            java.lang.String r11 = "applyToWXACanvas failed"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r11, r2)
        Lc6:
            oh5.f0 r11 = oh5.f0.f319900a
            goto Lca
        Lc9:
            r11 = r2
        Lca:
            if (r11 != 0) goto Ld1
            java.lang.String r11 = "getAppAttachInfo is null"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r11, r2)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nz4.s0.L3(java.lang.String):void");
    }

    public final void M3() {
        String str;
        boolean z16;
        jy4.e eVarN3 = N3();
        if (eVarN3 == null || (str = eVarN3.E) == null) {
            return;
        }
        String targetDir = vj0.b.D() + "webcompt_debug/jsapi/";
        kotlin.jvm.internal.o.g(targetDir, "targetDir");
        try {
            if (!w6.k(targetDir)) {
                w6.v(targetDir);
            }
            String str2 = targetDir + "webcompt.wcpkg";
            w6.h(str2);
            w6.c(str, str2);
            z16 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachApplyToUIC", "performFileOperation error: " + e16.getMessage(), null);
            z16 = false;
        }
        if (z16) {
            O3("Done");
        }
    }

    public final jy4.e N3() {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            return (jy4.e) fVarD3.getState();
        }
        return null;
    }

    public final void O3(String str) {
        u7.makeText(a3.f181960a, str, 1).show();
    }
}
