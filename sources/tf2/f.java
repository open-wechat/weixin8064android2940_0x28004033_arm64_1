package tf2;

import com.tencent.mm.plugin.finder.music.FinderFollowTopicHeaderView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFollowTopicHeaderView f364206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderFollowTopicHeaderView finderFollowTopicHeaderView) {
        super(2);
        this.f364206d = finderFollowTopicHeaderView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        StringBuilder sb6 = new StringBuilder("success:");
        sb6.append(zBooleanValue);
        sb6.append(" , filePath:");
        sb6.append(str);
        sb6.append(", fileExist:");
        FinderFollowTopicHeaderView finderFollowTopicHeaderView = this.f364206d;
        sb6.append(up4.a.b(finderFollowTopicHeaderView.getFilePath()));
        m2.j("FinderFollowTopicHeaderView", sb6.toString(), null);
        ah0.v.V(new e(finderFollowTopicHeaderView, str, zBooleanValue));
        return oh5.f0.f319900a;
    }
}
