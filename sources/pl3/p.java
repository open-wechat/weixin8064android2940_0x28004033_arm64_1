package pl3;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f328275d;

    /* renamed from: e */
    public final /* synthetic */ long f328276e;

    /* renamed from: f */
    public final /* synthetic */ r f328277f;

    public p(String str, long j16, r rVar) {
        this.f328275d = str;
        this.f328276e = j16;
        this.f328277f = rVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerAppMsgDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sn0.f0 f0Var = sn0.g0.U0;
        String str = this.f328275d;
        long j16 = this.f328276e;
        i8 i8VarK = f0Var.k(str, j16);
        r6 r6Var = new r6(z7.a(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8VarK, i8VarK != null ? i8VarK.I0() : null, false)));
        r rVar = this.f328277f;
        Intent intent = new Intent(rVar.getActivity(), (Class<?>) RepairerFileListUI.class);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, j16 + "-Thumb");
        intent.putExtra("dirPath", r6Var.q());
        intent.putExtra(DownloadInfo.FILENAME, r6Var.getName());
        AppCompatActivity activity = rVar.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/uic/RepairerAppMsgDebugUIC$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/repairer/ui/uic/RepairerAppMsgDebugUIC$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerAppMsgDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
