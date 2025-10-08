package com.tencent.mm.plugin.finder.shortcuts;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import bl2.p;
import bv4.m;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.w1;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pp2.b8;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/shortcuts/FinderShortcutReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class FinderShortcutReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Context contextB;
        m2.j("FinderShortcutReceiver", "onReceive: " + intent, null);
        m mVarC = n0.c(p.class);
        o.f(mVarC, "getService(...)");
        p pVar = (p) mVarC;
        w1 w1Var = w1.f97146a;
        WeakReference weakReference = w1.f97148c;
        if (weakReference == null || (contextB = (Activity) weakReference.get()) == null) {
            m mVarC2 = n0.c(b8.class);
            o.f(mVarC2, "getService(...)");
            Set enterFinderActivity = ((l3) ((b8) mVarC2)).f118686s;
            o.f(enterFinderActivity, "enterFinderActivity");
            contextB = (Activity) ph5.n0.h0(enterFinderActivity);
        }
        if (contextB == null) {
            contextB = w1Var.b();
        }
        pVar.ga(contextB);
    }
}
