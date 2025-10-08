package gq;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes7.dex */
public final class i implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IEmojiInfo f255206a;

    public i(IEmojiInfo iEmojiInfo) {
        this.f255206a = iEmojiInfo;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            IEmojiInfo iEmojiInfo = this.f255206a;
            if (x8.K0(iEmojiInfo.getMd5())) {
                return;
            }
            ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).F(iEmojiInfo.getMd5());
        }
    }
}
