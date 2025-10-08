package cl2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.af2;
import wq4.fx0;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f24740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f24741e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(int i16, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f24740d = i16;
        this.f24741e = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        af2 place_holder_info;
        fx0 item = (fx0) obj;
        kotlin.jvm.internal.o.g(item, "item");
        boolean z16 = false;
        if (item.getInteger(5) == 0) {
            FinderObject finderObject = (FinderObject) item.getCustom(2);
            if ((finderObject == null || (place_holder_info = finderObject.getPlace_holder_info()) == null || place_holder_info.getInteger(2) != this.f24740d) ? false : true) {
                z16 = true;
            }
        }
        if (z16) {
            this.f24741e.f292771d = true;
        }
        return Boolean.valueOf(z16);
    }
}
