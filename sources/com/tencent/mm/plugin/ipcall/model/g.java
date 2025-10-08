package com.tencent.mm.plugin.ipcall.model;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class g {

    /* renamed from: d */
    public static g f133995d;

    /* renamed from: a */
    public boolean f133996a = false;

    /* renamed from: b */
    public final ArrayList f133997b = new ArrayList();

    /* renamed from: c */
    public final q3 f133998c = new e(this, Looper.getMainLooper());

    public void a(f fVar, boolean z16) {
        if (fVar != null) {
            this.f133997b.add(fVar);
        }
        if (this.f133996a) {
            return;
        }
        System.currentTimeMillis();
        if (bz2.b.f18723b.size() == 0 || !z16) {
            System.currentTimeMillis();
            ArrayList arrayListB = bz2.b.b();
            System.currentTimeMillis();
            q3 q3Var = this.f133998c;
            Message messageObtainMessage = q3Var.obtainMessage();
            messageObtainMessage.obj = arrayListB;
            q3Var.sendMessage(messageObtainMessage);
            this.f133996a = true;
        }
    }
}
