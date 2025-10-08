package w50;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.multitask.j0;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import d05.z;
import java.util.HashSet;
import kotlin.jvm.internal.o;

@cv4.b
/* loaded from: classes9.dex */
public final class j extends w implements i {
    public void aa(Activity activity, HashSet hashSet) {
        o.g(activity, "activity");
        if (hashSet != null) {
            ((j0) n0.c(j0.class)).getClass();
            hashSet.add(MultiTaskUIC.class);
            hashSet.add(i93.c.class);
        }
    }

    public r93.c da(Context context) {
        o.g(context, "context");
        if (!(context instanceof AppCompatActivity)) {
            return null;
        }
        return (r93.c) z.f207384a.a((AppCompatActivity) context).e(MultiTaskUIC.class);
    }

    public void fa(Context context, boolean z16) {
        o.g(context, "context");
        if (context instanceof AppCompatActivity) {
            MultiTaskUIC multiTaskUIC = (MultiTaskUIC) z.f207384a.a((AppCompatActivity) context).e(MultiTaskUIC.class);
            if (multiTaskUIC != null) {
                multiTaskUIC.L3(z16);
            }
        }
    }

    public boolean ga(Context context) {
        o.g(context, "context");
        if (!(context instanceof AppCompatActivity)) {
            return false;
        }
        MultiTaskUIC multiTaskUIC = (MultiTaskUIC) z.f207384a.a((AppCompatActivity) context).e(MultiTaskUIC.class);
        if (multiTaskUIC != null) {
            return multiTaskUIC.M3();
        }
        return false;
    }
}
