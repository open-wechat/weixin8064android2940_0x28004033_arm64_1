package com.tencent.mm.feature.textstatus;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.ResultReceiver;
import bv4.w;
import com.tencent.mm.plugin.textstatus.ui.TextStatusPreviewFinderActivity;
import com.tencent.mm.sdk.platformtools.m2;
import cv4.b;
import e64.b0;
import e64.j0;
import e64.o0;
import ie0.a;
import ja0.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import p64.y0;
import s44.d1;
import s44.k1;
import wk5.n0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/feature/textstatus/StatusThirdShareFeatureService;", "Lbv4/w;", "Lja0/g0;", "<init>", "()V", "Companion", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
@b
/* loaded from: classes9.dex */
public final class StatusThirdShareFeatureService extends w implements g0 {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/feature/textstatus/StatusThirdShareFeatureService$Companion;", "", "()V", "TAG", "", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    static {
        new Companion(null);
    }

    public void Ba(boolean z16) {
        m2.j("MicroMsg.TextStatusMusicFloatBallUtil", "setTingFloatBallState show: " + z16, null);
        y0.f325513c = z16;
    }

    public void aa(Activity activity, Intent intent, int i16) {
        o.g(activity, "activity");
        o.g(intent, "intent");
        intent.setClass(activity, TextStatusPreviewFinderActivity.class);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.k(activity, arrayList.toArray(), "com/tencent/mm/feature/textstatus/StatusThirdShareFeatureService", "goTextStatusPreviewFinderUIForResult", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public final void da(d1 d1Var) {
        if (d1Var.f218985i == 0) {
            d1Var.f218985i = 5L;
        }
        b0 b0Var = d1Var.f218980d;
        o0 o0Var = b0Var != null ? b0Var.f219018g : null;
        if (o0Var != null) {
            String strD = n54.a.d(o0Var);
            if (strD == null || n0.K(strD)) {
                return;
            }
            if (o0Var.f219266g == null) {
                o0Var.f219266g = new LinkedList();
            }
            if (o0Var.f219266g.size() == 0) {
                LinkedList jumps = o0Var.f219271o.f219052m;
                o.f(jumps, "jumps");
                if (!jumps.isEmpty()) {
                    o0Var.f219266g.addAll(o0Var.f219271o.f219052m);
                    return;
                }
                m2.j("MicroMsg.TextStatus.StatusThirdShare", "preprocess jumpinfos size err null,protect", null);
                LinkedList linkedList = new LinkedList();
                o0Var.f219266g = linkedList;
                j0 j0Var = new j0();
                j0Var.f219189d = "0";
                linkedList.add(j0Var);
            }
        }
    }

    public final void fa(d1 d1Var) {
        b0 b0Var;
        b0 b0Var2;
        o0 o0Var;
        b0 b0Var3;
        o0 o0Var2;
        b0 b0Var4;
        o0 o0Var3;
        StringBuilder sb6 = new StringBuilder("[enterParam] sid:");
        sb6.append((d1Var == null || (b0Var4 = d1Var.f218980d) == null || (o0Var3 = b0Var4.f219018g) == null) ? null : n54.a.d(o0Var3));
        sb6.append(" vinfo:");
        sb6.append((d1Var == null || (b0Var3 = d1Var.f218980d) == null || (o0Var2 = b0Var3.f219018g) == null) ? null : o0Var2.f219267h);
        sb6.append(" iconId:");
        sb6.append((d1Var == null || (b0Var2 = d1Var.f218980d) == null || (o0Var = b0Var2.f219018g) == null) ? null : o0Var.f219264e);
        sb6.append(" mType:");
        sb6.append((d1Var == null || (b0Var = d1Var.f218980d) == null) ? null : Integer.valueOf(b0Var.f219017f));
        sb6.append(" mPath:");
        sb6.append(d1Var != null ? d1Var.f218981e : null);
        m2.j("MicroMsg.TextStatus.StatusThirdShare", sb6.toString(), null);
    }

    public boolean ga(Context context, d1 d1Var) {
        return sa(context, d1Var, null);
    }

    public boolean ma(Activity activity, int i16, d1 d1Var) {
        if (activity == null) {
            return false;
        }
        fa(d1Var);
        if (d1Var != null) {
            da(d1Var);
        }
        k1.f351836a.c(activity, d1Var, i16);
        return true;
    }

    public final boolean sa(Context context, d1 d1Var, ResultReceiver resultReceiver) {
        if (context == null) {
            m2.e("MicroMsg.TextStatus.StatusThirdShare", "setTextStatus context == null", null);
            return false;
        }
        fa(d1Var);
        if (d1Var != null) {
            da(d1Var);
        }
        return k1.f351836a.b(context, d1Var, resultReceiver);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public s44.t0 ya(android.content.Context r7, s44.i1 r8, s44.g1 r9) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService.ya(android.content.Context, s44.i1, s44.g1):s44.t0");
    }
}
