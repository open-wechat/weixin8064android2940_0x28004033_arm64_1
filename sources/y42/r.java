package y42;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.f3;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class r extends k {

    /* renamed from: h, reason: collision with root package name */
    public Context f429680h;

    /* renamed from: i, reason: collision with root package name */
    public p f429681i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f429683k;

    /* renamed from: j, reason: collision with root package name */
    public String f429682j = "";

    /* renamed from: l, reason: collision with root package name */
    public final Runnable f429684l = new q(this);

    public void A(c75.s0 holder, View jumpView, l0 infoEx, p cache, String str) {
        int i16;
        FinderItem feedObject;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(cache, "cache");
        BaseFinderFeed baseFinderFeed = infoEx.f429616f;
        long id6 = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? 0L : feedObject.getId();
        y("reportExpose", id6, cache);
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        int ext_type = finderJumpInfo.getExt_type();
        int i17 = 1;
        if (ext_type != 1) {
            i17 = 2;
            if (ext_type == 2) {
                i16 = finderJumpInfo.getJumpinfo_type() == 7 ? 3 : 0;
            }
            i17 = i16;
        }
        lf0.g gVar = new lf0.g();
        gVar.h("uxinfo", cache.f429666h);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        f3Var.ef(id6, i17, 1, 0, 0, string, jzVar != null ? jzVar.J3() : null);
    }

    @Override // y42.k, y42.u2
    public void b(l0 infoEx) throws UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.b(infoEx);
        if (this.f429683k) {
            m();
        }
    }

    @Override // y42.k, y42.u2
    public void e(boolean z16, c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.e(z16, holder, jumpView, infoEx);
        String str = infoEx.f429619i;
        this.f429682j = str;
        if (z16) {
            this.f429680h = holder.f20431e;
            k0 k0Var = infoEx.f429618h;
            p pVar = k0Var instanceof p ? (p) k0Var : null;
            this.f429681i = pVar;
            if (pVar != null) {
                A(holder, jumpView, infoEx, pVar, str);
            } else {
                jumpView.removeCallbacks(this.f429684l);
            }
        }
    }

    @Override // y42.k, y42.u2
    public void i(c75.s0 holder, View jumpView, l0 infoEx) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.i(holder, jumpView, infoEx);
        this.f429587b = infoEx;
        this.f429586a = holder;
    }

    @Override // y42.k
    public void m() throws UnsupportedEncodingException {
        StringBuilder sb6 = new StringBuilder("doPreload jumpInfoEx is null=");
        sb6.append(this.f429587b == null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdBaseJumperEventHandler", sb6.toString(), null);
        l0 l0Var = this.f429587b;
        if (l0Var != null) {
            l0Var.f429634x = true;
            b bVar = this instanceof b ? (b) this : null;
            if (bVar != null && l0Var.f429635y == 0 && bVar.f429481n > 0) {
                l0Var.f429635y = (int) Math.abs((SystemClock.uptimeMillis() - bVar.f429481n) / 1000);
            }
            v(l0Var);
            ArrayList arrayList = l0Var.T;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!kotlin.jvm.internal.o.b(((l0) obj).f429607a, l0Var.f429607a)) {
                    arrayList2.add(obj);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdBaseJumperEventHandler", "doPreload: jumpInfoEx.combineJumpInfoList, size=" + arrayList2.size(), null);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                v((l0) it.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // y42.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(c75.s0 r19, android.view.View r20, y42.l0 r21) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.r.s(c75.s0, android.view.View, y42.l0):void");
    }

    @Override // y42.k
    public boolean t() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.L8).getValue()).p()).intValue() == 0;
    }

    @Override // y42.k
    public boolean u() {
        return true;
    }

    public final void v(l0 l0Var) throws UnsupportedEncodingException {
        c75.s0 s0Var;
        Context context;
        String necessary_params;
        String string;
        String string2;
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdBaseJumperEventHandler", "doPreload jumpInfo=" + j42.b0.d(l0Var.f429607a), null);
        FinderJumpInfo finderJumpInfo = l0Var.f429607a;
        int jumpinfo_type = finderJumpInfo.getJumpinfo_type();
        if (jumpinfo_type != 0) {
            if (jumpinfo_type == 1) {
                t2.f429717a.o0(l0Var);
                return;
            }
            if (jumpinfo_type != 2) {
                if (jumpinfo_type != 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAdBaseJumperEventHandler", "[doPreload] not support jumpinfo_type: " + finderJumpInfo.getJumpinfo_type(), null);
                    return;
                }
                NativeInfo native_info = finderJumpInfo.getNative_info();
                Integer numValueOf = native_info != null ? Integer.valueOf(native_info.getNative_type()) : null;
                if (numValueOf == null || numValueOf.intValue() != 17) {
                    StringBuilder sb6 = new StringBuilder("[doPreload] not support native_type: ");
                    NativeInfo native_info2 = finderJumpInfo.getNative_info();
                    sb6.append(native_info2 != null ? Integer.valueOf(native_info2.getNative_type()) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAdBaseJumperEventHandler", sb6.toString(), null);
                    return;
                }
                if (l0Var.f429620j) {
                    return;
                }
                l0Var.f429620j = true;
                t2 t2Var = t2.f429717a;
                int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.M7).getValue()).p()).intValue();
                if ((iIntValue & 3) == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[preloadAdNative] config=" + iIntValue + ", not preload", null);
                    return;
                }
                NativeInfo native_info3 = finderJumpInfo.getNative_info();
                if (native_info3 == null || (necessary_params = native_info3.getNecessary_params()) == null) {
                    necessary_params = "";
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[preloadAdNative] config=" + iIntValue + ", necessaryParams=" + necessary_params, null);
                try {
                    JSONObject jSONObject = new JSONObject(necessary_params);
                    try {
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
                    }
                    String string3 = jSONObject.has("canvas_id") ? jSONObject.getString("canvas_id") : null;
                    long jY = ah0.v.Y(string3);
                    if (jY != 0) {
                        boolean z16 = (iIntValue & 1) == 1;
                        boolean z17 = (iIntValue & 2) == 2;
                        l0Var.f429620j = true;
                        try {
                            string = jSONObject.has("uxinfo") ? jSONObject.getString("uxinfo") : null;
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
                            string = null;
                        }
                        try {
                            string2 = jSONObject.has("canvas_dynamic_info") ? jSONObject.getString("canvas_dynamic_info") : null;
                        } catch (Exception e18) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e18);
                            string2 = null;
                        }
                        ((rq3.t) ((cw3.c0) bv4.n0.c(cw3.c0.class))).da(jY, string, string2, z16, z17);
                        return;
                    }
                    return;
                } catch (JSONException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e19.getMessage(), null);
                    return;
                }
            }
        }
        k0 k0Var = l0Var.f429618h;
        p pVar = k0Var instanceof p ? (p) k0Var : null;
        if (pVar == null || (s0Var = this.f429586a) == null || (context = s0Var.f20431e) == null) {
            return;
        }
        String strX = x(context, pVar.f429665g, pVar.f429666h, l0Var.f429619i);
        t2 t2Var2 = t2.f429717a;
        if (strX == null || strX.length() == 0) {
            StringBuilder sb7 = new StringBuilder("[preloadAdH5] fail, stack:");
            boolean z18 = x8.f182599a;
            sb7.append(new c4());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", sb7.toString(), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.JumperUtils", "[preloadAdH5] url:" + strX, null);
            sj1.b0 b0Var = new sj1.b0();
            b0Var.f356750a = strX;
            b0Var.f356752c = 212;
            ArrayList arrayList = new ArrayList();
            arrayList.add(b0Var);
            ((rj1.c1) ((sj1.f0) rg0.j1.s(sj1.f0.class))).h(arrayList);
        }
        this.f429683k = true;
    }

    public void w() {
    }

    public final String x(Context context, String str, String uxInfo, String str2) throws UnsupportedEncodingException {
        CharSequence charSequenceSubSequence;
        CharSequence charSequenceSubSequence2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        String strEncode = URLEncoder.encode(uxInfo, rv.f32703b);
        int I = str != null ? wk5.n0.I(str, "#", 0, false, 6, null) : -1;
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.N8;
        CharSequence string = "";
        if (!((Boolean) ((o32.g) ((oh5.n) gVar).getValue()).p()).booleanValue() || I <= 0) {
            charSequenceSubSequence = str;
        } else if (str == null || (charSequenceSubSequence = str.subSequence(0, I)) == null) {
            charSequenceSubSequence = "";
        }
        if (!((Boolean) ((o32.g) ((oh5.n) gVar).getValue()).p()).booleanValue() || I <= 0 || str == null || (charSequenceSubSequence2 = str.subSequence(I, str.length())) == null) {
            charSequenceSubSequence2 = "";
        }
        int i16 = 1;
        if (!(charSequenceSubSequence == null || charSequenceSubSequence.length() == 0)) {
            if (!wk5.n0.A(charSequenceSubSequence, "?", false, 2, null)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append((Object) charSequenceSubSequence);
                sb6.append('?');
                string = sb6.toString();
            } else if (wk5.n0.C(charSequenceSubSequence, "?", false, 2, null) || wk5.n0.C(charSequenceSubSequence, "&", false, 2, null)) {
                string = charSequenceSubSequence;
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append((Object) charSequenceSubSequence);
                sb7.append('&');
                string = sb7.toString();
            }
        }
        String str3 = ((Object) string) + "uxinfo=" + strEncode;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        String string2 = jzVar != null ? jzVar.J3().getString(1) : null;
        if (!(string2 == null || string2.length() == 0)) {
            str3 = str3 + "&context_id=" + string2;
        }
        if (kotlin.jvm.internal.o.b(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str2)) {
            i16 = 2;
        } else if (kotlin.jvm.internal.o.b("TWO_FLOW", str2)) {
            i16 = 4;
        } else if (kotlin.jvm.internal.o.b("single_comment", str2)) {
            i16 = 5;
        }
        String str4 = (str3 + "&pos=" + i16) + ((Object) charSequenceSubSequence2);
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdBaseJumperEventHandler", "loadUrl: " + str4, null);
        return str4;
    }

    public final void y(String action, long j16, p cache) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(cache, "cache");
        com.tencent.mm.sdk.platformtools.m2.j("FinderAdBaseJumperEventHandler", action + " feedId:" + ah0.v.t(j16) + ", title:" + ((Object) cache.f429593a) + ", desc:" + ((Object) cache.f429594b) + ", iconUrl:" + cache.f429595c + ", aid:" + cache.f429667i + ", posId:" + cache.f429668j + ", canvasId:" + cache.f429669k + ", uxinfo:" + cache.f429666h, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f A[PHI: r4
  0x007f: PHI (r4v10 int) = (r4v9 int), (r4v12 int) binds: [B:20:0x006e, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(c75.s0 r20, android.view.View r21, y42.l0 r22, y42.p r23, int r24, int r25, java.lang.String r26) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r22
            r3 = r23
            java.lang.String r4 = "holder"
            kotlin.jvm.internal.o.g(r1, r4)
            java.lang.String r4 = "jumpView"
            r5 = r21
            kotlin.jvm.internal.o.g(r5, r4)
            java.lang.String r4 = "infoEx"
            kotlin.jvm.internal.o.g(r2, r4)
            java.lang.String r4 = "cache"
            kotlin.jvm.internal.o.g(r3, r4)
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r4 = r2.f429616f
            r6 = 0
            if (r4 == 0) goto L30
            com.tencent.mm.plugin.finder.storage.FinderItem r4 = r4.getFeedObject()
            if (r4 == 0) goto L30
            long r8 = r4.getId()
            r11 = r8
            goto L31
        L30:
            r11 = r6
        L31:
            java.lang.String r4 = "reportClick"
            r0.y(r4, r11, r3)
            r4 = 2131304498(0x7f092032, float:1.822714E38)
            android.view.View r1 = r1.n(r4)
            com.tencent.mm.plugin.finder.video.FinderVideoLayout r1 = (com.tencent.mm.plugin.finder.video.FinderVideoLayout) r1
            if (r1 == 0) goto L45
            long r6 = r1.getCurrentPosMs()
        L45:
            r4 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r4
            long r6 = r6 / r8
            int r4 = (int) r6
            r6 = 0
            if (r1 == 0) goto L54
            int r1 = r1.getVideoDurationSec()
            r16 = r1
            goto L56
        L54:
            r16 = r6
        L56:
            boolean r1 = r0.f429592g
            if (r1 == 0) goto L5d
            r15 = r16
            goto L5e
        L5d:
            r15 = r4
        L5e:
            java.lang.Class<fk2.f3> r1 = fk2.f3.class
            bv4.m r1 = bv4.n0.c(r1)
            r10 = r1
            fk2.f3 r10 = (fk2.f3) r10
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r1 = r2.f429607a
            int r2 = r1.getExt_type()
            r4 = 1
            if (r2 == r4) goto L7f
            r4 = 2
            if (r2 == r4) goto L75
            r13 = r6
            goto L80
        L75:
            int r1 = r1.getJumpinfo_type()
            r2 = 7
            if (r1 != r2) goto L7f
            r1 = 3
            r13 = r1
            goto L80
        L7f:
            r13 = r4
        L80:
            r14 = 2
            lf0.g r1 = new lf0.g
            r1.<init>()
            java.lang.String r2 = r3.f429666h
            java.lang.String r3 = "uxinfo"
            r1.h(r3, r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            android.content.Context r2 = r21.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            boolean r3 = r2 instanceof com.tencent.mm.ui.MMFragmentActivity
            r4 = 0
            if (r3 == 0) goto Lb5
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2
            d05.z r3 = d05.z.f207384a
            d05.v r2 = r3.a(r2)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r3 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r2 = r2.a(r3)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r2
            goto Lb6
        Lb5:
            r2 = r4
        Lb6:
            if (r2 == 0) goto Lbf
            wq4.al2 r2 = r2.J3()
            r18 = r2
            goto Lc1
        Lbf:
            r18 = r4
        Lc1:
            r17 = r1
            r10.ef(r11, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.r.z(c75.s0, android.view.View, y42.l0, y42.p, int, int, java.lang.String):void");
    }
}
