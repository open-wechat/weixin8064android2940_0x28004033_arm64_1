package a41;

import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.plugin.appbrand.y;
import di5.l;
import ib1.i0;
import ib1.k0;
import java.util.ArrayList;
import lb1.f0;
import lb1.j2;
import wd1.e2;

/* loaded from: classes8.dex */
public interface d extends k0, e2 {
    void j(boolean z16);

    void setAppBrandName(String str);

    void setDialogApplyWording(String str);

    void setDialogRequestDesc(String str);

    void setDialogSubDesc(String str);

    void setIconUrl(String str);

    void setOnAccept(l lVar);

    void setOnAddPhoneNumber(di5.a aVar);

    void setOnCancel(di5.a aVar);

    void setOnDeny(di5.a aVar);

    void setOnExplain(di5.a aVar);

    void setOnManagePhoneNumber(di5.a aVar);

    void setOnPhoneItemSelect(l lVar);

    void setPhoneItems(ArrayList arrayList);

    i0 z(y yVar, String str, j2 j2Var, PhoneItem phoneItem, f0 f0Var);
}
