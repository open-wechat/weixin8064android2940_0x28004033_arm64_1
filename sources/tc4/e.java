package tc4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.video.textstatus.RecordTextStatusEditVideoPluginLayout;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RecordTextStatusEditVideoPluginLayout f363606d;

    public e(RecordTextStatusEditVideoPluginLayout recordTextStatusEditVideoPluginLayout) {
        this.f363606d = recordTextStatusEditVideoPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/video/textstatus/RecordTextStatusEditVideoPluginLayout$statusChange$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RecordTextStatusEditVideoPluginLayout.f166051l1;
        this.f363606d.getBackToRecordPlugin().onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/video/textstatus/RecordTextStatusEditVideoPluginLayout$statusChange$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
