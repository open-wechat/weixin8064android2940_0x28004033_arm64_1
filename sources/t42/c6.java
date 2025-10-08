package t42;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c6 f360830d = new c6();

    public c6() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderJumpInfo it = (FinderJumpInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String jump_id = it.getJump_id();
        return jump_id == null ? "" : jump_id;
    }
}
