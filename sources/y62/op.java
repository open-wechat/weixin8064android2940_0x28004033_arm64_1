package y62;

import com.tencent.mm.protocal.protobuf.NativeInfo;

/* loaded from: classes9.dex */
public final class op extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final op f431431d = new op();

    public op() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qb2.h it = (qb2.h) obj;
        kotlin.jvm.internal.o.g(it, "it");
        NativeInfo native_info = it.f334415d.getNative_info();
        return Boolean.valueOf(native_info != null && native_info.getNative_type() == 9);
    }
}
