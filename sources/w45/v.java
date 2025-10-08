package w45;

import android.view.MenuItem;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.voicesearch.VoiceSearchResultUI;

/* loaded from: classes7.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceSearchResultUI f388963d;

    public v(VoiceSearchResultUI voiceSearchResultUI) {
        this.f388963d = voiceSearchResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        VoiceSearchResultUI voiceSearchResultUI = this.f388963d;
        if (!voiceSearchResultUI.f197791p) {
            g0 g0Var = g0.INSTANCE;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(voiceSearchResultUI.f197790o);
            sb6.append(",");
            sb6.append(voiceSearchResultUI.f197788m);
            sb6.append(",");
            String[] strArr = voiceSearchResultUI.f197785g;
            sb6.append(strArr == null ? 0 : strArr.length);
            sb6.append(",0");
            g0Var.kvStat(10452, sb6.toString());
        }
        if (voiceSearchResultUI.f197792q) {
            voiceSearchResultUI.moveTaskToBack(true);
        }
        voiceSearchResultUI.finish();
        return true;
    }
}
