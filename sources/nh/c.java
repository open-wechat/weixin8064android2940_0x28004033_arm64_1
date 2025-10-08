package nh;

import android.os.Process;
import android.text.TextUtils;
import com.tencent.matrix.hook.junwind.JUnwindJni;
import com.tencent.wxperf.thread.ThreadInspect;

/* loaded from: classes11.dex */
public final class c extends dh.s {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.g f311206a = oh5.h.b(oh5.i.f319903d, b.f311202d);

    public static final boolean e(String stack) {
        kotlin.jvm.internal.o.g(stack, "stack");
        if (wk5.i0.w(stack, "Java ", false) || wk5.i0.w(stack, "Java\n", false)) {
            return true;
        }
        return dh.j0.f211381g.a(stack, 3);
    }

    public static final boolean f(String stack) {
        kotlin.jvm.internal.o.g(stack, "stack");
        if (wk5.i0.w(stack, "Native ", false) || wk5.i0.w(stack, "Native\n", false)) {
            return true;
        }
        return dh.j0.f211381g.b(stack, 3);
    }

    @Override // dh.s
    public String a(int i16) {
        String strA = super.a(i16);
        if (!TextUtils.isEmpty(strA)) {
            kotlin.jvm.internal.o.d(strA);
            return d("Java", strA);
        }
        if (JUnwindJni.e(false, 1, null)) {
            String strF = JUnwindJni.f(i16, null, false, null, 14, null);
            if (!TextUtils.isEmpty(strF)) {
                kotlin.jvm.internal.o.d(strF);
                return d("Java", strF);
            }
        }
        if (!ThreadInspect.init()) {
            return "";
        }
        String localCurrentThread = i16 == Process.myTid() ? ThreadInspect.getLocalCurrentThread() : ThreadInspect.getLocalThread(i16);
        if (TextUtils.isEmpty(localCurrentThread)) {
            return "";
        }
        kotlin.jvm.internal.o.d(localCurrentThread);
        return d("Native", localCurrentThread);
    }

    @Override // dh.s
    public boolean c(String str) {
        if (str == null) {
            return false;
        }
        if (wk5.i0.w(str, "Java ", false) || wk5.i0.w(str, "Java\n", false) || wk5.i0.w(str, "Native ", false) || wk5.i0.w(str, "Native\n", false)) {
            return true;
        }
        return super.c(str);
    }

    public final String d(String str, String str2) {
        if (c(str2)) {
            return str + ' ' + str2;
        }
        return str + '\n' + str2;
    }
}
