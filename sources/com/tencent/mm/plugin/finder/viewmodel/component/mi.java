package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.wxmm.v2helper;

/* loaded from: classes2.dex */
public final class mi implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f127110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y42.l0 f127111e;

    public mi(Context context, y42.l0 l0Var) {
        this.f127110d = context;
        this.f127111e = l0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        y42.n nVar = y42.n.f429654a;
        Context context = this.f127110d;
        kotlin.jvm.internal.o.g(context, "context");
        y42.l0 infoEx = this.f127111e;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        y42.n.d(nVar, context, null, "feed_jumpicon_halfscreenleave", 1, infoEx, 0, 1, null, null, null, v2helper.EMethodAudioRecordAction, null);
    }
}
