package mp3;

import com.tencent.mm.plugin.report.service.g0;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lp3.i0;
import ph5.n0;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f306155a = new f();

    public final void a(int i16, ni6 userAuthApp) {
        o.g(userAuthApp, "userAuthApp");
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = userAuthApp.f405677d;
        objArr[2] = userAuthApp.f405678e;
        objArr[3] = String.valueOf(userAuthApp.f405679f);
        LinkedList linkedList = userAuthApp.f405680g;
        objArr[4] = linkedList == null ? "" : n0.e0(linkedList, ";", null, null, 0, null, i0.f299109d, 30, null);
        g0Var.c(24370, objArr);
    }
}
