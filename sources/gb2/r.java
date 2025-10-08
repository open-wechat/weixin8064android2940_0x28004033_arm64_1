package gb2;

import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import oh5.f0;

/* loaded from: classes14.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f237116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(0);
        this.f237116d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f237116d;
        m2.j(sVar.getTAG(), "showContent bindMicUser:" + sVar.getBindLinkMicUser() + " isAnchor:" + k4.f304092a.A1() + " bindMicUserIsSelf:" + sVar.E(), null);
        if (sVar.getBindLinkMicUser() != null) {
            TextView finderLiveVideoLinkBottomBarUserLevel = sVar.getFinderLiveVideoLinkBottomBarUserLevel();
            if (finderLiveVideoLinkBottomBarUserLevel != null) {
                finderLiveVideoLinkBottomBarUserLevel.setText("");
            }
            sVar.c0();
        }
        return f0.f319900a;
    }
}
