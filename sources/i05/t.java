package i05;

import com.tencent.mm.ui.contact.privacy.ContactMgrUIBase;
import java.util.HashMap;
import tw4.o9;

/* loaded from: classes7.dex */
public class t implements o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactMgrUIBase f266057d;

    public t(ContactMgrUIBase contactMgrUIBase) {
        this.f266057d = contactMgrUIBase;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        boolean zEquals = "\u2191".equals(str);
        ContactMgrUIBase contactMgrUIBase = this.f266057d;
        if (zEquals) {
            contactMgrUIBase.f194161g.setSelection(0);
            return;
        }
        HashMap map = contactMgrUIBase.f194162h.f266066o;
        int iIntValue = map.get(str) == null ? -1 : ((Integer) map.get(str)).intValue();
        if (iIntValue != -1) {
            contactMgrUIBase.f194161g.setSelection(iIntValue);
        }
    }
}
