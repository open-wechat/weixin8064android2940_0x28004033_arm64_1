package u70;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ WeakReference f370618e;

    /* renamed from: f */
    public final /* synthetic */ String f370619f;

    /* renamed from: g */
    public final /* synthetic */ long f370620g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WeakReference weakReference, String str, long j16) {
        super(1, null);
        this.f370618e = weakReference;
        this.f370619f = str;
        this.f370620g = j16;
    }

    @Override // p53.a
    public void a(View widget) {
        kotlin.jvm.internal.o.g(widget, "widget");
        Context context = (Context) this.f370618e.get();
        if (context != null) {
            sn0.f0 f0Var = sn0.g0.U0;
            String str = this.f370619f;
            long j16 = this.f370620g;
            i8 i8VarN = f0Var.n(str, j16);
            if (j16 == 0 || i8VarN == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName(context, "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI");
            intent.putExtra("img_gallery_talker", i8VarN.V0());
            intent.putExtra("img_gallery_enter_from_chatting_ui", true);
            intent.putExtra("img_gallery_chatroom_name", i8VarN.V0());
            intent.putExtra("img_preview_only", true);
            intent.putExtra("img_gallery_msg_id", i8VarN.getMsgId());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/profile/remark/HandleRecommendRemarkSendTipClickImageListener$handleTemplate$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/profile/remark/HandleRecommendRemarkSendTipClickImageListener$handleTemplate$1", "onClickImp", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
