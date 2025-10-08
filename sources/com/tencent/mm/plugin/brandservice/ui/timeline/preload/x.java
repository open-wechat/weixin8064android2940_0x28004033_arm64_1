package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.os.Bundle;
import kotlin.Metadata;
import wq4.df5;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/brandservice/ui/timeline/preload/x;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-brandservice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class x implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Bundle bundle = (Bundle) obj;
        kotlin.jvm.internal.o.g(bundle, "bundle");
        kotlin.jvm.internal.o.g(callback, "callback");
        String string = bundle.getString("uri");
        int i16 = bundle.getInt("funId");
        int i17 = bundle.getInt("reqCmdId");
        int i18 = bundle.getInt("respCmdId");
        String string2 = bundle.getString("reqClassName");
        Class<?> cls = Class.forName(String.valueOf(bundle.getString("respClassName")));
        Object objNewInstance = Class.forName(String.valueOf(string2)).newInstance();
        kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.RequestProtoBuf");
        df5 df5Var = (df5) objNewInstance;
        df5Var.parseFrom(bundle.getByteArray("req"));
        String strValueOf = String.valueOf(string);
        w wVar = new w(callback);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = df5Var;
        Object objNewInstance2 = cls.newInstance();
        kotlin.jvm.internal.o.e(objNewInstance2, "null cannot be cast to non-null type com.tencent.mm.protobuf.BaseProtoBuf");
        lVar.f66575b = (com.tencent.mm.protobuf.f) objNewInstance2;
        lVar.f66576c = strValueOf;
        lVar.f66577d = i16;
        lVar.f66578e = i17;
        lVar.f66579f = i18;
        com.tencent.mm.modelbase.c3.d(lVar.a(), new r(wVar), false);
    }
}
