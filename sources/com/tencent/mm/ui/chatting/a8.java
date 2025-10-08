package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.tencent.mm.chatting.BasePrivateMsgConvListFragment;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import java.util.List;

/* loaded from: classes7.dex */
public class a8 extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingUIFragment f186734d;

    public a8(ChattingUIFragment chattingUIFragment) {
        this.f186734d = chattingUIFragment;
    }

    @Override // nx4.m
    public void a() throws Resources.NotFoundException {
        ChattingUIFragment chattingUIFragment = this.f186734d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUIFragment", "[finish] isCurrentActivity:%s", Boolean.valueOf(chattingUIFragment.isCurrentActivity));
        if (chattingUIFragment.isCurrentActivity) {
            super/*com.tencent.mm.ui.MMFragment*/.finish();
            return;
        }
        if (chattingUIFragment.thisActivity() instanceof LauncherUI) {
            LauncherUI launcherUI = (LauncherUI) chattingUIFragment.thisActivity();
            if (launcherUI != null) {
                launcherUI.closeChatting(!chattingUIFragment.isSupportNavigationSwipeBack());
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUIFragment", "LauncherUI is null!???", null);
                return;
            }
        }
        if (chattingUIFragment.thisActivity() instanceof BaseConversationUI) {
            BaseConversationUI baseConversationUI = (BaseConversationUI) chattingUIFragment.thisActivity();
            if (baseConversationUI != null) {
                baseConversationUI.closeChatting(!chattingUIFragment.isSupportNavigationSwipeBack());
                return;
            }
            return;
        }
        if (chattingUIFragment.thisActivity() instanceof wm.s) {
            ((wm.s) chattingUIFragment.thisActivity()).V5();
            return;
        }
        if (chattingUIFragment.thisActivity().getSupportFragmentManager().getFragments().size() > 0) {
            List<Fragment> fragments = chattingUIFragment.thisActivity().getSupportFragmentManager().getFragments();
            for (int i16 = 0; i16 < fragments.size(); i16++) {
                Fragment fragment = fragments.get(i16);
                if (fragment instanceof BasePrivateMsgConvListFragment) {
                    ((BasePrivateMsgConvListFragment) fragment).f61666u.V5();
                    return;
                }
            }
        }
    }
}
