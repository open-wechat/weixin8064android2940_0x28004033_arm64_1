package ni5;

import com.tencent.midas.comm.log.util.APLogFileUtil;

/* loaded from: classes14.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f311747d = new q1();

    public q1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.n0 descriptor = (ti5.n0) obj;
        kotlin.jvm.internal.o.g(descriptor, "descriptor");
        return vj5.s.f383642c.p(descriptor) + APLogFileUtil.SEPARATOR_LOG + k4.f311706a.c(descriptor).a();
    }
}
