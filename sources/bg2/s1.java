package bg2;

import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes9.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderItem f15626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f15627e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(FinderItem finderItem, u1 u1Var) {
        super(1);
        this.f15626d = finderItem;
        this.f15627e = u1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ec5.a saveCurrentTestRedDotData = (ec5.a) obj;
        kotlin.jvm.internal.o.g(saveCurrentTestRedDotData, "$this$saveCurrentTestRedDotData");
        FinderItem finderItem = this.f15626d;
        saveCurrentTestRedDotData.f220461a = finderItem.getId();
        FinderContact contact = finderItem.getFeedObject().getContact();
        saveCurrentTestRedDotData.f220462b = contact != null ? contact.getHeadUrl() : null;
        saveCurrentTestRedDotData.f220465e = finderItem.field_username;
        saveCurrentTestRedDotData.f220466f = finderItem.getFeedObject().getNickname();
        saveCurrentTestRedDotData.f220464d = finderItem.getFeedObject().getObjectNonceId();
        AbsNearByFragment absNearByFragment = this.f15627e.f15635b;
        saveCurrentTestRedDotData.f220463c = absNearByFragment != null ? absNearByFragment.Y() : null;
        FinderContact contact2 = finderItem.getFeedObject().getContact();
        saveCurrentTestRedDotData.f220467g = contact2 != null ? contact2.getLiveCoverImgUrl() : null;
        return oh5.f0.f319900a;
    }
}
