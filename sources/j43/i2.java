package j43;

import com.tencent.mm.plugin.masssend.ui.MassSendSelectContactUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class i2 implements com.tencent.mm.pluginsdk.ui.g2 {

    /* renamed from: d */
    public final /* synthetic */ MassSendSelectContactUI f276692d;

    public i2(MassSendSelectContactUI massSendSelectContactUI) {
        this.f276692d = massSendSelectContactUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 != 1 || str == null) {
            return;
        }
        MassSendSelectContactUI massSendSelectContactUI = this.f276692d;
        ((LinkedList) massSendSelectContactUI.F).remove(str);
        massSendSelectContactUI.n7(((LinkedList) massSendSelectContactUI.F).size());
        massSendSelectContactUI.f193524g.notifyDataSetChanged();
    }
}
