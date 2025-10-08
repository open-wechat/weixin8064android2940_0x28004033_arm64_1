package cl2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.List;
import wq4.fx0;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f24731d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(List list) {
        super(1);
        this.f24731d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username;
        FinderContact contact;
        fx0 item = (fx0) obj;
        kotlin.jvm.internal.o.g(item, "item");
        boolean z16 = false;
        if (item.getInteger(5) == 0 && item.getInteger(0) != 2) {
            FinderObject finderObject = (FinderObject) item.getCustom(2);
            if (finderObject == null || (contact = finderObject.getContact()) == null || (username = contact.getUsername()) == null) {
                username = "";
            }
            if (this.f24731d.contains(username)) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
