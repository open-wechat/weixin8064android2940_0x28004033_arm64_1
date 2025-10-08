package np2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a8;
import kotlin.jvm.internal.o;
import pp2.i9;
import wq4.al2;

/* loaded from: classes.dex */
public abstract class c {
    public static final int a(Context context) {
        o.g(context, "<this>");
        return context.getResources().getDimensionPixelOffset(R.dimen.dv);
    }

    public static Intent b(Context context, Class activityCls, Intent intent, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            intent = null;
        }
        if ((i16 & 8) != 0) {
            z16 = true;
        }
        if ((i16 & 16) != 0) {
            z17 = false;
        }
        o.g(context, "context");
        o.g(activityCls, "activityCls");
        if (intent == null) {
            intent = new Intent();
        }
        c(context, intent);
        Intent intent2 = !(context instanceof Activity) ? intent : null;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        Intent intent3 = z16 ? intent : null;
        if (intent3 != null) {
            intent3.addFlags(67108864);
        }
        Intent intent4 = z17 ? intent : null;
        if (intent4 != null) {
            intent4.addFlags(536870912);
        }
        intent.setClass(context, activityCls);
        return intent;
    }

    public static final void c(Context context, Intent newIntent) {
        o.g(context, "<this>");
        o.g(newIntent, "newIntent");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            String stringExtra = activity.getIntent().getStringExtra("KEY_FINDER_USERNAME_SELF");
            if (stringExtra == null) {
                stringExtra = "";
            }
            m2.j("FinderContext", "fillMultiUserToIntent: activity=" + context + ", intentUsername=" + stringExtra, null);
            if (stringExtra.length() > 0) {
                newIntent.putExtra("KEY_FINDER_USERNAME_SELF", stringExtra);
            }
        }
    }

    public static final al2 d(Context context) {
        o.g(context, "<this>");
        return ((a8) ((i9) n0.c(i9.class))).aa(context);
    }

    public static final String e(Context context) {
        o.g(context, "<this>");
        return ((k00.f) ((l00.e) n0.c(l00.e.class))).sa(context);
    }

    public static final String f(al2 al2Var) {
        String string = al2Var != null ? al2Var.getString(18) : null;
        if (!(string == null || string.length() == 0)) {
            return string;
        }
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        return e(context);
    }
}
