package qw4;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class e0 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ i0 f340714a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var, Looper looper) {
        super(looper);
        this.f340714a = i0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        View view;
        ChatFooter chatFooter;
        i0 i0Var = this.f340714a;
        if (i0Var.f340742i == null || i0Var.f340740g == null || (view = i0Var.f340739f) == null || (chatFooter = i0Var.f340746p) == null) {
            m2.e("MicroMsg.AppBrandServiceImageBubble", "these references include null reference", null);
            return;
        }
        Bitmap bitmap = i0Var.f340745o;
        if (bitmap != null) {
            i0Var.onBitmapLoaded(bitmap);
        } else {
            i0Var.d();
        }
        boolean z16 = i0Var.f340747q;
        int i16 = z16 ? 83 : 85;
        int i17 = z16 ? 0 : 10;
        int yFromBottom = chatFooter.getYFromBottom();
        Rect rect = oj.f196301a;
        int i18 = i0Var.f340747q ? 0 : i17 + rect.right;
        int i19 = yFromBottom + rect.bottom;
        m2.j("MicroMsg.AppBrandServiceImageBubble", "bubble navbar height %s %s", Integer.valueOf(rect.right), Integer.valueOf(rect.bottom));
        try {
            i0Var.f340740g.showAtLocation(view, i16, i18, i19);
            new e4(new f0(i0Var), false).c(10000L, 10000L);
        } catch (WindowManager.BadTokenException unused) {
        }
    }
}
