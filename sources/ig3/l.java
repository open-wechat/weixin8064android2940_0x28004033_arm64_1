package ig3;

import android.content.Intent;
import com.tencent.mm.plugin.profile.ui.tab.list.BizProfileTabMsgFragment;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ BizProfileTabMsgFragment f269983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BizProfileTabMsgFragment bizProfileTabMsgFragment) {
        super(1);
        this.f269983d = bizProfileTabMsgFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        hg3.y it = (hg3.y) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        fg3.b bVar = new fg3.b();
        bVar.f229204a = 2001;
        bVar.f229205b = false;
        fg3.a.f229200a.a(bVar);
        BizProfileTabMsgFragment bizProfileTabMsgFragment = this.f269983d;
        m2.j(bizProfileTabMsgFragment.f145272i, "user click topic item", null);
        intent.putExtra("rawUrl", it.f261515d.f398253f);
        intent.putExtra("geta8key_scene", 3);
        intent.putExtra("key_enable_fts_quick", true);
        oq4.l.j(bizProfileTabMsgFragment.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        return oh5.f0.f319900a;
    }
}
