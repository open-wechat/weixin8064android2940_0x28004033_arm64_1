package com.tencent.mm.plugin.multitask;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.tencent.mm.autogen.events.MulitTaskEvent;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zj;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/multitask/MultiTaskCallBackBroadcast;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MultiTaskCallBackBroadcast extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f141592a = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Activity activity;
        Activity activity2;
        Activity activity3;
        m2.j("MicroMsg.MultiTaskCallBackBroadcast", "MultiTaskCallBackBroadcast onReceive", null);
        if (kotlin.jvm.internal.o.b(intent != null ? intent.getAction() : null, "com.tencent.mm.multitask")) {
            int intExtra = intent.getIntExtra("com.tencent.mm.multitask.ActionCode", 0);
            if (intExtra == 0) {
                WeakReference weakReferenceK = com.tencent.mm.app.x.k();
                if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                    WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                    activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
                }
                if (activity != null) {
                    ((p1) ((l0) bv4.n0.c(l0.class))).getClass();
                    r93.c cVarDa = ((w50.j) ((w50.i) bv4.n0.c(w50.i.class))).da(activity);
                    if (cVarDa != null ? ((MultiTaskUIC) cVarDa).c4(true, 7) : false) {
                        m0 m0VarMa = ((p1) ((l0) bv4.n0.c(l0.class))).ma();
                        Boolean bool = Boolean.FALSE;
                        m0VarMa.j(bool, bool);
                        m2.j("MicroMsg.MultiTaskCallBackBroadcast", "hideMultiTaskFloatBall", null);
                    }
                }
                m2.j("MicroMsg.MultiTaskCallBackBroadcast", "ActionCode_Default, topActivity: " + activity, null);
                return;
            }
            if (intExtra == 1) {
                WeakReference weakReferenceK2 = com.tencent.mm.app.x.k();
                if (weakReferenceK2 == null || (activity2 = (Activity) weakReferenceK2.get()) == null) {
                    WeakReference weakReferenceJ2 = com.tencent.mm.app.x.INSTANCE.j();
                    activity2 = weakReferenceJ2 != null ? (Activity) weakReferenceJ2.get() : null;
                }
                if (activity2 != null && !a3.q()) {
                    MulitTaskEvent mulitTaskEvent = new MulitTaskEvent();
                    mulitTaskEvent.f51848g.f214748c = 4;
                    mulitTaskEvent.b(Looper.getMainLooper());
                }
                m2.j("MicroMsg.MultiTaskCallBackBroadcast", "ActionCode_RefreshData, topActivity: " + activity2, null);
                return;
            }
            if (intExtra != 2) {
                return;
            }
            String stringExtra = intent.getStringExtra("com.tencent.mm.multitask.id");
            int intExtra2 = intent.getIntExtra("com.tencent.mm.multitask.type", 0);
            WeakReference weakReferenceK3 = com.tencent.mm.app.x.k();
            if (weakReferenceK3 == null || (activity3 = (Activity) weakReferenceK3.get()) == null) {
                WeakReference weakReferenceJ3 = com.tencent.mm.app.x.INSTANCE.j();
                activity3 = weakReferenceJ3 != null ? (Activity) weakReferenceJ3.get() : null;
            }
            if (activity3 != null && !a3.q()) {
                MulitTaskEvent mulitTaskEvent2 = new MulitTaskEvent();
                zj zjVar = mulitTaskEvent2.f51848g;
                zjVar.f214748c = 5;
                zjVar.f214746a = stringExtra;
                zjVar.f214747b = intExtra2;
                mulitTaskEvent2.b(Looper.getMainLooper());
            }
            m2.j("MicroMsg.MultiTaskCallBackBroadcast", "ActionCode_DeleteData, topActivity: " + activity3 + ", multiTaskId: " + stringExtra + ", multiTaskType: " + intExtra2, null);
        }
    }
}
