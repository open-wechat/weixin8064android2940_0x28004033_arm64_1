package com.tencent.mm.pluginsdk.ui.tools;

import android.os.Message;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class d4 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ e4 f181129a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(e4 e4Var, ee5.b bVar, i4 i4Var) {
        super(bVar);
        this.f181129a = e4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Object obj = message.obj;
        e4 e4Var = this.f181129a;
        if (obj == null) {
            e4Var.getClass();
            return;
        }
        LinkedList linkedList = e4Var.f181146b;
        if (linkedList.size() < e4Var.f181145a) {
            linkedList.add(obj);
        }
    }
}
