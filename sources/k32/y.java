package k32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.w92;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w92 f286072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f286073e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(w92 w92Var, FinderItem finderItem) {
        super(0);
        this.f286072d = w92Var;
        this.f286073e = finderItem;
    }

    @Override // di5.a
    public Object invoke() {
        int integer = this.f286072d.getInteger(2);
        FinderItem finderItem = this.f286073e;
        if (integer == 1) {
            finderItem.getFeedObject().setPermissionFlag(finderItem.getFeedObject().getPermissionFlag() | 2048);
        } else {
            finderItem.getFeedObject().setPermissionFlag(finderItem.getFeedObject().getPermissionFlag() & (-2049));
        }
        return oh5.f0.f319900a;
    }
}
