package t42;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public final class c3 {
    public c3(kotlin.jvm.internal.i iVar) {
    }

    public static final int a(c3 c3Var, Context context) {
        int iB = c3Var.b(context);
        int iC = j3.f361012y[iB];
        if (iC == -1) {
            iC = nk.c(context);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedJumperBubbleObserver", "[getNavigationBarHeight] index:" + iB + " navigationBarHeight:" + iC + ", translationY", null);
        return iC;
    }

    public final int b(Context context) {
        if (oj.Q() && c(context)) {
            return 2;
        }
        return (!oj.Q() || c(context)) ? 0 : 1;
    }

    public final boolean c(Context context) {
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return false;
        }
        return oj.N(activity.getTaskId()) || (oj.O(activity.getContentResolver()) && !activity.isInMultiWindowMode());
    }

    public final void d(c75.s0 holder, String source) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(source, "source");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(j7.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ((j7) c1VarA).G3(holder, new b3(holder, source));
    }
}
