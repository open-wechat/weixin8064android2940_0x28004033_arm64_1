package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.text.SpannableString;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.rj;
import com.tencent.mm.sdk.platformtools.w9;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sf2;
import wq4.w92;

/* loaded from: classes.dex */
public final class m5 {

    /* renamed from: a */
    public static final m5 f96902a = new m5();

    /* renamed from: b */
    public static final String f96903b = "https://" + w9.a(R.string.fyt) + "/cgi-bin/readtemplate?t=finder_appeal";

    /* renamed from: c */
    public static WeakReference f96904c;

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(m5 m5Var, Context context, long j16, String str, String objectNonceId, sf2 sf2Var, di5.a aVar, int i16, Object obj) {
        long j17 = (i16 & 2) != 0 ? 0L : j16;
        String exportId = (i16 & 4) != 0 ? "" : str;
        di5.a aVar2 = (i16 & 32) != 0 ? null : aVar;
        m5Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(exportId, "exportId");
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        if (yVar == null) {
            return;
        }
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        k32.z zVar = k32.z.f286074e;
        j5 j5Var = new j5(aVar2, context);
        zVar.getClass();
        w92 w92Var = new w92();
        w92Var.set(0, Long.valueOf(j17));
        w92Var.set(1, 6);
        w92Var.set(2, 0);
        w92Var.set(3, objectNonceId);
        w92Var.set(4, sf2Var);
        w92Var.set(5, exportId);
        k32.u0.n(zVar, yVar, w92Var, j5Var, false, false, 24, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r13 = this;
            java.lang.Class<pp2.f5> r0 = pp2.f5.class
            bv4.m r0 = bv4.n0.c(r0)
            pp2.f5 r0 = (pp2.f5) r0
            dz0.w6 r0 = (dz0.w6) r0
            boolean r0 = r0.Ie()
            if (r0 != 0) goto L11
            return
        L11:
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            com.tencent.mm.storage.y2 r1 = com.tencent.mm.storage.y2.USERINFO_MY_FINDER_ORIGINAL_REDDOT_FLAG2_INT_SYNC
            r2 = 0
            int r0 = r0.r(r1, r2)
            r3 = 1
            if (r0 != r3) goto L25
            r0 = r3
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L29
            return
        L29:
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.Z1
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r4 = 0
            if (r0 == r3) goto L54
            k12.b r0 = k12.b.f285577e
            q12.b r0 = k12.a.v2(r0, r2, r3, r4)
            if (r0 == 0) goto L4e
            int r0 = r0.field_originalEntranceFlag
            if (r0 != r3) goto L4e
            r0 = r3
            goto L4f
        L4e:
            r0 = r2
        L4f:
            if (r0 == 0) goto L52
            goto L54
        L52:
            r0 = r2
            goto L55
        L54:
            r0 = r3
        L55:
            if (r0 != 0) goto L58
            return
        L58:
            k12.b r0 = k12.b.f285577e
            q12.b r0 = k12.a.v2(r0, r2, r3, r4)
            if (r0 == 0) goto L63
            int r0 = r0.field_originalEntranceFlag
            goto L64
        L63:
            r0 = r2
        L64:
            r5 = 2
            if (r0 != r5) goto L68
            r2 = r3
        L68:
            if (r2 == 0) goto L6b
            return
        L6b:
            java.lang.Class<dz0.w6> r0 = dz0.w6.class
            bv4.m r0 = bv4.n0.c(r0)
            dz0.w6 r0 = (dz0.w6) r0
            pp2.z8 r5 = r0.ke()
            wq4.lk2 r6 = new wq4.lk2
            r6.<init>()
            long r7 = nt0.kc.c()
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r6.f404138h = r0
            r0 = 50000(0xc350, float:7.0065E-41)
            r6.f404134d = r0
            r0 = 1000(0x3e8, float:1.401E-42)
            r6.f404135e = r0
            wq4.kr2 r0 = new wq4.kr2
            r0.<init>()
            r0.f403372d = r3
            r0.f403376h = r3
            java.lang.String r2 = "FinderPosterEntrance"
            r0.f403377i = r2
            java.util.LinkedList r2 = r6.f404137g
            r2.add(r0)
            wq4.kr2 r0 = new wq4.kr2
            r0.<init>()
            r0.f403372d = r3
            r0.f403376h = r3
            java.lang.String r2 = "OriginalEntrance"
            r0.f403377i = r2
            java.util.LinkedList r2 = r6.f404137g
            r2.add(r0)
            java.lang.String r7 = "checkInsertOriginalRedDot"
            r8 = 0
            r9 = 1
            r10 = 0
            r11 = 20
            r12 = 0
            pp2.z8.u0(r5, r6, r7, r8, r9, r10, r11, r12)
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r0.x(r1, r2)
            java.lang.String r0 = "Finder.FinderOriginalUtil"
            java.lang.String r1 = "insertOriginalRedDot"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.m5.a():void");
    }

    public final String b(Context context, boolean z16, int i16, long j16) {
        String string;
        kotlin.jvm.internal.o.g(context, "context");
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
        if (bVarT == null || (string = bVarT.D0().getString(23)) == null) {
            string = "";
        }
        if (z16 && !com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return string;
        }
        if (i16 == 2) {
            String string2 = context.getString(R.string.ewb);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (j16 >= 5000) {
            return "";
        }
        String string3 = context.getString(R.string.ew_);
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }

    public final void d(Context context, String str, String str2, String str3, boolean z16) {
        f96904c = new WeakReference(context);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.m9.a(b32.a1.f11528a, context, str, str2, str3, z16, false, false, null, 224, null);
    }

    public final void e(Context context, String feedId, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("objectId", feedId);
        jSONObject.put("status", i16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        d(context, "wxalite17bb73d0180cae18320aefbf49ecd90d", "pages/status/entry", string, true);
    }

    public final void f(Context context, String h5url, String allText, String linkText, TextView descTv, String logTag) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(h5url, "h5url");
        kotlin.jvm.internal.o.g(allText, "allText");
        kotlin.jvm.internal.o.g(linkText, "linkText");
        kotlin.jvm.internal.o.g(descTv, "descTv");
        kotlin.jvm.internal.o.g(logTag, "logTag");
        int I = wk5.n0.I(allText, linkText, 0, false, 6, null);
        int length = linkText.length() + I;
        SpannableString spannableString = new SpannableString(allText);
        if (I >= 0 && length <= allText.length()) {
            spannableString.setSpan(new rj(h5url, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.vo), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_2), false, false, new l5(logTag, context), 24, null), I, length, 17);
        }
        descTv.setText(spannableString);
        descTv.setOnTouchListener(new k5(spannableString, descTv));
    }
}
