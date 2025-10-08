package sp0;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f357826d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar) {
        super(1);
        this.f357826d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IEmojiInfo emojiInfo = (IEmojiInfo) obj;
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        up0.a aVar = this.f357826d.F;
        if (aVar != null) {
            r rVar = ((o) aVar).f357852a;
            rVar.getClass();
            m2.j("ComposingStickerPanelUI", "addEmoticonSegment: isEmojiFileExist " + emojiInfo.H0(), null);
            kotlinx.coroutines.l.d(rVar.getMainScope(), null, null, new h(rVar, emojiInfo, null), 3, null);
        }
        return f0.f319900a;
    }
}
