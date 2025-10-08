package th4;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import qo4.n1;
import wq4.ae3;

/* loaded from: classes9.dex */
public final class h implements n1 {

    /* renamed from: a */
    public final /* synthetic */ k f364591a;

    /* renamed from: b */
    public final /* synthetic */ ae3 f364592b;

    public h(k kVar, ae3 ae3Var) {
        this.f364591a = kVar;
        this.f364592b = ae3Var;
    }

    @Override // qo4.n1
    public final void a(String str, IEmojiInfo iEmojiInfo, boolean z16, long j16) {
        k kVar = this.f364591a;
        m2.j(kVar.f364600h, "share: " + iEmojiInfo.getMd5() + ", " + z16 + ", shareId:" + j16 + ", currentShareId:" + kVar.f364606q, null);
        if (j16 == kVar.f364606q) {
            if (z16) {
                String md52 = iEmojiInfo.getMd5();
                String str2 = this.f364592b.f394701i;
                if (str2 == null) {
                    str2 = "";
                }
                iEmojiInfo.T0(md52, str2);
                ((com.tencent.mm.view.manager.e) kVar.f364599g).a(str, iEmojiInfo);
            }
            r3 r3Var = kVar.f364607r;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            kVar.dismiss();
        }
    }
}
