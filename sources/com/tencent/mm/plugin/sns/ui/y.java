package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import wq4.q84;

/* loaded from: classes4.dex */
public class y extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f161701d;

    /* renamed from: e, reason: collision with root package name */
    public final List f161702e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final Map f161703f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Map f161704g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public int f161705h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f161706i = 0;

    /* renamed from: m, reason: collision with root package name */
    public final w f161707m;

    /* renamed from: n, reason: collision with root package name */
    public final z f161708n;

    /* renamed from: o, reason: collision with root package name */
    public final r f161709o;

    /* renamed from: p, reason: collision with root package name */
    public final String f161710p;

    /* renamed from: q, reason: collision with root package name */
    public wq4.ea f161711q;

    public y(MMActivity mMActivity, String str, w wVar, r rVar) {
        new com.tencent.mm.sdk.platformtools.q3();
        this.f161710p = "";
        this.f161701d = mMActivity;
        this.f161710p = str;
        this.f161707m = wVar;
        this.f161709o = rVar;
        this.f161708n = new z(mMActivity, new q(this));
        a();
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        z zVar = this.f161708n;
        if (zVar != null) {
            ((cx.c) ((dx.q) bv4.n0.c(dx.q.class))).getClass();
            mv0.r0.fa().getClass();
            String strA = gs1.a.a();
            SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
            zVar.f161760g = this.f161710p;
            zVar.f161761h = strA;
            zVar.a(true);
            SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.ArtistAdapterHelper");
        }
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
    }

    public final void c(int i16, ImageView imageView, x xVar) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("setImgInfo", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        q84 q84Var = (q84) getItem(i16);
        imageView.setVisibility(0);
        v vVar = new v();
        vVar.f160736b = "";
        vVar.f160735a = i16;
        imageView.setTag(vVar);
        com.tencent.mm.plugin.sns.model.l4.Na().g0(q84Var, imageView, this.f161701d.hashCode(), com.tencent.mm.storage.w6.f183865k);
        SnsMethodCalculate.markEndTimeMs("setImgInfo", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        int i16 = this.f161705h;
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        return i16;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        Object obj = ((ArrayList) this.f161702e).get(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
        x xVar;
        View view2;
        String str;
        x xVar2;
        String str2 = "com.tencent.mm.plugin.sns.ui.ArtistAdapter";
        SnsMethodCalculate.markStartTimeMs("getView", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        if (view == null) {
            x xVar3 = new x(this);
            View viewInflate = View.inflate(this.f161701d, R.layout.cqr, null);
            xVar3.f161606a = (TextView) viewInflate.findViewById(R.id.f43266nc4);
            xVar3.f161607b = (TextView) viewInflate.findViewById(R.id.f43267nc5);
            xVar3.f161608c = (ImageView) viewInflate.findViewById(R.id.haa);
            xVar3.f161609d = (ImageView) viewInflate.findViewById(R.id.hab);
            xVar3.f161610e = (ImageView) viewInflate.findViewById(R.id.hac);
            xVar3.f161611f = viewInflate.findViewById(R.id.i26);
            ImageView imageView = xVar3.f161608c;
            w wVar = this.f161707m;
            imageView.setOnClickListener(wVar.f160885a);
            xVar3.f161609d.setOnClickListener(wVar.f160886b);
            xVar3.f161610e.setOnClickListener(wVar.f160887c);
            viewInflate.setTag(xVar3);
            xVar = xVar3;
            view2 = viewInflate;
        } else {
            xVar = (x) view.getTag();
            view2 = view;
        }
        HashMap map = (HashMap) this.f161703f;
        int iIntValue = map.get(Integer.valueOf(i16)) != null ? ((Integer) map.get(Integer.valueOf(i16))).intValue() : -1;
        xVar.getClass();
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.ArtistAdapter$ViewHolder");
        xVar.f161608c.setVisibility(8);
        xVar.f161609d.setVisibility(8);
        xVar.f161610e.setVisibility(8);
        View view3 = xVar.f161611f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistAdapter$ViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/ArtistAdapter$ViewHolder", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        String str3 = xVar.f161612g.f161710p;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        if (str3.equals("en")) {
            xVar.f161606a.setVisibility(8);
            xVar.f161607b.setVisibility(4);
        } else {
            xVar.f161606a.setVisibility(4);
            xVar.f161607b.setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.ArtistAdapter$ViewHolder");
        if (iIntValue >= this.f161706i || iIntValue == -1) {
            str = "getView";
            view2.setLayoutParams(new AbsListView.LayoutParams(-1, 1));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            View view4 = view2;
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.ArtistAdapter");
        } else {
            int i17 = iIntValue - 1;
            String str4 = i17 >= 0 ? ((q84) getItem(i17)).f408101f : "";
            view2.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            View view5 = view2;
            str = "getView";
            String str5 = str4;
            x xVar4 = xVar;
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            HashMap map2 = (HashMap) this.f161704g;
            int iIntValue2 = map2.get(Integer.valueOf(i16)) != null ? ((Integer) map2.get(Integer.valueOf(i16))).intValue() : 1;
            q84 q84Var = (q84) getItem(iIntValue);
            if (!q84Var.f408101f.equals("") && q84Var.f408101f.equals(str5)) {
                xVar2 = xVar4;
            } else if (this.f161710p.equals("en")) {
                xVar2 = xVar4;
                xVar2.f161607b.setVisibility(0);
                xVar2.f161607b.setText(q84Var.f408101f + "");
                View view6 = xVar2.f161611f;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                xVar2 = xVar4;
                xVar2.f161606a.setVisibility(0);
                xVar2.f161606a.setText(q84Var.f408101f + "");
                View view7 = xVar2.f161611f;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/sns/ui/ArtistAdapter", "createView", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (iIntValue2 >= 1) {
                c(iIntValue, xVar2.f161608c, xVar2);
            }
            if (iIntValue2 >= 2) {
                c(iIntValue + 1, xVar2.f161609d, xVar2);
            }
            if (iIntValue2 >= 3) {
                c(iIntValue + 2, xVar2.f161610e, xVar2);
            }
            r rVar = this.f161709o;
            if (rVar != null) {
                wq4.ea eaVar = this.f161711q;
                SnsMethodCalculate.markStartTimeMs("onRefreshAuthor", "com.tencent.mm.plugin.sns.ui.ArtistUI$5");
                ArtistUI artistUI = ((p0) rVar).f160160a;
                if (ArtistUI.L6(artistUI) != null) {
                    ArtistUI.L6(artistUI).setVisibility(0);
                    ArtistUI.L6(artistUI).setUserName(eaVar);
                }
                SnsMethodCalculate.markEndTimeMs("onRefreshAuthor", "com.tencent.mm.plugin.sns.ui.ArtistUI$5");
            }
            str2 = "com.tencent.mm.plugin.sns.ui.ArtistAdapter";
            SnsMethodCalculate.markEndTimeMs("createView", str2);
        }
        SnsMethodCalculate.markEndTimeMs(str, str2);
        return view2;
    }
}
