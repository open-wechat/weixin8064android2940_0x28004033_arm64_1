package com.tencent.luggage.sdk.launching;

import android.os.Parcelable;
import android.util.Log;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "R", "Landroid/os/Parcelable;", StateEvent.Name.MESSAGE, "Lcom/tencent/luggage/sdk/launching/OnWXAppResultXPCMessage;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class d<InputType, ResultType> implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d f29126a = new d();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        OnWXAppResultXPCMessage onWXAppResultXPCMessage = (OnWXAppResultXPCMessage) obj;
        IPCVoid iPCVoid = IPCVoid.f64407d;
        if (onWXAppResultXPCMessage != null) {
            try {
                Parcelable parcelable = onWXAppResultXPCMessage.f29119f;
                m2.j("MicroMsg.OnWXAppResultEventSender", "IPCSyncInvokeTask publish event, " + parcelable, null);
                OnWXAppResultLocalEvent onWXAppResultLocalEvent = new OnWXAppResultLocalEvent();
                onWXAppResultLocalEvent.f29112g = onWXAppResultXPCMessage.f29117d;
                onWXAppResultLocalEvent.f29113h = onWXAppResultXPCMessage.f29118e;
                onWXAppResultLocalEvent.f29114i = parcelable;
                onWXAppResultLocalEvent.e();
            } catch (Exception e16) {
                m2.e("MicroMsg.OnWXAppResultEventSender", "IPCSyncInvokeTask error, " + Log.getStackTraceString(e16), null);
            }
        }
        return iPCVoid;
    }
}
