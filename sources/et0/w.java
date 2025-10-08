package et0;

import com.tencent.mm.smiley.a1;
import com.tencent.mm.smiley.z0;
import java.util.List;

/* loaded from: classes9.dex */
public final class w implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f223808a;

    public w(List list) {
        this.f223808a = list;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f223808a.add(new oh5.o(item, Integer.valueOf(i16), Integer.valueOf(i17)));
        return false;
    }
}
