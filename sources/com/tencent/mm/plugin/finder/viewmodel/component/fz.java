package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class fz {
    public fz(kotlin.jvm.internal.i iVar) {
    }

    public static /* synthetic */ void e(fz fzVar, Context context, Intent intent, long j16, String str, int i16, int i17, boolean z16, int i18, int i19, Object obj) throws JSONException {
        fzVar.d(context, intent, (i19 & 4) != 0 ? 0L : j16, (i19 & 8) != 0 ? null : str, (i19 & 16) != 0 ? 0 : i16, (i19 & 32) != 0 ? 0 : i17, (i19 & 64) != 0 ? false : z16, (i19 & 128) != 0 ? -1 : i18);
    }

    public final String a(int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('-');
        sb6.append(nt0.kc.c());
        String string = sb6.toString();
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_all_clicktabid_blacklist, "100", true);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReporterUIC", "genClickTabContextId [%s] uiTabIndex[%s] blacklist[%s]", string, i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? Platform.UNKNOWN : "2" : "0" : "3" : "1", strFa);
        try {
            kotlin.jvm.internal.o.d(strFa);
            Iterator it = wk5.n0.a0(strFa, new char[]{';'}, false, 0, 6, null).iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b((String) it.next(), String.valueOf(i16))) {
                    return string;
                }
            }
        } catch (Exception unused) {
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_ALL_CLICK_TAB_CONTEXT_ID_STRING, string);
        return string;
    }

    public final String b(Intent fromIntent, String fromFloatFrameId) throws JSONException {
        kotlin.jvm.internal.o.g(fromIntent, "fromIntent");
        kotlin.jvm.internal.o.g(fromFloatFrameId, "fromFloatFrameId");
        String stringExtra = fromIntent.getStringExtra("key_extra_info");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(fromFloatFrameId)) {
            return stringExtra;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from_float_frame_id", fromFloatFrameId);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(stringExtra);
            jSONObject2.put("from_float_frame_id", fromFloatFrameId);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            return string2;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.o("Finder.FinderReporterUIC", "", th6);
            return stringExtra;
        }
    }

    public final void c(Context context, Intent intent) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        e(this, context, intent, 0L, null, 0, 0, false, 0, 252, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.content.Context r19, android.content.Intent r20, long r21, java.lang.String r23, int r24, int r25, boolean r26, int r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.fz.d(android.content.Context, android.content.Intent, long, java.lang.String, int, int, boolean, int):void");
    }

    public final jz f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (!(context instanceof MMFragmentActivity)) {
            return null;
        }
        return (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
    }
}
