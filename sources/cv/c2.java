package cv;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.BizShareActionResult;
import com.tencent.pigeon.biz.BizShareInfo;
import java.lang.ref.WeakReference;
import tw4.t4;

/* loaded from: classes7.dex */
public final class c2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ di5.l f206193d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f206194e;

    /* renamed from: f */
    public final /* synthetic */ BizShareInfo f206195f;

    public c2(di5.l lVar, MMActivity mMActivity, BizShareInfo bizShareInfo) {
        this.f206193d = lVar;
        this.f206194e = mMActivity;
        this.f206195f = bizShareInfo;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 3) {
            di5.l lVar = this.f206193d;
            if (lVar != null) {
                lVar.invoke(new BizShareActionResult(2L, Boolean.TRUE));
            }
            e2 e2Var = e2.f206205a;
            BizShareInfo bizShareInfo = this.f206195f;
            if (bizShareInfo.getImgUrl() != null) {
                e2Var.c(bizShareInfo.getImgUrl(), new n1(new WeakReference(this.f206194e)));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterShareMsgHelper", "doDownloadAndSaveImg img url is null", null);
            }
        }
    }
}
