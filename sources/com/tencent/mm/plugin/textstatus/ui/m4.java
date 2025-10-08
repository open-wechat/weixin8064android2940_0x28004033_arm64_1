package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class m4 {
    public m4(kotlin.jvm.internal.i iVar) {
    }

    public static void a(m4 m4Var, Context context, int i16, String userName, String str, Boolean bool, Long l16, int i17, int i18, int i19, Object obj) {
        int i26 = (i19 & 2) != 0 ? 0 : i16;
        Boolean bool2 = (i19 & 16) != 0 ? Boolean.FALSE : bool;
        Serializable serializable = (i19 & 32) != 0 ? 0L : l16;
        int i27 = (i19 & 64) != 0 ? 0 : i17;
        int i28 = (i19 & 128) != 0 ? 2 : i18;
        m4Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentTransparentActivity", "start() called with: context = " + context + ", userName = " + userName + ", statusId = " + str + " isExpired:" + bool2 + " currScene:" + i27, null);
        if (str == null || str.length() == 0) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) TextStatusCommentTransparentActivity.class);
        intent.putExtra("KEY_USER_NAME", userName);
        intent.putExtra("KEY_STATUS_ID", str == null ? "" : str);
        if (kotlin.jvm.internal.o.b(bool2, Boolean.TRUE)) {
            intent.putExtra("KEY_IS_EXPIRED", bool2.booleanValue());
        } else {
            b64.f fVarR = r44.f0.f341985a.H().r(str);
            intent.putExtra("KEY_IS_EXPIRED", fVarR != null ? fVarR.K0() : true);
        }
        if (serializable == null) {
            serializable = "";
        }
        intent.putExtra("KEY_REF_COMMENT_ID", serializable);
        intent.putExtra("KEY_ACTION", i26);
        intent.putExtra("KEY_CURRENT_SCENE", i27);
        if (context instanceof Activity) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i28));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k((Activity) context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCommentTransparentActivity$Companion", "start", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;II)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusCommentTransparentActivity$Companion", "start", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusCommentTransparentActivity$Companion", "start", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;II)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
