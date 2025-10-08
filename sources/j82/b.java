package j82;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import wq4.kc1;
import wq4.lc1;
import wq4.rc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f278520d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(0);
        this.f278520d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.protobuf.f lc1Var;
        c cVar = this.f278520d;
        int integer = cVar.f278521a.getInteger(1);
        xa1 xa1Var = cVar.f278521a;
        switch (integer) {
            case 20090:
                lc1Var = new lc1();
                com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(4);
                byte[] bArrG = byteString != null ? byteString.g() : null;
                if (bArrG == null) {
                    return null;
                }
                try {
                    lc1Var.parseFrom(bArrG);
                    break;
                } catch (Exception e16) {
                    m2.m("safeParser", "", e16);
                    return null;
                }
            case 20091:
                lc1Var = new rc1();
                com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(4);
                byte[] bArrG2 = byteString2 != null ? byteString2.g() : null;
                if (bArrG2 == null) {
                    return null;
                }
                try {
                    lc1Var.parseFrom(bArrG2);
                    break;
                } catch (Exception e17) {
                    m2.m("safeParser", "", e17);
                    return null;
                }
            case 20092:
                lc1Var = new kc1();
                com.tencent.mm.protobuf.g byteString3 = xa1Var.getByteString(4);
                byte[] bArrG3 = byteString3 != null ? byteString3.g() : null;
                if (bArrG3 == null) {
                    return null;
                }
                try {
                    lc1Var.parseFrom(bArrG3);
                    break;
                } catch (Exception e18) {
                    m2.m("safeParser", "", e18);
                    return null;
                }
            default:
                return null;
        }
        return lc1Var;
    }
}
