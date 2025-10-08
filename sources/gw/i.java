package gw;

import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import lq1.v;

/* loaded from: classes7.dex */
public final class i implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f256449d;

    public i(l lVar) {
        this.f256449d = lVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        StringBuilder sb6 = new StringBuilder("reportExpose ");
        l lVar = this.f256449d;
        String str = lVar.f256458c;
        sb6.append(str);
        sb6.append(", ");
        int i16 = lVar.f256459d;
        sb6.append(i16);
        sb6.append(", ");
        String str2 = lVar.f256460e;
        sb6.append(str2);
        m2.j("MicroMsg.PrivacyAgreementDialog", sb6.toString(), null);
        HashMap map = new HashMap();
        map.put("chat_name", str);
        map.put("enter_type", Integer.valueOf(i16));
        map.put("enter_sessionid", str2);
        map.put("view_id", "yuanbao_private_pop");
        ((kq1.a) ((v) n0.c(v.class))).lc("view_exp", map, 34004);
    }
}
