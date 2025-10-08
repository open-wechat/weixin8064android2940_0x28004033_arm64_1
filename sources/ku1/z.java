package ku1;

import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeUI;
import com.tencent.mm.ui.MMFragment;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV3HomeUI f294144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(EmojiStoreV3HomeUI emojiStoreV3HomeUI) {
        super(1);
        this.f294144d = emojiStoreV3HomeUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        EmojiStoreV3HomeUI emojiStoreV3HomeUI = this.f294144d;
        boolean zContainsKey = emojiStoreV3HomeUI.f92930n.containsKey(Integer.valueOf(iIntValue));
        HashMap map = emojiStoreV3HomeUI.f92930n;
        if (zContainsKey) {
            MMFragment mMFragment = (MMFragment) map.get(Integer.valueOf(iIntValue));
            return mMFragment == null ? emojiStoreV3HomeUI.K6(iIntValue) : mMFragment;
        }
        MMFragment mMFragmentK6 = emojiStoreV3HomeUI.K6(iIntValue);
        map.put(Integer.valueOf(iIntValue), mMFragmentK6);
        return mMFragmentK6;
    }
}
