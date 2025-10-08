package com.tencent.mm.openim.model;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ox0.b2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/openim/model/OpenImKefuStartChattingResultReceiver;", "Landroid/os/ResultReceiver;", "ox0/b2", "common-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class OpenImKefuStartChattingResultReceiver extends ResultReceiver {

    /* renamed from: d, reason: collision with root package name */
    public final b2 f68104d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenImKefuStartChattingResultReceiver(Handler handler, b2 callback) {
        super(handler);
        o.g(handler, "handler");
        o.g(callback, "callback");
        this.f68104d = callback;
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i16, Bundle bundle) {
        this.f68104d.a(bundle);
    }
}
