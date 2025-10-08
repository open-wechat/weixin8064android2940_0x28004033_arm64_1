package ku1;

import android.text.TextUtils;
import com.tencent.mm.plugin.emoji.ui.v3.EmojiStoreV3HomeBaseFragment;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class s implements ht4.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV3HomeBaseFragment f294124d;

    public s(EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment) {
        this.f294124d = emojiStoreV3HomeBaseFragment;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) {
        if (TextUtils.isEmpty(str) || !kotlin.jvm.internal.o.b(str, "delete_group_v3")) {
            return;
        }
        EmojiStoreV3HomeBaseFragment emojiStoreV3HomeBaseFragment = this.f294124d;
        m2.j(emojiStoreV3HomeBaseFragment.f92902d, "IOnStorageChange event:" + str + ", refreshUI", null);
        Object obj = u0Var.f264845d;
        String str2 = obj instanceof String ? (String) obj : null;
        com.tencent.mm.plugin.emoji.model.q.f92199c.c();
        if (str2 != null) {
            emojiStoreV3HomeBaseFragment.Y(str2, -1);
        }
    }
}
