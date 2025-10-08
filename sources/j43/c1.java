package j43;

import com.tencent.mm.plugin.masssend.ui.MassSendLayout;
import com.tencent.mm.pluginsdk.ui.chat.u4;

/* loaded from: classes7.dex */
public class c1 implements u4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MassSendLayout f276659a;

    public c1(MassSendLayout massSendLayout) {
        this.f276659a = massSendLayout;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.u4
    public void a(int i16) {
        this.f276659a.f139761o.setTranslationY(-i16);
        com.tencent.mm.sdk.platformtools.m2.j("MassSendLayout", "setKeyboardHeightChangeListener: height:%s", Integer.valueOf(i16));
    }
}
