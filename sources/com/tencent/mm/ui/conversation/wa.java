package com.tencent.mm.ui.conversation;

import android.os.Message;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class wa extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gb f195276a;

    public wa(gb gbVar) {
        this.f195276a = gbVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        gb gbVar = this.f195276a;
        r3 r3Var = gbVar.f194820e;
        if (r3Var != null) {
            ConcurrentHashMap concurrentHashMap = r3Var.f195175y;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
                r3Var.N = true;
            }
            gbVar.f194820e.notifyDataSetChanged();
        }
    }
}
