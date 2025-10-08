package wx4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.ui.chatting.gallery.ImageGalleryUI;
import com.tencent.mm.ui.widget.dialog.b4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import nt0.n8;
import sn0.g0;
import vt.i0;
import wt.e0;
import zh1.h0;

/* loaded from: classes3.dex */
public final class o extends h0 {
    @Override // zh1.h0, zh1.a0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.a0
    public void k0(BallInfo ballInfo) {
        boolean z16;
        boolean z17;
        Activity activity;
        Objects.toString(ballInfo);
        if ((ballInfo != null ? ballInfo.G : null) == null) {
            m2.e("MicroMsg.ImageFloatBallHelper", "handleBallInfoClicked, ballInfo or ballInfo.extra is null", null);
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            kotlin.jvm.internal.o.d(ballInfo);
            Bundle bundle = ballInfo.G;
            long msgId = bundle.getLong("img_gallery_msg_id", 0L);
            long j16 = bundle.getLong("img_gallery_msg_svr_id", 0L);
            if (msgId == 0) {
                msgId = ((k8) n8.b().v()).H2(bundle.getString("img_gallery_talker"), j16).getMsgId();
            }
            String string = bundle.getString("img_gallery_talker");
            String string2 = bundle.getString("img_gallery_chatroom_name");
            i8 i8VarN = g0.U0.n(x8.K0(string2) ? string : string2, msgId);
            StringBuilder sb6 = new StringBuilder("handleBallInfoClicked, currentMsg = ");
            sb6.append(i8VarN);
            sb6.append(", msgId = ");
            sb6.append(i8VarN != null ? Long.valueOf(i8VarN.getMsgId()) : null);
            m2.j("MicroMsg.ImageFloatBallHelper", sb6.toString(), null);
            if (i8VarN == null || i8VarN.getMsgId() <= 0) {
                m2.e("MicroMsg.ImageFloatBallHelper", "initView, msgId is invalid, msgId = " + msgId + ", msgSvrId = " + j16 + ", stack = " + new c4(), null);
                z17 = false;
            } else {
                z17 = true;
            }
            if (!z17) {
                ((i0) ((e0) n0.c(e0.class))).da().P(ballInfo);
                Context context = a3.f181960a;
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.d(R.string.nxg);
                b4Var.c();
                return;
            }
            WeakReference weakReferenceK = com.tencent.mm.app.x.k();
            if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
                WeakReference weakReferenceJ = com.tencent.mm.app.x.INSTANCE.j();
                activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
            }
            if (activity instanceof ImageGalleryUI) {
                m2.j("MicroMsg.ImageFloatBallHelper", "handleBallInfoClicked finish topActivity " + activity, null);
                ((ImageGalleryUI) activity).v7();
            }
            Intent intent = new Intent(a3.f181960a, (Class<?>) ImageGalleryUI.class);
            intent.putExtra("img_gallery_msg_id", msgId);
            intent.putExtra("img_gallery_msg_svr_id", j16);
            intent.putExtra("img_gallery_talker", string);
            intent.putExtra("img_gallery_chatroom_name", string2);
            intent.putExtra("img_preview_only", true);
            intent.putExtra("img_enter_from_float_ball", true);
            intent.addFlags(268435456);
            Context context2 = a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            xh1.m.b(context2, intent, true);
            Context context3 = a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            Bundle bundleF = xh1.m.f(context3);
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleF);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context3, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/floatball/ImageFloatBallHelper$Companion", "launchImageGallery", "(Lcom/tencent/mm/ui/chatting/gallery/floatball/ImageFloatBallHelper$Companion$MessageInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
            context3.startActivity((Intent) arrayList.get(0), (Bundle) arrayList.get(1));
            ie0.a.f(context3, "com/tencent/mm/ui/chatting/gallery/floatball/ImageFloatBallHelper$Companion", "launchImageGallery", "(Lcom/tencent/mm/ui/chatting/gallery/floatball/ImageFloatBallHelper$Companion$MessageInfo;)V", "Undefined", "startActivity", "(Landroid/content/Intent;Landroid/os/Bundle;)V");
        }
    }

    @Override // zh1.a0
    public void w0(BallInfo ballInfo) {
    }
}
