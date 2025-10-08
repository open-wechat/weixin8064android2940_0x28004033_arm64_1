package tl3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSettingsUI;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import yq4.l0;

/* loaded from: classes9.dex */
public final class s {
    public s(kotlin.jvm.internal.i iVar) {
    }

    public static void a(s sVar, Activity context, int i16, String username, int i17, boolean z16, cm3.i iVar, int i18, Object obj) {
        if ((i18 & 16) != 0) {
            z16 = false;
        }
        boolean z17 = z16;
        if ((i18 & 32) != 0) {
            iVar = null;
        }
        cm3.i iVar2 = iVar;
        sVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((xo2.f) ((yp2.b) zVar.a((AppCompatActivity) context).c(yp2.b.class))).B3(7, new l(i16, i17, username, iVar2, context, z17));
    }

    public final void b(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        intent.putExtra("ringtone_channel", i16);
        intent.setClass(context, RingtoneSettingsUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/PluginRingtone$Companion", "enterRingtoneSettingUI", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/ringtone/PluginRingtone$Companion", "enterRingtoneSettingUI", "(Landroid/content/Context;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final Object c(int i16, int i17, l0 l0Var, int i18, int i19, String str, String str2, Continuation continuation) {
        String str3;
        int i26 = l0Var.f438770d;
        em3.h hVar = em3.h.f222118a;
        if (i26 != 2) {
            yq4.e0 e0Var = l0Var.f438773g;
            return e0Var != null ? hVar.b(i16, i17, 0L, "", i18, i19, str, e0Var.f438716d, str2, continuation) : new ch0.i(false, null, 2, null);
        }
        yq4.f fVar = l0Var.f438774h;
        if (fVar != null) {
            return (fVar == null || (str3 = fVar.f438719e) == null) ? new ch0.i(false, null, 2, null) : hVar.b(i16, i17, fVar.f438718d, str3, i18, i19, str, (128 & 128) != 0 ? 0 : 0, (128 & 256) != 0 ? "" : str2, continuation);
        }
        return new ch0.i(false, null, 2, null);
    }

    public final Object d(int i16, int i17, l0 l0Var, int i18, int i19, int i26, String str, Continuation continuation) {
        String str2;
        int i27 = l0Var.f438770d;
        em3.h hVar = em3.h.f222118a;
        if (i27 != 2) {
            yq4.e0 e0Var = l0Var.f438773g;
            return e0Var != null ? hVar.d(i16, i17, e0Var.f438716d, 0L, "", i18, i19, i26, str, continuation) : new ch0.i(false, null, 2, null);
        }
        yq4.f fVar = l0Var.f438774h;
        if (fVar != null) {
            return (fVar == null || (str2 = fVar.f438719e) == null) ? new ch0.i(false, null, 2, null) : hVar.d(i16, i17, 0, fVar.f438718d, str2, i18, i19, i26, str, continuation);
        }
        return new ch0.i(false, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0241  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(cm3.i r18, java.lang.String r19, boolean r20, java.lang.String r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tl3.s.e(cm3.i, java.lang.String, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
