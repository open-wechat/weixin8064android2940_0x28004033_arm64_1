package mf2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberTimelineUI;
import tw4.u7;

/* loaded from: classes2.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberTimelineUI f304823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(FinderMemberTimelineUI finderMemberTimelineUI) {
        super(0);
        this.f304823d = finderMemberTimelineUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMemberTimelineUI finderMemberTimelineUI = this.f304823d;
        int i16 = finderMemberTimelineUI.H;
        if (i16 == 0) {
            u7.m(finderMemberTimelineUI.getContext(), finderMemberTimelineUI.getContext().getString(R.string.en3));
        } else if (i16 == 1) {
            u7.m(finderMemberTimelineUI.getContext(), finderMemberTimelineUI.getContext().getString(R.string.en4));
        }
        return oh5.f0.f319900a;
    }
}
