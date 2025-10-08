package ku1;

import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment;

/* loaded from: classes10.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3HomeBaseFragment f294110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment) {
        super(2);
        this.f294110d = emojiStoreV3HomeBaseFragment;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        mu1.a dataItem = (mu1.a) obj2;
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        int i16 = EmojiStoreV3HomeBaseFragment.C;
        mu1.s sVarP = this.f294110d.P();
        sVarP.getClass();
        mu1.h hVar = mu1.h.f307019a;
        if (sVarP.f307061m.contains(Integer.valueOf(iIntValue))) {
            sVarP.notifyItemChanged(iIntValue, hVar);
        }
        return oh5.f0.f319900a;
    }
}
