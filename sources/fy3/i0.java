package fy3;

import android.content.res.Resources;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.statistics.l0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsWsFoldDetailUI;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.w4;
import com.tencent.mm.vending.base.Vending;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import pw3.x0;

/* loaded from: classes4.dex */
public class i0 extends BaseAdapter implements w4 {

    /* renamed from: d, reason: collision with root package name */
    public final pp f234170d;

    /* renamed from: e, reason: collision with root package name */
    public final List f234171e = new ArrayList();

    public i0(SnsWsFoldDetailUI snsWsFoldDetailUI, ListView listView, com.tencent.mm.plugin.sns.ui.listener.i iVar, l1 l1Var, int i16, String str, com.tencent.mm.vending.base.p pVar) {
        this.f234170d = new pp(snsWsFoldDetailUI, listView, iVar, l1Var, i16, this);
    }

    public pp a() {
        SnsMethodCalculate.markStartTimeMs("getBaseAdapter", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        SnsMethodCalculate.markEndTimeMs("getBaseAdapter", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return this.f234170d;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public void a2(String str) {
        SnsMethodCalculate.markStartTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        this.f234170d.t();
        SnsMethodCalculate.markEndTimeMs("onNotifyChange", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
    }

    public final Pair c(b65.c cVar) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("getMediaCmtCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        int i17 = 0;
        if (cVar != null) {
            int i18 = 0;
            i16 = 0;
            while (i17 < cVar.b()) {
                h65.j jVar = (h65.j) cVar.a(i17);
                if (jVar != null && jVar.a(7) != null) {
                    int iIntValue = ((Integer) jVar.a(7)).intValue();
                    if (iIntValue == 2) {
                        i16++;
                    } else if (iIntValue == 1) {
                        i18++;
                    }
                }
                i17++;
            }
            i17 = i18;
        } else {
            i16 = 0;
        }
        Pair pair = new Pair(Integer.valueOf(i17), Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("getMediaCmtCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return pair;
    }

    public void d(SnsWsFoldDetailUI snsWsFoldDetailUI) {
        SnsMethodCalculate.markStartTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        if (snsWsFoldDetailUI != null && !snsWsFoldDetailUI.f157916z) {
            l4.xd().post(new h0(this, snsWsFoldDetailUI));
        }
        SnsMethodCalculate.markEndTimeMs("loadData", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
    }

    @Override // android.widget.Adapter, com.tencent.mm.plugin.sns.ui.w4
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        int size = this.f234171e.size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return size;
    }

    @Override // android.widget.Adapter
    public /* bridge */ /* synthetic */ Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        SnsInfo item = getItem(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return item;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        vs vsVar;
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        List list = this.f234171e;
        if (i16 >= 0 && i16 < ((ArrayList) list).size()) {
            l0.f155111l0.e0(((vs) ((ArrayList) list).get(i16)).f160856j);
        }
        View viewC = this.f234170d.c(i16, view);
        SnsMethodCalculate.markStartTimeMs("bindViewParams", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        if (viewC != null && i16 >= 0) {
            ArrayList arrayList = (ArrayList) list;
            if (i16 < arrayList.size() && (vsVar = (vs) arrayList.get(i16)) != null) {
                try {
                    HashMap map = new HashMap();
                    SnsInfo snsInfo = vsVar.f160842a;
                    int i17 = 1;
                    if (snsInfo != null) {
                        map.put("sns_feed_id", x0.t0(snsInfo.field_snsId));
                        map.put("sns_feed_username", snsInfo.getUserName());
                        map.put("sns_feed_share_name", snsInfo.getUserName());
                        map.put("sns_feed_type", Integer.valueOf(snsInfo.field_type));
                        map.put("sns_is_live", Integer.valueOf((snsInfo.field_type == 54 && fz3.e.f234392a.a()) ? 1 : 0));
                    }
                    boolean z16 = vsVar.f160863q;
                    map.put("sns_nick_name", vsVar.f160871y);
                    map.put("sns_feed_is_ad", Integer.valueOf(z16 ? 1 : 0));
                    map.put("sns_feed_position", Integer.valueOf(i16));
                    map.put("sns_is_ws", 1);
                    map.put("sns_is_ws_block", 0);
                    if (vsVar.f160844b.ContentObj.F != null) {
                        i17 = 4;
                    } else {
                        int i18 = vsVar.f160853g;
                        if (i18 != 18 && i18 != 20) {
                            i17 = 0;
                        }
                    }
                    map.put("sns_feed_tail_type", Integer.valueOf(i17));
                    b65.c cVar = vsVar.V;
                    int iB = cVar != null ? cVar.b() : 0;
                    b65.c cVar2 = vsVar.W;
                    int iB2 = cVar2 != null ? cVar2.b() : 0;
                    map.put("sns_feed_like_count", Integer.valueOf(iB));
                    map.put("sns_feed_comment_count", Integer.valueOf(iB2));
                    Pair pairC = c(vsVar.W);
                    map.put("sns_emo_cmt_cnt", pairC.first);
                    map.put("sns_img_cmt_cnt", pairC.second);
                    ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Xd(viewC, map);
                } catch (Exception unused) {
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("bindViewParams", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return viewC;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public vs l1(int i16) {
        SnsMethodCalculate.markStartTimeMs("genStruct", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        vs vsVar = (vs) this.f234171e.get(i16);
        SnsMethodCalculate.markEndTimeMs("genStruct", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return vsVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.w4
    public Vending s1() {
        SnsMethodCalculate.markStartTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        SnsMethodCalculate.markEndTimeMs("getVending", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return null;
    }

    @Override // android.widget.Adapter, com.tencent.mm.plugin.sns.ui.w4
    public SnsInfo getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        SnsInfo snsInfo = ((vs) ((ArrayList) this.f234171e).get(i16)).f160842a;
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsWsFoldDetailAdapter");
        return snsInfo;
    }
}
