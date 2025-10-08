package j43;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import com.tencent.mm.sdk.platformtools.SensorController;

/* loaded from: classes4.dex */
public class o0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276738d;

    public o0(MassSendHistoryUI massSendHistoryUI) {
        this.f276738d = massSendHistoryUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        SensorController sensorController = MassSendHistoryUI.f139749r;
        MassSendHistoryUI massSendHistoryUI = this.f276738d;
        massSendHistoryUI.getClass();
        View viewFindViewById = view.findViewById(R.id.jci);
        if (viewFindViewById == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MassSendHistoryUI", "showLongClickMenu, not clicking contentArea, position: " + i16, null);
        } else {
            o55.r rVar = new o55.r(massSendHistoryUI.getContext(), view);
            rVar.C = true;
            rVar.f316751y = new p0(massSendHistoryUI);
            rVar.f316750x = new s0(massSendHistoryUI, i16);
            int[] iArr = new int[2];
            viewFindViewById.getLocationInWindow(iArr);
            rVar.n((iArr[0] + viewFindViewById.getWidth()) / 2, iArr[1]);
        }
        return false;
    }
}
