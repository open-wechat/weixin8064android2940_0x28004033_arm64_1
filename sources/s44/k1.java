package s44;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.R;
import com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2;
import com.tencent.mm.plugin.textstatus.ui.TextStatusEditActivity;
import com.tencent.mm.plugin.textstatus.ui.TextStatusTransparentActivity;
import com.tencent.mm.plugin.textstatus.ui.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class k1 {

    /* renamed from: a */
    public static final k1 f351836a = new k1();

    public final void a(Context context) {
        ((rd5.t0) rd5.t0.f344539d).B(new j1(context));
        f64.o.f(f64.o.f226133a, 61L, null, null, 0L, null, 0L, 62, null);
    }

    public final boolean b(Context context, d1 d1Var, ResultReceiver resultReceiver) {
        if (context == null) {
            m2.e("MicroMsg.TextStatusSetter", "setTextStatus context == null", null);
            return false;
        }
        d1 d1Var2 = d1Var == null ? new d1() : d1Var;
        o1.a(d1Var2);
        if (!r1.f()) {
            int i16 = TextStatusTransparentActivity.f163762h;
            Intent intent = new Intent(context, (Class<?>) TextStatusTransparentActivity.class);
            boolean z16 = context instanceof Activity;
            if (!z16) {
                intent.addFlags(268435456);
            }
            intent.putExtra("SET_TEXT_PARAMS", d1Var2.toByteArray());
            intent.putExtra("CALLBACK", resultReceiver);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusTransparentActivity$Companion", "start", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/SetStatusParam;Landroid/os/ResultReceiver;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/textstatus/ui/TextStatusTransparentActivity$Companion", "start", "(Landroid/content/Context;Lcom/tencent/mm/plugin/textstatus/api/SetStatusParam;Landroid/os/ResultReceiver;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            Activity activity = z16 ? (Activity) context : null;
            if (activity != null) {
                activity.overridePendingTransition(0, 0);
            }
            return false;
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("xlab");
        if (!(d1Var != null && d1Var.f218992s == 1) && r44.f0.f341985a.P()) {
            m2.j("MicroMsg.TextStatusSetter", "setTextStatus: failed, reachLocalPostCountLimit", null);
            a(context);
            return false;
        }
        p64.i.a().O(1);
        if (d1Var2.f218994u) {
            String str = d1Var2.f218981e;
            if (x8.K0(str)) {
                o1.c(d1Var2, resultReceiver, "", 0, 0);
            } else {
                ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(str, new m1(new n1(d1Var2, resultReceiver)));
            }
            return true;
        }
        if (!o1.b(d1Var2)) {
            TextStatusEditActivity.f163629p2.a(context, d1Var2, false, false, resultReceiver);
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putByteArray("SET_TEXT_PARAMS", d1Var2.toByteArray());
        bundle.putParcelable("CALLBACK", resultReceiver);
        if (p64.i.a().B()) {
            TextStatusDoWhatActivityV2.f163595w1.a(context, bundle, null);
        } else {
            TextStatusDoWhatActivity.D.a(context, bundle, null);
        }
        return true;
    }

    public final boolean c(Activity activity, d1 d1Var, int i16) {
        if (activity == null) {
            return false;
        }
        d1 d1Var2 = d1Var == null ? new d1() : d1Var;
        o1.a(d1Var2);
        if (!r1.f()) {
            int i17 = TextStatusTransparentActivity.f163762h;
            Intent intent = new Intent(activity, (Class<?>) TextStatusTransparentActivity.class);
            intent.putExtra("SET_TEXT_PARAMS", d1Var2.toByteArray());
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusTransparentActivity$Companion", "startForResult", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/textstatus/api/SetStatusParam;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            activity.overridePendingTransition(0, 0);
            return false;
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("xlab");
        if (!(d1Var != null && d1Var.f218992s == 1) && r44.f0.f341985a.P()) {
            m2.j("MicroMsg.TextStatusSetter", "setTextStatusForResult: failed, reachLocalPostCountLimit", null);
            a(activity);
            return false;
        }
        p64.i.a().O(1);
        if (o1.b(d1Var2)) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("SET_TEXT_PARAMS", d1Var2.toByteArray());
            if (p64.i.a().B()) {
                TextStatusDoWhatActivityV2.f163595w1.a(activity, bundle, Integer.valueOf(i16));
            } else {
                TextStatusDoWhatActivity.D.a(activity, bundle, Integer.valueOf(i16));
            }
            return true;
        }
        h7 h7Var = TextStatusEditActivity.f163629p2;
        m2.j("MicroMsg.TextStatus.TextStatusEditActivity", "startForResult: enterSource=" + Long.valueOf(d1Var2.f218985i) + ", reqCode=" + i16, null);
        Intent intent2 = new Intent(activity, (Class<?>) TextStatusEditActivity.class);
        intent2.putExtra("SET_TEXT_PARAMS", d1Var2.toByteArray());
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$Companion", "startForResult", "(Landroid/app/Activity;Lcom/tencent/mm/plugin/textstatus/api/SetStatusParam;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        activity.overridePendingTransition(R.anim.df, R.anim.p);
        return true;
    }
}
