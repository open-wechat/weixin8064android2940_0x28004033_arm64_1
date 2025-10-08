package k34;

import android.view.View;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class e extends c {
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    @Override // k34.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(org.json.JSONObject r11, com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer r12, int r13) {
        /*
            r10 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invokeImpl:data:"
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r1 = ",viewId:"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.MBBaseUpdateCoverViewJsApi"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            cl0.a r0 = r12.getF64667e()
            if (r0 != 0) goto L39
            java.lang.String r11 = "rootView.getCustomViewContainer() is null"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r11, r2)
            java.lang.String r11 = "coverView is null"
            r10.u(r11)
            return
        L39:
            cl0.a r0 = r12.getF64667e()
            kotlin.jvm.internal.o.d(r0)
            android.view.View r0 = r0.o(r13)
            if (r0 != 0) goto L52
            java.lang.String r11 = "view for this viewId is null"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r11, r2)
            java.lang.String r11 = "fail:view for this viewId is null"
            r10.u(r11)
            return
        L52:
            r3 = 0
            cl0.a r4 = r12.getF64667e()     // Catch: org.json.JSONException -> L75
            kotlin.jvm.internal.o.d(r4)     // Catch: org.json.JSONException -> L75
            float[] r6 = r10.t(r11)     // Catch: org.json.JSONException -> L75
            java.lang.String r12 = "hide"
            boolean r12 = r11.getBoolean(r12)     // Catch: org.json.JSONException -> L6a
            if (r12 == 0) goto L68
            r12 = 4
            goto L6b
        L68:
            r7 = r3
            goto L6c
        L6a:
            r12 = -1
        L6b:
            r7 = r12
        L6c:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE     // Catch: org.json.JSONException -> L75
            r5 = r13
            r8 = r9
            boolean r3 = r4.w(r5, r6, r7, r8, r9)     // Catch: org.json.JSONException -> L75
            goto L7b
        L75:
            java.lang.String r12 = "updateView fail"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r12, r2)
        L7b:
            if (r3 == 0) goto Laa
            boolean r11 = r10.w(r13, r0, r11)
            if (r11 == 0) goto L89
            java.lang.String r12 = ""
            r10.u(r12)
            goto L8f
        L89:
            java.lang.String r12 = "onUpdateView error"
            r10.u(r12)
        L8f:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "update view viewId:"
            r12.<init>(r0)
            r12.append(r13)
            java.lang.String r13 = ", result:"
            r12.append(r13)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r2)
            return
        Laa:
            java.lang.String r11 = "updateView error"
            r10.u(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k34.e.v(org.json.JSONObject, com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer, int):void");
    }

    public boolean w(int i16, View view, JSONObject data) {
        o.g(view, "view");
        o.g(data, "data");
        return true;
    }
}
