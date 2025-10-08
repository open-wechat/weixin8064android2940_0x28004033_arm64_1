package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes.dex */
class ca implements com.tencent.mm.ipcinvoker.k0 {
    private ca() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        return Boolean.valueOf(((mq4.p) bv4.n0.c(mq4.p.class)).startLqtDetailUseCaseInOtherProcess()).booleanValue() ? new IPCBoolean(true) : new IPCBoolean(false);
    }
}
