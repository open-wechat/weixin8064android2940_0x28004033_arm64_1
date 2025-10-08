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
public final class o2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f328270d;

    /* renamed from: e */
    public final /* synthetic */ s2 f328271e;

    /* renamed from: f */
    public final /* synthetic */ long f328272f;

    public o2(i8 i8Var, s2 s2Var, long j16) {
        this.f328270d = i8Var;
        this.f328271e = s2Var;
        this.f328272f = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.modelimage.c2.ya().v2(this.f328270d);
        if (e0VarV2 != null) {
            r6 r6Var = new r6(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(this.f328270d, v55.w.f378984i, e0VarV2.f66882g, "", "") + "hd");
            s2 s2Var = this.f328271e;
            Intent intent = new Intent(s2Var.getActivity(), (Class<?>) RepairerFileListUI.class);
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f328272f + "-HdThumb");
            intent.putExtra("dirPath", r6Var.q());
            intent.putExtra(DownloadInfo.FILENAME, r6Var.getName());
            AppCompatActivity activity = s2Var.getActivity();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
