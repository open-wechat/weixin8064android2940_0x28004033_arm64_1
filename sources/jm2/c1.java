package jm2;

import com.tencent.mm.protocal.protobuf.FinderCommentInfo;

/* loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f281074d = new c1();

    public c1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderCommentInfo it = (FinderCommentInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.getUsername(), nt0.w1.s()));
    }
}
