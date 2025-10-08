package fy3;

import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.item.n0;
import com.tencent.mm.ui.contact.z4;
import gl.d4;
import java.util.ArrayList;
import java.util.List;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class a extends z4 {

    /* renamed from: n */
    public Cursor f234084n;

    /* renamed from: o */
    public final List f234085o;

    /* renamed from: p */
    public final List f234086p;

    /* renamed from: q */
    public final boolean f234087q;

    public a(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, List list2) {
        super(mMBaseSelectContactUI, list, z16, true);
        this.f234084n = null;
        this.f234085o = null;
        this.f234086p = new ArrayList();
        this.f234087q = z17;
        this.f234085o = list2;
        m2.j("MicroMsg.NewlifeChatRoomAdapter", "create!", null);
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
        int size = ((ArrayList) this.f234086p).size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
        return size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        gy3.d dVar;
        SnsMethodCalculate.markStartTimeMs("createDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
        String str = (String) ((ArrayList) this.f234086p).get(i16);
        if (x8.D0(str, "recent_use")) {
            SnsMethodCalculate.markStartTimeMs("createRecentUseHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
            n0 n0Var = new n0(i16);
            n0Var.f193980x = "\u6700\u8fd1\u63a8\u8350";
            SnsMethodCalculate.markEndTimeMs("createRecentUseHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
            dVar = n0Var;
        } else if (x8.D0(str, "recent")) {
            SnsMethodCalculate.markStartTimeMs("createRecentHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
            n0 n0Var2 = new n0(i16);
            n0Var2.f193980x = this.f194112d.getActivity().getResources().getString(R.string.jbx);
            SnsMethodCalculate.markEndTimeMs("createRecentHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
            dVar = n0Var2;
        } else {
            j1.i();
            d3 d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().L(str);
            if (d3VarL == null) {
                j1.i();
                d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().f0(str);
            }
            SnsMethodCalculate.markStartTimeMs("createSnsChatRoomDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
            gy3.d dVar2 = new gy3.d(i16);
            dVar2.D = null;
            dVar2.f(d3VarL);
            dVar2.f193914e = this.f194114f;
            SnsMethodCalculate.markStartTimeMs("setShowMoreBtn", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
            dVar2.F = false;
            SnsMethodCalculate.markEndTimeMs("setShowMoreBtn", "com.tencent.mm.plugin.sns.ui.adapter.data.SnsSelectChatRoomDataItem");
            SnsMethodCalculate.markEndTimeMs("createSnsChatRoomDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
            dVar = dVar2;
        }
        SnsMethodCalculate.markEndTimeMs("createDataItem", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
        return dVar;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("resetData", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
        m2.j("MicroMsg.NewlifeChatRoomAdapter", "resetData", null);
        Cursor cursor = this.f234084n;
        if (cursor != null) {
            cursor.close();
            this.f234084n = null;
        }
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        List list = this.f194328m;
        ht4.e0 e0Var = no.a.K1;
        this.f234084n = q3VarGa.D(5, list, null, this.f194327i, "");
        h();
        List<String> list2 = this.f234085o;
        boolean zL0 = x8.L0(list2);
        List list3 = this.f234086p;
        if (!zL0) {
            for (String str : list2) {
                j1.i();
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                    list3.add(str);
                }
            }
        }
        if (x8.L0(list3)) {
            list3.add(0, "recent");
        } else {
            list3.add(0, "recent_use");
            list3.add("recent");
        }
        while (this.f234084n.moveToNext()) {
            Cursor cursor2 = this.f234084n;
            String string = cursor2.getString(cursor2.getColumnIndex(d4.COL_USERNAME));
            if (!list3.contains(string)) {
                SnsMethodCalculate.markStartTimeMs("checkFilterAssociateChatRoom", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
                if (this.f234087q) {
                    z16 = !b2.C(string);
                    SnsMethodCalculate.markEndTimeMs("checkFilterAssociateChatRoom", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
                } else {
                    SnsMethodCalculate.markEndTimeMs("checkFilterAssociateChatRoom", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
                    z16 = true;
                }
                if (z16) {
                    list3.add(string);
                }
            }
        }
        if (list3.size() > 1 && list3.get(list3.size() - 1) == "recent") {
            list3.remove(list3.size() - 1);
        }
        SnsMethodCalculate.markEndTimeMs("resetData", "com.tencent.mm.plugin.sns.ui.adapter.NewlifeChatRoomAdapter");
    }
}
