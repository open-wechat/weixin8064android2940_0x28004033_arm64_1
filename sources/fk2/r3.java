package fk2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.h71;

/* loaded from: classes2.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r3 f230589d = new r3();

    public r3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h71 h71Var = (h71) obj;
        StringBuilder sb6 = new StringBuilder("jumpInfo=");
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) h71Var.getCustom(0);
        sb6.append(finderJumpInfo != null ? j42.b0.d(finderJumpInfo) : null);
        sb6.append(",state=");
        sb6.append(h71Var.getInteger(1));
        return sb6.toString();
    }
}
