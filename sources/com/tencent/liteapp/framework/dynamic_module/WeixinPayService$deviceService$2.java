package com.tencent.liteapp.framework.dynamic_module;

import com.tencent.kinda.framework.app.KindaDeviceServiceImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.q;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/tencent/kinda/framework/app/KindaDeviceServiceImpl;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class WeixinPayService$deviceService$2 extends q implements di5.a {
    public static final WeixinPayService$deviceService$2 INSTANCE = new WeixinPayService$deviceService$2();

    public WeixinPayService$deviceService$2() {
        super(0);
    }

    @Override // di5.a
    public final KindaDeviceServiceImpl invoke() {
        return new KindaDeviceServiceImpl();
    }
}
