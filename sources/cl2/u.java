package cl2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.List;
import wq4.fx0;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f24734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f24735e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(List list, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f24734d = list;
        this.f24735e = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fx0 item = (fx0) obj;
        kotlin.jvm.internal.o.g(item, "item");
        boolean z16 = false;
        if (item.getInteger(5) == 0 && item.getInteger(0) != 2) {
            FinderObject finderObject = (FinderObject) item.getCustom(2);
            if (ph5.n0.M(this.f24734d, finderObject != null ? Long.valueOf(finderObject.getId()) : null)) {
                z16 = true;
            }
        }
        if (z16) {
            this.f24735e.f292771d = true;
        }
        return Boolean.valueOf(z16);
    }
}
