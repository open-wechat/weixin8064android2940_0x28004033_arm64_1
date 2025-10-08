package fk;

import com.eclipsesource.mmv8.MultiContextV8;

/* loaded from: classes8.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f230030d;

    public l1(q1 q1Var) {
        this.f230030d = q1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        MultiContextV8 multiContextV8 = this.f230030d.f230090a;
        if (multiContextV8 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("V8DebuggerHelper", "V8DebuggerHelper v8 null\uff0cmultiThread problem!", null);
        } else {
            multiContextV8.debugDestroy();
        }
    }
}
