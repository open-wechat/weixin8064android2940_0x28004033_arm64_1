package to2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n f366303d = new n();

    public n() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return FinderItem.Companion.a(it, 1);
    }
}
