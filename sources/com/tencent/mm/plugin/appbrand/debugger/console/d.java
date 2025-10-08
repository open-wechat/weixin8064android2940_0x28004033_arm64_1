package com.tencent.mm.plugin.appbrand.debugger.console;

import android.content.Context;
import android.os.Parcelable;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcelable[] f73228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Parcelable[] parcelableArr) {
        super(0);
        this.f73228d = parcelableArr;
    }

    @Override // di5.a
    public Object invoke() {
        for (Parcelable parcelable : this.f73228d) {
            ConsoleDebugLogImpl$LogInfo consoleDebugLogImpl$LogInfo = parcelable instanceof ConsoleDebugLogImpl$LogInfo ? (ConsoleDebugLogImpl$LogInfo) parcelable : null;
            if (consoleDebugLogImpl$LogInfo != null) {
                String msg = consoleDebugLogImpl$LogInfo.f73217e;
                int i16 = consoleDebugLogImpl$LogInfo.f73216d;
                if (i16 == 2) {
                    boolean z16 = r0.f73283a;
                    kotlin.jvm.internal.o.g(msg, "msg");
                    if (r0.f73283a) {
                        f0 f0VarA = r0.f73285c.a();
                        f0VarA.getClass();
                        Context context = f0VarA.getContext();
                        Object obj = u3.j.f369215a;
                        f0VarA.a("[V]" + msg + '\n', u3.f.a(context, R.color.FG_2));
                    }
                } else if (i16 == 3) {
                    boolean z17 = r0.f73283a;
                    kotlin.jvm.internal.o.g(msg, "msg");
                    if (r0.f73283a) {
                        f0 f0VarA2 = r0.f73285c.a();
                        f0VarA2.getClass();
                        Context context2 = f0VarA2.getContext();
                        Object obj2 = u3.j.f369215a;
                        f0VarA2.a("[D]" + msg + '\n', u3.f.a(context2, R.color.FG_0));
                    }
                } else if (i16 == 4) {
                    boolean z18 = r0.f73283a;
                    kotlin.jvm.internal.o.g(msg, "msg");
                    if (r0.f73283a) {
                        f0 f0VarA3 = r0.f73285c.a();
                        f0VarA3.getClass();
                        Context context3 = f0VarA3.getContext();
                        Object obj3 = u3.j.f369215a;
                        f0VarA3.a("[I]" + msg + '\n', u3.f.a(context3, R.color.FG_0));
                    }
                } else if (i16 == 5) {
                    boolean z19 = r0.f73283a;
                    kotlin.jvm.internal.o.g(msg, "msg");
                    if (r0.f73283a) {
                        f0 f0VarA4 = r0.f73285c.a();
                        f0VarA4.getClass();
                        Context context4 = f0VarA4.getContext();
                        Object obj4 = u3.j.f369215a;
                        f0VarA4.a("[W]" + msg + '\n', u3.f.a(context4, R.color.Orange_80_CARE));
                    }
                } else if (i16 == 6) {
                    boolean z26 = r0.f73283a;
                    kotlin.jvm.internal.o.g(msg, "msg");
                    if (r0.f73283a) {
                        f0 f0VarA5 = r0.f73285c.a();
                        f0VarA5.getClass();
                        Context context5 = f0VarA5.getContext();
                        Object obj5 = u3.j.f369215a;
                        f0VarA5.a("[E]" + msg + '\n', u3.f.a(context5, R.color.Red_80_CARE));
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
