package c45;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import c90.r0;
import d90.e1;
import java.util.List;
import ph5.p0;

/* loaded from: classes7.dex */
public abstract class b {
    public abstract boolean a(int i16, boolean z16, boolean z17);

    public abstract boolean b(int i16, boolean z16, boolean z17);

    public Intent c(Context context, int i16, String content, Intent retransmitIntent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(retransmitIntent, "retransmitIntent");
        return ((r0) ((e1) n0.c(e1.class))).sa(context, retransmitIntent.getBooleanExtra("Multi_Retr", retransmitIntent.getIntExtra("Retr_Scene", 0) == 0), false, !ph5.c0.i(30, 33, 37).contains(Integer.valueOf(i16)));
    }

    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        return null;
    }

    public abstract Class e();

    public abstract Class f();

    public int g() {
        return 0;
    }

    public abstract Class h();

    public List i() {
        return p0.f327427d;
    }

    public List j() {
        return p0.f327427d;
    }

    public void k(Intent retransmitIntent) {
        kotlin.jvm.internal.o.g(retransmitIntent, "retransmitIntent");
    }
}
