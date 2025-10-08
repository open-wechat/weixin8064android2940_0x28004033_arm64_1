package com.tencent.mm.plugin.collect.model.voice;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class n extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f90777a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, String str) {
        super(str);
        this.f90777a = pVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        p pVar = this.f90777a;
        q qVar = pVar.f90779a;
        if (qVar != null) {
            int i16 = message.what;
            if (i16 == -1) {
                ((j) qVar).a(-203, null);
            } else {
                if (i16 != 0) {
                    return;
                }
                ((j) pVar.f90779a).a(0, message.getData().getByteArray("data"));
            }
        }
    }
}
