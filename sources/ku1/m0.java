package ku1;

import com.tencent.mm.autogen.mmdata.rpt.DesignerEmojiEntranceStruct;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3SingleProductAlbumUI;

/* loaded from: classes10.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3SingleProductAlbumUI f294109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI) {
        super(1);
        this.f294109d = emojiStoreV3SingleProductAlbumUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        nu1.l it = (nu1.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        DesignerEmojiEntranceStruct designerEmojiEntranceStruct = new DesignerEmojiEntranceStruct();
        designerEmojiEntranceStruct.f53045d = 3L;
        EmojiStoreV3SingleProductAlbumUI emojiStoreV3SingleProductAlbumUI = this.f294109d;
        designerEmojiEntranceStruct.f53046e = emojiStoreV3SingleProductAlbumUI.f92949r;
        designerEmojiEntranceStruct.f53047f = designerEmojiEntranceStruct.b("SetName", emojiStoreV3SingleProductAlbumUI.f92943i, true);
        designerEmojiEntranceStruct.f53048g = emojiStoreV3SingleProductAlbumUI.f92953v;
        designerEmojiEntranceStruct.f53049h = designerEmojiEntranceStruct.b("sessionid", String.valueOf(nu1.a.f314726a), true);
        designerEmojiEntranceStruct.f53050i = designerEmojiEntranceStruct.b("md5", it.f314742c.toString(), true);
        designerEmojiEntranceStruct.f53051j = designerEmojiEntranceStruct.b(oa.b.INDEX, it.f314743d.toString(), true);
        designerEmojiEntranceStruct.f53052k = 1L;
        designerEmojiEntranceStruct.k();
        return oh5.f0.f319900a;
    }
}
