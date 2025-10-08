package l83;

import com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultiTalkAvatarLayout;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MultiTalkAvatarLayout f296668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MultiTalkAvatarLayout multiTalkAvatarLayout) {
        super(0);
        this.f296668d = multiTalkAvatarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        MultiTalkAvatarLayout multiTalkAvatarLayout = this.f296668d;
        if (multiTalkAvatarLayout.getVisibility() == 0) {
            multiTalkAvatarLayout.d(false);
        }
        return oh5.f0.f319900a;
    }
}
