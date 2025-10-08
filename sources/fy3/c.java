package fy3;

import android.database.Cursor;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.item.n0;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.z4;
import gl.d4;
import java.util.ArrayList;
import java.util.List;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class c extends z4 {

    /* renamed from: n */
    public Cursor f234091n;

    /* renamed from: o */
    public List f234092o;

    /* renamed from: p */
    public final List f234093p;

    /* renamed from: q */
    public final boolean f234094q;

    /* renamed from: r */
    public View.OnClickListener f234095r;

    public c(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, boolean z18) {
        super(mMBaseSelectContactUI, list, z16, true);
        this.f234091n = null;
        this.f234092o = null;
        this.f234093p = new ArrayList();
        this.f234095r = null;
        this.f234094q = z18;
        m2.j("MicroMsg.SnsChatRoomAdapter", "create!", null);
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        int size = ((ArrayList) this.f234093p).size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        return size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        gy3.d dVar;
        SnsMethodCalculate.markStartTimeMs("createDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        String str = (String) ((ArrayList) this.f234093p).get(i16);
        boolean zD0 = x8.D0(str, "recent_use");
        k4 k4Var = this.f194112d;
        if (zD0) {
            SnsMethodCalculate.markStartTimeMs("createRecentUseHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
            n0 n0Var = new n0(i16);
            n0Var.f193980x = k4Var.getActivity().getResources().getString(R.string.jby);
            SnsMethodCalculate.markEndTimeMs("createRecentUseHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
            dVar = n0Var;
        } else if (x8.D0(str, "recent")) {
            SnsMethodCalculate.markStartTimeMs("createRecentHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
            n0 n0Var2 = new n0(i16);
            n0Var2.f193980x = k4Var.getActivity().getResources().getString(R.string.jbx);
            SnsMethodCalculate.markEndTimeMs("createRecentHeaderDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
            dVar = n0Var2;
        } else {
            j1.i();
            d3 d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().L(str);
            if (d3VarL == null) {
                j1.i();
                d3VarL = ((u1) ((i3) j1.s(i3.class))).fa().f0(str);
            }
            SnsMethodCalculate.markStartTimeMs("createSnsChatRoomDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
            gy3.d dVar2 = new gy3.d(i16);
            dVar2.D = this.f234095r;
            dVar2.f(d3VarL);
            dVar2.f193914e = this.f194114f;
            SnsMethodCalculate.markEndTimeMs("createSnsChatRoomDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
            dVar = dVar2;
        }
        SnsMethodCalculate.markEndTimeMs("createDataItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        return dVar;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("resetData", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
        m2.j("MicroMsg.SnsChatRoomAdapter", "resetData", null);
        this.f234092o = l4.Vc().g().f284573e;
        Cursor cursor = this.f234091n;
        if (cursor != null) {
            cursor.close();
            this.f234091n = null;
        }
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        List list = this.f194328m;
        ht4.e0 e0Var = no.a.K1;
        this.f234091n = q3VarGa.D(5, list, null, this.f194327i, "");
        h();
        boolean zL0 = x8.L0(this.f234092o);
        List list2 = this.f234093p;
        if (!zL0) {
            for (jx3.w wVar : this.f234092o) {
                j1.i();
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(wVar.f284575d, true);
                if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                    list2.add(wVar.f284575d);
                }
            }
        }
        if (x8.L0(list2)) {
            list2.add(0, "recent");
        } else {
            list2.add(0, "recent_use");
            list2.add("recent");
        }
        while (this.f234091n.moveToNext()) {
            Cursor cursor2 = this.f234091n;
            String string = cursor2.getString(cursor2.getColumnIndex(d4.COL_USERNAME));
            if (!list2.contains(string)) {
                SnsMethodCalculate.markStartTimeMs("checkFilterAssociateChatRoom", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
                if (this.f234094q) {
                    z16 = !b2.C(string);
                    SnsMethodCalculate.markEndTimeMs("checkFilterAssociateChatRoom", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
                } else {
                    SnsMethodCalculate.markEndTimeMs("checkFilterAssociateChatRoom", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
                    z16 = true;
                }
                if (z16) {
                    list2.add(string);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetData", "com.tencent.mm.plugin.sns.ui.adapter.SnsChatRoomAdapter");
    }
}
