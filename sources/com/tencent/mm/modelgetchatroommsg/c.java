package com.tencent.mm.modelgetchatroommsg;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes7.dex */
public class c implements e {
    public c(f fVar) {
    }

    @Override // com.tencent.mm.modelgetchatroommsg.e
    public void a(int i16, List list) {
        m2.s("MicroMsg.GetChatroomMsgFetcher", "[onFinish] ret:" + i16 + " addSize:" + list.size(), null);
    }
}
