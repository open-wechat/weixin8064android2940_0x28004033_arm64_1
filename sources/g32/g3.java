package g32;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.to2;

/* loaded from: classes2.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final g3 f235465d = new g3();

    public g3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        to2 to2Var = (to2) obj;
        return ah0.v.t(to2Var.getLong(0)) + " type:" + to2Var.getInteger(2) + ' ' + j42.i0.l((FinderObject) to2Var.getCustom(1));
    }
}
