package com.tencent.mm.legacy.app;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class s {

    /* renamed from: d, reason: collision with root package name */
    public static s f64517d;

    /* renamed from: a, reason: collision with root package name */
    public final HandlerThread f64518a;

    /* renamed from: b, reason: collision with root package name */
    public final q3 f64519b;

    /* renamed from: c, reason: collision with root package name */
    public final f65.d f64520c;

    public s(String str, int i16) {
        HandlerThread handlerThread = new HandlerThread(str, i16);
        this.f64518a = handlerThread;
        handlerThread.start();
        q3 q3Var = new q3(handlerThread.getLooper());
        this.f64519b = q3Var;
        this.f64520c = new f65.j(new ma5.e(q3Var), str);
    }
}
