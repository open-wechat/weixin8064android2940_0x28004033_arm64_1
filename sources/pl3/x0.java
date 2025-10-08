package pl3;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.feature.emoji.api.s5;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f328330d;

    /* renamed from: e */
    public final /* synthetic */ long f328331e;

    /* renamed from: f */
    public final /* synthetic */ z0 f328332f;

    public x0(String str, long j16, z0 z0Var) {
        this.f328330d = str;
        this.f328331e = j16;
        this.f328332f = z0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerEmojiMsgDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sn0.f0 f0Var = sn0.g0.U0;
        String str = this.f328330d;
        long j16 = this.f328331e;
        i8 i8VarK = f0Var.k(str, j16);
        p53.t0 t0Var = (p53.t0) bv4.n0.c(p53.t0.class);
        String strI0 = i8VarK != null ? i8VarK.I0() : null;
        ((y40.b) t0Var).getClass();
        z5 z5Var = (z5) bv4.n0.c(z5.class);
        ((com.tencent.mm.feature.emoji.b0) ((s5) bv4.n0.c(s5.class))).getClass();
        nt1.b0.a();
        String strI02 = i8VarK != null ? i8VarK.I0() : null;
        if (strI02 != null) {
            strI0 = strI02;
        } else if (strI0 == null) {
            strI0 = "";
        }
        ((com.tencent.mm.feature.emoji.q0) z5Var).getClass();
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).getClass();
        String strP = EmojiLogic.p(ru1.m.g(), "", strI0);
        r6 r6Var = new r6(z7.a(strP != null ? strP : ""));
        z0 z0Var = this.f328332f;
        Intent intent = new Intent(z0Var.getActivity(), (Class<?>) RepairerFileListUI.class);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, j16 + "-Path");
        intent.putExtra("dirPath", r6Var.q());
        intent.putExtra(DownloadInfo.FILENAME, r6Var.getName());
        AppCompatActivity activity = z0Var.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/uic/RepairerEmojiMsgDebugUIC$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/repairer/ui/uic/RepairerEmojiMsgDebugUIC$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerEmojiMsgDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
