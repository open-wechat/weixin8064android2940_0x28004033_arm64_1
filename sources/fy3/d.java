package fy3;

import android.view.View;
import c90.o0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.e5;
import d90.a1;
import d90.c1;
import java.util.List;

/* loaded from: classes7.dex */
public class d extends e5 {

    /* renamed from: n */
    public View.OnClickListener f234098n;

    /* renamed from: o */
    public boolean f234099o;

    public d(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16) {
        super(mMBaseSelectContactUI, list, z16, 0);
        this.f234098n = null;
        this.f234099o = true;
    }

    @Override // com.tencent.mm.ui.contact.e5, d90.z0
    public com.tencent.mm.ui.contact.item.d d(int i16) {
        SnsMethodCalculate.markStartTimeMs("createChatroomDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
        a1 a1Var = this.f193755m;
        o0 o0Var = (o0) a1Var;
        int i17 = (i16 - o0Var.f20958f) - 1;
        gy3.d dVar = new gy3.d(i16);
        dVar.f193925p = o0Var.f20966n;
        dVar.D = this.f234098n;
        fs2.w wVar = (fs2.w) ((o0) ((c1) a1Var)).f20963k.get(i17);
        SnsMethodCalculate.markStartTimeMs("setMatchInfo", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        dVar.E = wVar;
        SnsMethodCalculate.markEndTimeMs("setMatchInfo", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        dVar.f193914e = this.f194114f;
        boolean z16 = this.f234099o;
        SnsMethodCalculate.markStartTimeMs("setShowMoreBtn", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        dVar.F = z16;
        SnsMethodCalculate.markEndTimeMs("setShowMoreBtn", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
        SnsMethodCalculate.markEndTimeMs("createChatroomDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomSearchAdapter");
        return dVar;
    }
}
