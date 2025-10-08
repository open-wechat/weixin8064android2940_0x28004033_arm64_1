package n25;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.pluginsdk.model.g3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tx4.a f308436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308437e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f308438f;

    public e(tx4.a aVar, Context context, String str) {
        this.f308436d = aVar;
        this.f308437e = context;
        this.f308438f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingFileView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        tx4.a aVar = this.f308436d;
        if (aVar.getLong(aVar.f25376d + 0) > 0) {
            Intent intent = new Intent();
            intent.putExtra("app_msg_id", aVar.getLong(aVar.f25376d + 0));
            intent.putExtra("msg_talker", aVar.getString(aVar.f25376d + 1));
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
            intent.setClassName(this.f308437e, "com.tencent.mm.ui.chatting.AppAttachNewDownloadUI");
            Context context = this.f308437e;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/ui/msgviewfactory/view/ChattingFileView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/ui/msgviewfactory/view/ChattingFileView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else if (w6.k(aVar.getFilePath())) {
            String str = this.f308438f;
            if (!x8.K0(str)) {
                ((as.s) ((bs.a0) bv4.n0.c(bs.a0.class))).getClass();
                if (g3.l(str)) {
                    ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).ga(aVar.getFilePath(), str, 16);
                } else {
                    m2.s("MicroMsg.ChattingFileView", "unsupport ext: " + str, null);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingFileView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
