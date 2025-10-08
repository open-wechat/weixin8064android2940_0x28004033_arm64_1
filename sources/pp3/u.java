package pp3;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUpLogUploadingUI;
import com.tencent.mm.plugin.setting.ui.fixtools.FixToolsUplogUI;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FixToolsUplogUI f329697d;

    public u(FixToolsUplogUI fixToolsUplogUI) {
        this.f329697d = fixToolsUplogUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0.INSTANCE.idkeyStat(873L, 16L, 1L, false);
        FixToolsUplogUI fixToolsUplogUI = this.f329697d;
        Intent intent = new Intent(fixToolsUplogUI.getContext(), (Class<?>) FixToolsUpLogUploadingUI.class);
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_DATE, FixToolsUplogUI.f150708t);
        intent.putExtra("begin_hour", FixToolsUplogUI.f150709u);
        intent.putExtra("end_hour", FixToolsUplogUI.f150710v);
        fixToolsUplogUI.startActivityForResult(intent);
        a.h(this, "com/tencent/mm/plugin/setting/ui/fixtools/FixToolsUplogUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
