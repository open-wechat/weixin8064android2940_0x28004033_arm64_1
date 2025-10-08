package com.tencent.mm.modelvideoh265toh264;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import rg0.j1;

/* loaded from: classes.dex */
class i implements k0 {
    private i() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        return new IPCBoolean(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("HEVCTranscodeMediaCodec", 1) == 1);
    }
}
