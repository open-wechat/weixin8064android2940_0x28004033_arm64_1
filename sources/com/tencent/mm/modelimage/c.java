package com.tencent.mm.modelimage;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class c extends q3 {

    /* renamed from: a */
    public final WeakReference f66822a;

    public c(d dVar, Looper looper) {
        super(looper);
        this.f66822a = new WeakReference(dVar);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        d dVar = (d) this.f66822a.get();
        if (dVar != null) {
            dVar.getClass();
            int i16 = message.what;
        }
    }
}
