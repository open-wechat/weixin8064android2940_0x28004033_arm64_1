package fy3;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.ws;
import com.tencent.mm.sdk.platformtools.m2;
import gl.sa;
import gx3.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import pw3.x0;
import wq4.nu2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class w extends e {
    public final Activity B;
    public int C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(boolean z16, v snsClick, Activity context, String userName) {
        super(z16, context, snsClick, userName);
        kotlin.jvm.internal.o.g(snsClick, "snsClick");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.B = context;
    }

    @Override // fy3.e
    public boolean A() {
        SnsMethodCalculate.markStartTimeMs("isSearchModeEnd", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        SnsMethodCalculate.markEndTimeMs("isSearchModeEnd", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return false;
    }

    public final ArrayList H(String clickSnsId, int i16) {
        SnsMethodCalculate.markStartTimeMs("makeGalleryItems", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        kotlin.jvm.internal.o.g(clickSnsId, "clickSnsId");
        ArrayList arrayList = new ArrayList();
        this.C = i16;
        List list = this.f234103e;
        int size = ((ArrayList) list).size();
        int i17 = 0;
        while (i17 < size) {
            SnsInfo snsInfo = (SnsInfo) ((ArrayList) list).get(i17);
            String snsId = snsInfo.getSnsId();
            int iJ = cy3.e.f206849a.j(snsInfo);
            if (snsInfo.getTimeLine().ContentObj != null && snsInfo.getTimeLine().ContentObj.f408750h.size() != 0 && (snsInfo.isPhoto() || snsInfo.getTimeLine().ContentObj.f408747e == 15)) {
                if (snsId.equals(clickSnsId)) {
                    this.C = arrayList.size();
                }
                Iterator it = snsInfo.getTimeLine().ContentObj.f408750h.iterator();
                int i18 = 0;
                while (it.hasNext()) {
                    q84 q84Var = (q84) it.next();
                    nu2 nu2Var = new nu2();
                    nu2Var.f406016d = q84Var;
                    nu2Var.f406017e = r2.i("sns_table_", iJ);
                    nu2Var.f406018f = snsInfo.getCreateTime();
                    nu2Var.f406019g = i18;
                    arrayList.add(nu2Var);
                    i18++;
                    i17 = i17;
                }
            }
            i17++;
        }
        SnsMethodCalculate.markEndTimeMs("makeGalleryItems", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return arrayList;
    }

    @Override // fy3.e
    public void c(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("browseFeed", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        y0 y0Var = y0.f256936a;
        SnsMethodCalculate.markStartTimeMs("browseFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        if (snsInfo != null) {
            String strS0 = x0.s0(snsInfo.field_snsId);
            ArrayList arrayList = y0.f256937b;
            if (!arrayList.contains(strS0)) {
                arrayList.add(strS0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("browseFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        SnsMethodCalculate.markEndTimeMs("browseFeed", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        int size = ((ArrayList) this.f234103e).size();
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return size;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        Object obj = ((ArrayList) this.f234103e).get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        int iIntValue;
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        Map map = this.f234106h;
        if (((HashMap) map).get(Integer.valueOf(i16)) != null) {
            Object obj = ((HashMap) map).get(Integer.valueOf(i16));
            kotlin.jvm.internal.o.d(obj);
            iIntValue = ((Number) obj).intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue == -1) {
            m2.e("MicroMsg.SnsStarListAdapter", "unknow error " + iIntValue, null);
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
            return -1;
        }
        SnsInfo snsInfo = (SnsInfo) getItem(iIntValue);
        int i17 = snsInfo.getTimeLine().ContentObj.f408747e;
        if (i17 != 1) {
            if (i17 == 4) {
                if (kotlin.jvm.internal.o.b("wx5aa333606550dfd5", snsInfo.getTimeLine().AppInfo != null ? snsInfo.getTimeLine().AppInfo.f397209d : "")) {
                    SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                    return 6;
                }
                ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_new_music_type_flag, v55.y.RepairerConfig_Mv_CardDownLevel_Int, 0);
                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                return 1;
            }
            if (i17 == 15) {
                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                return 2;
            }
            if (i17 == 21) {
                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                return 3;
            }
            if (i17 != 59 && i17 != 28 && i17 != 29) {
                if (i17 == 33) {
                    SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                    return 5;
                }
                if (i17 != 34) {
                    switch (i17) {
                        case 36:
                        case 37:
                        case 38:
                            break;
                        case 39:
                            int i18 = snsInfo.getTimeLine().ContentObj.f408760u;
                            if (i18 == 3 || i18 == 100000000) {
                                SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                                return 4;
                            }
                            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                            return 1;
                        default:
                            switch (i17) {
                                case 42:
                                    SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                                    return 6;
                                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                                case 44:
                                case 45:
                                case 46:
                                    break;
                                case 47:
                                    Activity context = this.B;
                                    kotlin.jvm.internal.o.f(context, "context");
                                    if (z04.f.d(context, snsInfo.getTimeLine())) {
                                        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                                        return 6;
                                    }
                                    SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                                    return 1;
                                default:
                                    switch (i17) {
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 55:
                                        case 56:
                                            break;
                                        case 54:
                                            break;
                                        default:
                                            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
                                            return 1;
                                    }
                            }
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
            return 4;
        }
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return 0;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        int itemViewType = getItemViewType(i16);
        m2.j("MicroMsg.SnsStarListAdapter", "position " + itemViewType, null);
        View viewP = itemViewType != 0 ? itemViewType != 2 ? itemViewType != 3 ? itemViewType != 4 ? itemViewType != 5 ? itemViewType != 6 ? p(i16, view) : o(i16, view) : n(i16, view) : l(i16, view) : m(i16, view) : r(i16, view) : q(i16, view);
        SnsMethodCalculate.markEndTimeMs("getView", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return viewP;
    }

    @Override // fy3.e
    public boolean h(int i16, long j16) {
        SnsMethodCalculate.markStartTimeMs("checkDateTvDisplay", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        SnsMethodCalculate.markEndTimeMs("checkDateTvDisplay", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return true;
    }

    @Override // fy3.e
    public boolean j() {
        SnsMethodCalculate.markStartTimeMs("checkToShowStarIcon", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        SnsMethodCalculate.markEndTimeMs("checkToShowStarIcon", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return false;
    }

    @Override // fy3.e
    public void k(TextView yearTv, int i16, int i17) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("checkYearTvView", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        kotlin.jvm.internal.o.g(yearTv, "yearTv");
        int i18 = i16 / 10000;
        int i19 = i17 / 10000;
        d(yearTv);
        Activity activity = this.B;
        if (i18 == 0) {
            if (ws.f() != i19) {
                B(yearTv);
                String string = activity.getResources().getString(R.string.jh6);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i19)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                yearTv.setText(str);
                yearTv.setVisibility(0);
                d(yearTv);
            }
        } else if (i19 != i18) {
            B(yearTv);
            String string2 = activity.getResources().getString(R.string.jh6);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(i19)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            yearTv.setText(str2);
            yearTv.setVisibility(0);
            d(yearTv);
        }
        SnsMethodCalculate.markEndTimeMs("checkYearTvView", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
    }

    @Override // fy3.e
    public SnsInfo t(SnsInfo snsInfo, int i16) {
        SnsMethodCalculate.markStartTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        if (!(snsInfo != null && this.f234115t == snsInfo.localid)) {
            SnsMethodCalculate.markEndTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
            return null;
        }
        cy3.e eVar = cy3.e.f206849a;
        String localid = snsInfo.getLocalid();
        kotlin.jvm.internal.o.f(localid, "getLocalid(...)");
        SnsMethodCalculate.markStartTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        int iM = r2.m(localid);
        ht4.i0 i0VarF = eVar.f();
        lt4.d0 d0VarI = sa.f252494y.i();
        d0VarI.f300465d = sa.f252495z.j(localid);
        sa saVar = (sa) d0VarI.a().o(i0VarF, sa.class);
        StringBuilder sb6 = new StringBuilder("getByLocalId >> ");
        sb6.append(localid);
        sb6.append(", ");
        sb6.append(iM);
        sb6.append(", ");
        sb6.append(saVar != null);
        m2.j("MicroMsg.SnsStarSnsInfoStorage", sb6.toString(), null);
        SnsInfo snsInfoN = eVar.n(saVar);
        SnsMethodCalculate.markEndTimeMs("getByLocalId", "com.tencent.mm.plugin.sns.storage.star.SnsStarSnsInfoStorage");
        this.f234115t = -1;
        if (snsInfoN == null) {
            m2.e("MicroMsg.SnsStarListAdapter", "getLastestSnsInfo failed to sight update snsInfo, fixPos:%d, localId:%s", Integer.valueOf(i16), Integer.valueOf(snsInfo.localid));
            SnsMethodCalculate.markEndTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
            return null;
        }
        m2.j("MicroMsg.SnsStarListAdapter", "getLastestSnsInfo success to update snsInfo, fixPos:%d, localId:%s", Integer.valueOf(i16), Integer.valueOf(snsInfo.localid));
        ((ArrayList) this.f234103e).set(i16, snsInfoN);
        SnsMethodCalculate.markEndTimeMs("getLastestSnsInfo", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return snsInfoN;
    }

    @Override // fy3.e
    public int v() {
        SnsMethodCalculate.markStartTimeMs("getPositionTop", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        SnsMethodCalculate.markEndTimeMs("getPositionTop", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return 0;
    }

    @Override // fy3.e
    public boolean z(int i16) {
        SnsMethodCalculate.markStartTimeMs("isPositionGoToPhoto", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        SnsMethodCalculate.markEndTimeMs("isPositionGoToPhoto", "com.tencent.mm.plugin.sns.ui.adapter.SnsStarListAdapter");
        return false;
    }
}
