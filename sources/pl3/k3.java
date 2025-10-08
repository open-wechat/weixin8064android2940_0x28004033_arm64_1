package pl3;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.repairer.ui.RepairerFileListUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class k3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f328247d;

    /* renamed from: e */
    public final /* synthetic */ long f328248e;

    /* renamed from: f */
    public final /* synthetic */ m3 f328249f;

    public k3(String str, long j16, m3 m3Var) {
        this.f328247d = str;
        this.f328248e = j16;
        this.f328249f = m3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/uic/RepairerRecordMsgDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
        String str = this.f328247d;
        long j16 = this.f328248e;
        String strO = oh3.g2.l(str, j16, false).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        m3 m3Var = this.f328249f;
        Intent intent = new Intent(m3Var.getActivity(), (Class<?>) RepairerFileListUI.class);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, j16 + "-Folder");
        intent.putExtra("dirPath", strO);
        AppCompatActivity activity = m3Var.getActivity();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activity, arrayList2.toArray(), "com/tencent/mm/plugin/repairer/ui/uic/RepairerRecordMsgDebugUIC$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity, "com/tencent/mm/plugin/repairer/ui/uic/RepairerRecordMsgDebugUIC$onCreate$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/uic/RepairerRecordMsgDebugUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
