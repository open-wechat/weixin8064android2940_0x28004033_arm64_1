package do2;

import com.tencent.mm.plugin.finder.view.emoji.FinderEmojiPickView;
import com.tencent.mm.pluginsdk.ui.k0;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c implements k0 {

    /* renamed from: a */
    public final /* synthetic */ FinderEmojiPickView f215173a;

    public c(FinderEmojiPickView finderEmojiPickView) {
        this.f215173a = finderEmojiPickView;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        String strValueOf;
        FinderEmojiPickView finderEmojiPickView = this.f215173a;
        k0 k0Var = finderEmojiPickView.f124145d;
        if (k0Var == null) {
            o.o("textListener");
            throw null;
        }
        k0Var.a(str);
        if (finderEmojiPickView.getPickEmojiStr().length() > 0) {
            strValueOf = finderEmojiPickView.getPickEmojiStr() + ';' + str;
        } else {
            strValueOf = String.valueOf(str);
        }
        finderEmojiPickView.setPickEmojiStr(strValueOf);
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
