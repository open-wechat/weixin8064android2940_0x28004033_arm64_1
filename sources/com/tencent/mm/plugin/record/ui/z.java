package com.tencent.mm.plugin.record.ui;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class z extends q3 {

    /* renamed from: a */
    public final /* synthetic */ g0 f146393a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(g0 g0Var, Looper looper) {
        super(looper);
        this.f146393a = g0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 1) {
            this.f146393a.notifyDataSetChanged();
        }
    }
}
