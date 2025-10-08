package com.tencent.mm.pluginsdk.model.app;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class e3 implements Runnable {

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.q3 f178644d;

    /* renamed from: e */
    public final String f178645e;

    /* renamed from: f */
    public final int f178646f;

    /* renamed from: g */
    public final String f178647g;

    public e3(com.tencent.mm.sdk.platformtools.q3 q3Var, String str, int i16, String str2) {
        this.f178644d = null;
        this.f178645e = null;
        this.f178646f = 0;
        this.f178647g = null;
        this.f178644d = q3Var;
        this.f178645e = str;
        this.f178646f = i16;
        this.f178647g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2 = this.f178645e;
        if (str2 == null || str2.length() == 0 || (str = this.f178647g) == null || str.length() == 0) {
            return;
        }
        l3 l3Var = new l3(str2, this.f178646f, x8.t0(str));
        Message messageObtain = Message.obtain();
        messageObtain.obj = l3Var;
        this.f178644d.sendMessage(messageObtain);
    }
}
