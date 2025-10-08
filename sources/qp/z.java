package qp;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338689d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338689d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://game.weixin.qq.com/cgi-bin/h5/static/act_dnfm/index.html?noticeid=90248502&wechat_pkgid=act_dnfm_index&actid=138433&nav_color=F2D8AB&darkmode_nav_color=F2D8AB&hide_share_option=1#wechat_redirect");
        intent.putExtra("from_shortcut", true);
        intent.putExtra("disable_minimize", true);
        intent.putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34573p);
        intent.putExtra("MMActivity.OverrideExitAnimation", R.anim.f34702dd);
        EmojiDebugUI emojiDebugUI = this.f338689d;
        oq4.l.n(emojiDebugUI, "webview", ".ui.tools.WebViewUI", intent, 1001);
        emojiDebugUI.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
        return oh5.f0.f319900a;
    }
}
