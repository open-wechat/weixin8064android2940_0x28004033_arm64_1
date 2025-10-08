package ku1;

import android.os.Message;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public final class r extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3HomeBaseFragment f294120a;

    public r(EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment) {
        this.f294120a = emojiStoreV3HomeBaseFragment;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message msg) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(msg, "msg");
        EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment = this.f294120a;
        emojiStoreV3HomeBaseFragment.getClass();
        int i16 = msg.what;
        int i17 = emojiStoreV3HomeBaseFragment.f92906h;
        String str = emojiStoreV3HomeBaseFragment.f92903e;
        if (i16 == i17) {
            if (msg.getData() == null || (string2 = msg.getData().getString(str)) == null) {
                return;
            }
            emojiStoreV3HomeBaseFragment.P().A(new mu1.n(string2, msg.getData().getInt(emojiStoreV3HomeBaseFragment.f92904f)));
            return;
        }
        if (i16 != emojiStoreV3HomeBaseFragment.f92907i) {
            if (i16 == emojiStoreV3HomeBaseFragment.f92908m) {
                emojiStoreV3HomeBaseFragment.P().y(true);
            }
        } else {
            if (msg.getData() == null || (string = msg.getData().getString(str)) == null) {
                return;
            }
            emojiStoreV3HomeBaseFragment.P().A(new mu1.o(string, msg.getData().getInt(emojiStoreV3HomeBaseFragment.f92905g)));
        }
    }
}
