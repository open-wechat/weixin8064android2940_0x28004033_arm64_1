package pl3;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f328279d;

    /* renamed from: e */
    public final /* synthetic */ s2 f328280e;

    /* renamed from: f */
    public final /* synthetic */ long f328281f;

    public p2(i8 i8Var, s2 s2Var, long j16) {
        this.f328279d = i8Var;
        this.f328280e = s2Var;
        this.f328281f = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.modelimage.c2.ya().v2(this.f328279d);
        if (e0VarV2 != null) {
            i8 i8Var = this.f328279d;
            String str = e0VarV2.f66881f;
            r6 r6Var = new r6(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378983h, str == null ? e0VarV2.f66880e : str, "", ""));
            s2 s2Var = this.f328280e;
            Intent intent = new Intent(s2Var.getActivity(), (Class<?>) RepairerFileListUI.class);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f328281f + "-Mid");
            intent.putExtra("dirPath", r6Var.q());
            intent.putExtra(DownloadInfo.FILENAME, r6Var.getName());
            AppCompatActivity activity = s2Var.getActivity();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
