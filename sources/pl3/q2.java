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
public final class q2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i8 f328289d;

    /* renamed from: e */
    public final /* synthetic */ s2 f328290e;

    /* renamed from: f */
    public final /* synthetic */ long f328291f;

    public q2(i8 i8Var, s2 s2Var, long j16) {
        this.f328289d = i8Var;
        this.f328290e = s2Var;
        this.f328291f = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.modelimage.c2.ya().v2(this.f328289d);
        if (e0VarV2 != null) {
            i8 i8Var = this.f328289d;
            boolean zJ = e0VarV2.j();
            s2 s2Var = this.f328290e;
            if (zJ) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                r6 r6Var = new r6(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.w.f378982g, com.tencent.mm.modelimage.c2.ya().i2(Long.valueOf(e0VarV2.f66894s)).f66880e, "", ""));
                Intent intent = new Intent(s2Var.getActivity(), (Class<?>) RepairerFileListUI.class);
                intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f328291f + "-Big");
                intent.putExtra("dirPath", r6Var.q());
                intent.putExtra(DownloadInfo.FILENAME, r6Var.getName());
                AppCompatActivity activity = s2Var.getActivity();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                activity.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(activity, "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                AppCompatActivity activity2 = s2Var.getActivity();
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(activity2);
                b4Var.f198353c = "\u8fd9\u6761\u6d88\u606f\u6ca1\u6709\u539f\u56fe";
                b4Var.c();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerImgMsgDebugUIC$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
