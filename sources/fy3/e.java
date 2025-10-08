package fy3;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.model.z1;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.MaskLinearLayout;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vk;
import com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView;
import com.tencent.mm.plugin.sns.ui.ws;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.EndMaskView;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import cw3.q0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import pw3.c1;
import pw3.d1;
import pw3.x0;
import qo4.q1;
import r53.i3;
import rg0.j1;
import s74.m0;
import vr.v1;
import wq4.fy5;
import wq4.gd;
import wq4.i24;
import wq4.q84;
import wq4.r50;
import wq4.rh4;
import wq4.s84;

/* loaded from: classes4.dex */
public abstract class e extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f234102d;

    /* renamed from: f, reason: collision with root package name */
    public final String f234104f;

    /* renamed from: g, reason: collision with root package name */
    public final v f234105g;

    /* renamed from: n, reason: collision with root package name */
    public boolean f234109n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f234110o;

    /* renamed from: s, reason: collision with root package name */
    public final String f234114s;

    /* renamed from: u, reason: collision with root package name */
    public final w6 f234116u;

    /* renamed from: v, reason: collision with root package name */
    public final h7 f234117v;

    /* renamed from: e, reason: collision with root package name */
    public final List f234103e = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final Map f234106h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final Map f234107i = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Map f234108m = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public int f234111p = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f234112q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f234113r = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f234115t = -1;

    /* renamed from: w, reason: collision with root package name */
    public int f234118w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f234119x = Integer.MAX_VALUE;

    /* renamed from: y, reason: collision with root package name */
    public int f234120y = 0;

    /* renamed from: z, reason: collision with root package name */
    public boolean f234121z = false;
    public final View.OnClickListener A = new g(this);

    public e(boolean z16, Activity activity, v vVar, String str) {
        this.f234104f = "";
        this.f234109n = false;
        this.f234114s = "";
        this.f234117v = null;
        this.f234110o = z16;
        this.f234114s = str;
        this.f234102d = activity;
        this.f234105g = vVar;
        this.f234117v = l4.Ta();
        SnsMethodCalculate.markStartTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        String strN = k2.n(activity.getSharedPreferences(a3.e(), 0), activity);
        if (strN.equals("zh_CN") || strN.equals("en") || strN.equals("zh_TW")) {
            SnsMethodCalculate.markEndTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        } else {
            strN = strN.equals("zh_HK") ? "zh_TW" : "en";
            SnsMethodCalculate.markEndTimeMs("filterLan", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        }
        this.f234104f = strN;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        j1.i();
        if (str.equals((String) j1.u().d().l(2, null))) {
            this.f234109n = true;
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        if (this.f234109n) {
            this.f234116u = w6.a();
            return;
        }
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null || !d3VarN.u2()) {
            this.f234116u = new w6("album_stranger");
        } else {
            this.f234116u = new w6("album_friend");
        }
    }

    public static void a(e eVar, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        eVar.getClass();
        SnsMethodCalculate.markStartTimeMs("changeSize", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i16;
        layoutParams.height = i16;
        view.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("changeSize", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public abstract boolean A();

    public void B(View view) {
        SnsMethodCalculate.markStartTimeMs("resetLayoutParams", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (view.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            if (iIntValue == 1) {
                layoutParams.topMargin = 0;
                view.setLayoutParams(layoutParams);
            } else {
                layoutParams.topMargin = this.f234102d.getResources().getDimensionPixelSize(R.dimen.f37422ab5);
                view.setLayoutParams(layoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("resetLayoutParams", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public boolean C(SnsInfo snsInfo, SnsObject snsObject, SnsAlbumThumbStateIconView snsAlbumThumbStateIconView, boolean z16) throws Resources.NotFoundException {
        boolean z17;
        String str;
        SnsMethodCalculate.markStartTimeMs("setGroupIcon", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("setGroupIcon", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return false;
        }
        c1 c1Var = d1.f331405a;
        boolean zB = c1Var.b(snsObject.ExtFlag);
        if (this.f234109n && zB && (str = this.f234114s) != null && str.equals(snsInfo.getUserName())) {
            if (z16) {
                snsAlbumThumbStateIconView.b(com.tencent.mm.plugin.sns.ui.widget.c1.f161241d);
            } else {
                snsAlbumThumbStateIconView.a(com.tencent.mm.plugin.sns.ui.widget.c1.f161241d);
            }
            snsAlbumThumbStateIconView.setVisibility(0);
        }
        if (s5.i(snsInfo.getLocalPrivate(), this.f234109n)) {
            if (z16) {
                snsAlbumThumbStateIconView.b(com.tencent.mm.plugin.sns.ui.widget.c1.f161242e);
            } else {
                snsAlbumThumbStateIconView.a(com.tencent.mm.plugin.sns.ui.widget.c1.f161242e);
            }
            snsAlbumThumbStateIconView.setVisibility(0);
            z17 = true;
        } else {
            z17 = false;
        }
        c1Var.i("MicroMsg.SnsSelfBaseAdapter", snsObject, true);
        m2.j("MicroMsg.SnsSelfBaseAdapter", "setGroupIcon: isShowGroup:%b, snsId:%s, localId:%d, snsObjectId:%s, isShowPrivateIcon:%b", Boolean.valueOf(zB), snsInfo.getSnsId(), Integer.valueOf(snsInfo.localid), String.valueOf(snsObject.Id), Boolean.valueOf(z17));
        boolean z18 = snsAlbumThumbStateIconView.getVisibility() == 0;
        SnsMethodCalculate.markEndTimeMs("setGroupIcon", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return z18;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(int r27, com.tencent.mm.ui.widget.QFadeImageView r28, android.widget.TextView r29, com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView r30, android.widget.TextView r31, int r32, boolean r33, fy3.k r34, int r35) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 826
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy3.e.D(int, com.tencent.mm.ui.widget.QFadeImageView, android.widget.TextView, com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView, android.widget.TextView, int, boolean, fy3.k, int):void");
    }

    public void E(View view, View view2, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("setItemContentDescription", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        view2.setContentDescription(str2);
        if (x8.K0(str)) {
            view.setContentDescription("");
        } else {
            view.setContentDescription(str + "," + str2);
        }
        SnsMethodCalculate.markEndTimeMs("setItemContentDescription", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public void F(int i16) {
        SnsMethodCalculate.markStartTimeMs("setLastClickSnsInfoLocalId", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        this.f234115t = i16;
        SnsMethodCalculate.markEndTimeMs("setLastClickSnsInfoLocalId", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public final void G(View view, View view2, int i16) {
        SnsMethodCalculate.markStartTimeMs("setStarAndLiveTagViewVisible", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        SnsObject snsObjectF = s5.f((SnsInfo) getItem(i16));
        if (j()) {
            if (snsObjectF.InTopList == 1) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarAndLiveTagViewVisible", "(Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarAndLiveTagViewVisible", "(Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarAndLiveTagViewVisible", "(Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarAndLiveTagViewVisible", "(Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        SnsMethodCalculate.markEndTimeMs("setStarAndLiveTagViewVisible", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public abstract void c(SnsInfo snsInfo);

    public void d(TextView textView) {
        SnsMethodCalculate.markStartTimeMs("calculateYearHeight", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        if (this.f234118w <= 0) {
            textView.post(new f(this, textView));
        }
        SnsMethodCalculate.markEndTimeMs("calculateYearHeight", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public final void f(TextView textView, TextView textView2, long j16) throws Resources.NotFoundException {
        String str;
        Object string;
        SnsMethodCalculate.markStartTimeMs("cerateTimeView", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        long j17 = 1000 * j16;
        String str2 = this.f234104f;
        boolean z16 = !str2.equals("en");
        Map map = ws.f161476a;
        SnsMethodCalculate.markStartTimeMs("formatTimeInGrid", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        CharSequence charSequence = "";
        Activity activity = this.f234102d;
        if (j17 < 3600000) {
            SnsMethodCalculate.markEndTimeMs("formatTimeInGrid", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
            str = "cerateTimeView";
            string = "";
        } else {
            str = "cerateTimeView";
            GregorianCalendar gregorianCalendar2 = new GregorianCalendar(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5));
            long timeInMillis = j17 - gregorianCalendar2.getTimeInMillis();
            if (timeInMillis <= 0 || timeInMillis > 86400000 || !z16) {
                long timeInMillis2 = (j17 - gregorianCalendar2.getTimeInMillis()) + 86400000;
                if (timeInMillis2 <= 0 || timeInMillis2 > 86400000 || !z16) {
                    new GregorianCalendar().setTimeInMillis(j17);
                    string = DateFormat.format(activity.getString(R.string.f47983fc3), j17);
                    SnsMethodCalculate.markEndTimeMs("formatTimeInGrid", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
                } else {
                    string = activity.getString(R.string.fdi);
                    SnsMethodCalculate.markEndTimeMs("formatTimeInGrid", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
                }
            } else {
                string = activity.getString(R.string.fd_);
                SnsMethodCalculate.markEndTimeMs("formatTimeInGrid", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
            }
        }
        String str3 = (String) string;
        textView2.setTextSize(0, is4.a.f(activity, R.dimen.f37419aj2));
        textView.setTextSize(0, is4.a.f(activity, R.dimen.f37418aj1));
        if (str3.indexOf(":") > 0) {
            String[] strArrSplit = str3.split(":");
            if (strArrSplit[1].length() < 2) {
                strArrSplit[1] = "0" + strArrSplit[1];
            }
            textView.setText(strArrSplit[0]);
            textView2.setText(strArrSplit[1]);
            textView2.setVisibility(0);
            textView.setVisibility(0);
            textView2.setContentDescription(String.format(activity.getResources().getString(R.string.f48959j91), strArrSplit[0], strArrSplit[1]));
        } else if (str3.indexOf("/") > 0) {
            String[] strArrSplit2 = str3.split("/");
            if (strArrSplit2[1].length() < 2) {
                strArrSplit2[1] = "0" + strArrSplit2[1];
            }
            String str4 = strArrSplit2[0];
            SnsMethodCalculate.markStartTimeMs("getMonth", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
            HashMap map2 = (HashMap) ws.f161476a;
            if (map2.get(str2) == null) {
                ws.g(activity, str2);
            }
            int iO = x8.O(str4, 0);
            List list = (List) map2.get(str2);
            if (iO >= list.size() || list.get(iO) == null || ((String) list.get(iO)).equals("")) {
                ws.g(activity, str2);
            }
            List list2 = (List) map2.get(str2);
            if (iO < list2.size()) {
                charSequence = (String) list2.get(iO);
                SnsMethodCalculate.markEndTimeMs("getMonth", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
            } else {
                SnsMethodCalculate.markEndTimeMs("getMonth", "com.tencent.mm.plugin.sns.ui.SnsTimeUtil");
            }
            strArrSplit2[0] = charSequence;
            textView.setText(charSequence);
            textView2.setText(strArrSplit2[1]);
            textView2.setVisibility(0);
            textView.setVisibility(0);
            textView2.setContentDescription(String.format(activity.getResources().getString(R.string.f48959j91), strArrSplit2[0], strArrSplit2[1]));
        } else {
            textView2.setContentDescription(str3.concat(""));
            textView2.setVisibility(0);
            textView2.setText(str3.concat(""));
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public final void g(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("changeDescAndLinkPadding", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        if (view.getVisibility() == 0) {
            int paddingTop = view.getPaddingTop();
            view2.setPadding(paddingTop, 0, paddingTop, paddingTop);
        } else {
            int iH = is4.a.h(view2.getContext(), R.dimen.f37420aj3);
            view2.setPadding(iH, iH, iH, iH);
        }
        SnsMethodCalculate.markEndTimeMs("changeDescAndLinkPadding", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
    }

    public abstract boolean h(int i16, long j16);

    public abstract boolean j();

    public abstract void k(TextView textView, int i16, int i17);

    /* JADX WARN: Removed duplicated region for block: B:166:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0d54  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0d62  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0d6f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0d9c  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0def  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0dfa  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0e0f  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0e1f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0e65  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0233 A[PHI: r10
  0x0233: PHI (r10v83 int) = (r10v16 int), (r10v16 int), (r10v84 int) binds: [B:29:0x022b, B:31:0x0231, B:26:0x0226] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0484  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View l(int r42, android.view.View r43) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 3833
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy3.e.l(int, android.view.View):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    public View m(int i16, View view) throws Exception {
        k kVar;
        View view2;
        int head;
        boolean zI;
        boolean z16;
        int i17;
        boolean z17;
        ?? r122;
        View view3;
        SnsMethodCalculate.markStartTimeMs("createViewHB", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        v vVar = this.f234105g;
        Activity activity = this.f234102d;
        if (view == null || view.getTag() == null || !(view.getTag() instanceof k)) {
            k kVar2 = new k(this);
            View viewInflate = ad.b(activity).inflate(R.layout.f45514ct1, (ViewGroup) null);
            kVar2.f234149c = (TextView) viewInflate.findViewById(R.id.n7u);
            kVar2.f234148b = (TextView) viewInflate.findViewById(R.id.n_7);
            kVar2.f234150d = (TextView) viewInflate.findViewById(R.id.f43273nd4);
            kVar2.f234190l = (MaskImageView) viewInflate.findViewById(R.id.haa);
            kVar2.f234191m = (MaskImageView) viewInflate.findViewById(R.id.hab);
            kVar2.f234192n = (MaskImageView) viewInflate.findViewById(R.id.hac);
            kVar2.f234193o = (FrameLayout) viewInflate.findViewById(R.id.qqg);
            kVar2.f234194p = (MMNeat7extView) viewInflate.findViewById(R.id.f40666cu2);
            kVar2.f234195q = (TextView) viewInflate.findViewById(R.id.png);
            kVar2.f234196r = (TextView) viewInflate.findViewById(R.id.f43869qy1);
            kVar2.f234197s = (TextView) viewInflate.findViewById(R.id.f43870qy2);
            kVar2.f234198t = viewInflate.findViewById(R.id.cuh);
            kVar2.f234153g = (TextView) viewInflate.findViewById(R.id.f39474md);
            kVar2.f234151e = (LinearLayout) viewInflate.findViewById(R.id.i27);
            kVar2.f234152f = (ImageView) viewInflate.findViewById(R.id.f42106io4);
            kVar2.f234154h = (LinearLayout) viewInflate.findViewById(R.id.i3x);
            kVar2.f234155i = viewInflate.findViewById(R.id.i26);
            kVar2.f234193o.setOnClickListener(vVar.f234229e);
            kVar2.f234190l.setOnClickListener(vVar.f234229e);
            View viewFindViewById = viewInflate.findViewById(R.id.qx6);
            kVar2.F = viewFindViewById;
            kVar2.C = (WeImageView) viewFindViewById.findViewById(R.id.f43302ng4);
            kVar2.f234204z = (SnsAlbumThumbStateIconView) kVar2.F.findViewById(R.id.gu8);
            View viewFindViewById2 = viewInflate.findViewById(R.id.qx7);
            kVar2.G = viewFindViewById2;
            kVar2.D = (WeImageView) viewFindViewById2.findViewById(R.id.f43302ng4);
            kVar2.A = (SnsAlbumThumbStateIconView) kVar2.G.findViewById(R.id.gu8);
            View viewFindViewById3 = viewInflate.findViewById(R.id.qx8);
            kVar2.H = viewFindViewById3;
            kVar2.E = (WeImageView) viewFindViewById3.findViewById(R.id.f43302ng4);
            kVar2.B = (SnsAlbumThumbStateIconView) kVar2.H.findViewById(R.id.gu8);
            kVar2.f234200v = (TextView) viewInflate.findViewById(R.id.okc);
            kVar2.f234201w = (TextView) viewInflate.findViewById(R.id.okc);
            kVar2.f234202x = (TextView) viewInflate.findViewById(R.id.okc);
            MaskLinearLayout maskLinearLayout = (MaskLinearLayout) viewInflate.findViewById(R.id.n9w);
            kVar2.f234203y = maskLinearLayout;
            maskLinearLayout.b(kVar2.f234190l);
            kVar2.f234156j = (EndMaskView) viewInflate.findViewById(R.id.f41559gf5);
            viewInflate.setTag(kVar2);
            kVar = kVar2;
            view2 = viewInflate;
        } else {
            view2 = view;
            kVar = (k) view.getTag();
        }
        l4.Na().Q(kVar.f234190l);
        l4.Na().Q(kVar.f234191m);
        l4.Na().Q(kVar.f234192n);
        Map map = this.f234106h;
        int iIntValue = ((HashMap) map).get(Integer.valueOf(i16)) != null ? ((Integer) ((HashMap) map).get(Integer.valueOf(i16))).intValue() : -1;
        kVar.a();
        kVar.f234150d.setTag(Integer.valueOf(i16));
        kVar.f234203y.settouchEnable(false);
        kVar.f234203y.setBackgroundResource(0);
        kVar.f234203y.setDescendantFocusability(131072);
        kVar.f234203y.setClickable(false);
        kVar.f234190l.settouchEnable(true);
        kVar.f234190l.setClickable(true);
        kVar.f234203y.setOnClickListener(null);
        if (iIntValue >= this.f234111p || iIntValue == -1) {
            View view4 = view2;
            view4.setLayoutParams(new AbsListView.LayoutParams(-1, 1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("createViewHB", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return view4;
        }
        int i18 = iIntValue - 1;
        if (i18 >= 0) {
            SnsInfo snsInfo = (SnsInfo) getItem(i18);
            head = snsInfo.getHead();
            zI = s5.i(snsInfo.getLocalPrivate(), this.f234109n);
        } else {
            head = -1;
            zI = false;
        }
        view2.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsInfo snsInfo2 = (SnsInfo) getItem(iIntValue);
        snsInfo2.getTimeLine();
        if ((this.f234109n && i16 == v()) || head == -1 || snsInfo2.getHead() != head) {
            if (h(i16, snsInfo2.field_snsId)) {
                f(kVar.f234148b, kVar.f234149c, snsInfo2.getCreateTime());
            }
            String strU = u(iIntValue, snsInfo2.getHead(), new PInt());
            if (!x8.K0(strU)) {
                kVar.f234153g.setText(strU);
                kVar.f234153g.setVisibility(0);
            }
            View view5 = kVar.f234155i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z16 = false;
        } else {
            z16 = zI;
        }
        k(kVar.f234150d, head, snsInfo2.getHead());
        long j16 = this.f234112q;
        if (j16 == 0 || snsInfo2.field_snsId != j16) {
            kVar.f234156j.setVisibility(8);
            kVar.f234151e.setVisibility(0);
        } else {
            kVar.f234156j.setVisibility(0);
            kVar.f234156j.c(y(), is4.a.r(activity, R.string.f48992jd2), new View.OnClickListener() { // from class: fy3.e$$a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    e eVar = this.f234122d;
                    eVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$createViewHB$6", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(view6);
                    Object[] array = arrayList4.toArray();
                    arrayList4.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", eVar, array);
                    Intent intent = new Intent();
                    intent.putExtra("enter_scene", 2);
                    oq4.l.j(eVar.f234102d, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14098, 8);
                    ie0.a.h(eVar, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("lambda$createViewHB$6", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                }
            });
            kVar.f234151e.setVisibility(8);
        }
        if (this.f234109n) {
            z17 = true;
            if (i16 == 1) {
                kVar.f234193o.setVisibility(0);
                kVar.f234193o.setContentDescription(activity.getString(R.string.f49014jg2));
                kVar.f234190l.setVisibility(8);
                kVar.f234194p.b(this.f234113r == 1 ? activity.getString(R.string.jh9) : "");
                kVar.f234194p.setVisibility(0);
                View view6 = kVar.f234198t;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                u uVar = new u();
                uVar.f234223b = -1;
                uVar.f234222a = -1;
                kVar.f234193o.setTag(uVar);
                SnsMethodCalculate.markEndTimeMs("createViewHB", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                return view2;
            }
            i17 = 8;
        } else {
            i17 = 8;
            z17 = true;
        }
        int i19 = i17;
        int i26 = iIntValue;
        k kVar3 = kVar;
        View view7 = view2;
        D(iIntValue, kVar.f234190l, kVar.f234195q, kVar.f234204z, kVar.f234200v, 1, z16, kVar, i16);
        WeImageView weImageView = kVar3.C;
        SnsMethodCalculate.markStartTimeMs("setStarViewVisible", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        SnsObject snsObjectF = s5.f((SnsInfo) getItem(i26));
        if (!j()) {
            r122 = 0;
            view3 = view7;
        } else if (snsObjectF.InTopList == 1) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(weImageView, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarViewVisible", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList5.get(0)).intValue());
            view3 = view7;
            r122 = 0;
            ie0.a.f(weImageView, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarViewVisible", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            r122 = 0;
            view3 = view7;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(Integer.valueOf(i19));
            Collections.reverse(arrayList6);
            ie0.a.d(weImageView, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarViewVisible", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(weImageView, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "setStarViewVisible", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("setStarViewVisible", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        if (kVar3.f234204z.getVisibility() == 0 || kVar3.C.getVisibility() == 0) {
            View view8 = kVar3.F;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(Integer.valueOf((int) r122));
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(r122)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view9 = kVar3.F;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(Integer.valueOf(i19));
            Collections.reverse(arrayList8);
            ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList8.get(r122)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewHB", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsInfo snsInfo3 = (SnsInfo) getItem(i26);
        if (!x8.K0(snsInfo3.getTimeLine().ContentDesc) && snsInfo3.isPhoto()) {
            kVar3.f234203y.setDescendantFocusability(393216);
            kVar3.f234203y.setClickable(true);
            kVar3.f234190l.setClickable(r122);
            kVar3.f234190l.settouchEnable(r122);
            kVar3.f234203y.setOnClickListener(vVar.f234229e);
            kVar3.f234203y.settouchEnable(true);
            int i27 = snsInfo2.localid;
            u uVar2 = new u();
            uVar2.f234223b = i27;
            uVar2.f234224c = snsInfo2.getSnsId();
            Map map2 = this.f234108m;
            if (((HashMap) map2).get(Integer.valueOf(i16)) != null) {
                uVar2.f234222a = ((Integer) ((HashMap) map2).get(Integer.valueOf(i16))).intValue();
            } else {
                uVar2.f234222a = r122;
            }
            kVar3.f234203y.setTag(uVar2);
        }
        c(snsInfo3);
        View view10 = view3;
        view10.setDrawingCacheEnabled(r122);
        SnsMethodCalculate.markEndTimeMs("createViewHB", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return view10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v28 */
    public View n(int i16, View view) throws Exception {
        j jVar;
        View view2;
        int iIntValue;
        int i17;
        int i18;
        String str;
        ?? r26;
        int i19;
        SnsMethodCalculate.markStartTimeMs("createViewMpVideoFeed", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        Activity activity = this.f234102d;
        if (view == null || view.getTag() == null || !(view.getTag() instanceof j)) {
            jVar = new j(this);
            View viewInflate = ad.b(activity).inflate(R.layout.f45513ct0, (ViewGroup) null);
            jVar.f234147a = viewInflate.findViewById(R.id.chj);
            jVar.f234149c = (TextView) viewInflate.findViewById(R.id.n7u);
            jVar.f234148b = (TextView) viewInflate.findViewById(R.id.n_7);
            jVar.f234150d = (TextView) viewInflate.findViewById(R.id.f43273nd4);
            jVar.f234153g = (TextView) viewInflate.findViewById(R.id.f39474md);
            jVar.f234155i = viewInflate.findViewById(R.id.i26);
            jVar.f234153g = (TextView) viewInflate.findViewById(R.id.f39474md);
            jVar.f234151e = (LinearLayout) viewInflate.findViewById(R.id.i27);
            jVar.f234152f = (ImageView) viewInflate.findViewById(R.id.f42106io4);
            jVar.f234154h = (LinearLayout) viewInflate.findViewById(R.id.i3x);
            jVar.f234172l = (MMNeat7extView) viewInflate.findViewById(R.id.cut);
            jVar.f234173m = (TagImageView) viewInflate.findViewById(R.id.h9t);
            jVar.f234175o = (ImageView) viewInflate.findViewById(R.id.nh7);
            jVar.f234176p = (TextView) viewInflate.findViewById(R.id.odj);
            jVar.f234177q = (TextView) viewInflate.findViewById(R.id.m4o);
            jVar.f234147a.setOnClickListener(this.f234105g.f234228d);
            View viewFindViewById = viewInflate.findViewById(R.id.jdl);
            jVar.f234178r = viewFindViewById;
            viewFindViewById.setBackground(null);
            jVar.f234174n = (TextView) viewInflate.findViewById(R.id.chh);
            jVar.f234179s = (SnsAlbumThumbStateIconView) viewInflate.findViewById(R.id.gu8);
            jVar.f234180t = (WeImageView) viewInflate.findViewById(R.id.f43302ng4);
            jVar.f234181u = viewInflate.findViewById(R.id.nh_);
            jVar.f234156j = (EndMaskView) viewInflate.findViewById(R.id.f41559gf5);
            viewInflate.setTag(jVar);
            x0.A0(jVar.f234173m, activity);
            view2 = viewInflate;
        } else {
            jVar = (j) view.getTag();
            view2 = view;
        }
        jVar.f234150d.setTag(Integer.valueOf(i16));
        Map map = this.f234106h;
        if (((HashMap) map).get(Integer.valueOf(i16)) != null) {
            iIntValue = ((Integer) ((HashMap) map).get(Integer.valueOf(i16))).intValue();
        } else {
            iIntValue = -1;
        }
        jVar.a();
        if (iIntValue >= this.f234111p || iIntValue == -1) {
            view2.setLayoutParams(new AbsListView.LayoutParams(-1, 1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("createViewMpVideoFeed", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return view2;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i26 = iIntValue - 1;
        if (i26 >= 0) {
            SnsInfo snsInfo = (SnsInfo) getItem(i26);
            int head = snsInfo.getHead();
            s5.i(snsInfo.getLocalPrivate(), this.f234109n);
            i17 = head;
        } else {
            i17 = -1;
        }
        view2.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsInfo snsInfo2 = (SnsInfo) getItem(iIntValue);
        TimeLineObject timeLine = snsInfo2.getTimeLine();
        if ((this.f234109n && i16 == v()) || i17 == -1 || snsInfo2.getHead() != i17) {
            if (h(i16, snsInfo2.field_snsId)) {
                f(jVar.f234148b, jVar.f234149c, snsInfo2.getCreateTime());
            }
            String strU = u(iIntValue, snsInfo2.getHead(), new PInt());
            if (!x8.K0(strU)) {
                jVar.f234153g.setText(strU);
                jVar.f234153g.setVisibility(0);
            }
            View view3 = jVar.f234155i;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        k(jVar.f234150d, i17, snsInfo2.getHead());
        long j16 = this.f234112q;
        if (j16 == 0 || snsInfo2.field_snsId != j16) {
            i18 = 8;
            jVar.f234156j.setVisibility(8);
            jVar.f234151e.setVisibility(0);
        } else {
            jVar.f234156j.setVisibility(0);
            jVar.f234156j.c(y(), is4.a.r(activity, R.string.f48992jd2), new View.OnClickListener() { // from class: fy3.e$$c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    e eVar = this.f234124d;
                    eVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$createViewMpVideoFeed$5", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(view4);
                    Object[] array = arrayList5.toArray();
                    arrayList5.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", eVar, array);
                    Intent intent = new Intent();
                    intent.putExtra("enter_scene", 2);
                    oq4.l.j(eVar.f234102d, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14098, 8);
                    ie0.a.h(eVar, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("lambda$createViewMpVideoFeed$5", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                }
            });
            i18 = 8;
            jVar.f234151e.setVisibility(8);
        }
        u uVar = new u();
        uVar.f234223b = snsInfo2.localid;
        Map map2 = this.f234108m;
        if (((HashMap) map2).get(Integer.valueOf(i16)) != null) {
            uVar.f234222a = ((Integer) ((HashMap) map2).get(Integer.valueOf(i16))).intValue();
        } else {
            uVar.f234222a = 0;
        }
        jVar.f234147a.setTag(uVar);
        if (x8.K0(timeLine.ContentDesc)) {
            jVar.f234172l.setVisibility(i18);
        } else {
            jVar.f234172l.setVisibility(0);
            MMNeat7extView mMNeat7extView = jVar.f234172l;
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String str2 = timeLine.ContentDesc;
            float textSize = jVar.f234172l.getTextSize();
            ((w90.e) xVar).getClass();
            mMNeat7extView.b(com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str2, textSize));
        }
        g(jVar.f234172l, jVar.f234178r);
        jVar.f234172l.setMaxLines(1);
        View view4 = jVar.f234178r;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        w6 w6Var = new w6(this.f234116u.f183870a);
        w6Var.f183871b = snsInfo2.field_createTime;
        if (timeLine.ContentObj.f408756q == null) {
            m2.s("MicroMsg.SnsSelfBaseAdapter", "finder share object or share topic is null!", null);
            SnsMethodCalculate.markEndTimeMs("createViewMpVideoFeed", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return view2;
        }
        jVar.f234176p.setTextColor(activity.getResources().getColor(R.color.a0c));
        if (timeLine.ContentObj.f408756q != null) {
            jVar.f234173m.setVisibility(0);
            str = timeLine.ContentObj.f408756q.f399817g;
            q84 q84Var = new q84();
            String str3 = timeLine.ContentObj.f408756q.f399818h;
            q84Var.f408102g = str3;
            q84Var.f408104i = str3;
            q84Var.f408100e = 2;
            q84Var.f408106m = 1;
            s84 s84Var = new s84();
            q84Var.f408109p = s84Var;
            q84Var.f408103h = 1;
            gd gdVar = timeLine.ContentObj.f408756q;
            s84Var.f409681d = gdVar.f399820m;
            s84Var.f409682e = gdVar.f399821n;
            q84Var.f408099d = snsInfo2.getSnsId();
            l4.Na().a0(snsInfo2.getSnsId(), q84Var, jVar.f234173m, activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
        } else {
            str = "";
        }
        if (str.length() > 40) {
            str = str.substring(0, 40) + "...";
        }
        TagImageView tagImageView = jVar.f234173m;
        if (tagImageView != null) {
            tagImageView.setOnClickListener(null);
        }
        jVar.f234175o.setVisibility(0);
        ImageView imageView = jVar.f234175o;
        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_video_call, -1));
        jVar.f234177q.setVisibility(8);
        if (x8.K0(str)) {
            r26 = 0;
            jVar.f234176p.setVisibility(8);
        } else {
            if (jVar.f234177q.getVisibility() == 8) {
                jVar.f234176p.setMaxLines(2);
            } else {
                jVar.f234176p.setMaxLines(1);
            }
            TextView textView = jVar.f234176p;
            ((w90.e) ((x90.x) n0.c(x90.x.class))).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, str));
            r26 = 0;
            jVar.f234176p.setVisibility(0);
        }
        c(snsInfo2);
        view2.setDrawingCacheEnabled(r26);
        SnsInfo snsInfoT = t(snsInfo2, iIntValue);
        if (snsInfoT != null) {
            snsInfo2 = snsInfoT;
        }
        SnsObject snsObjectF = s5.f(snsInfo2);
        if (!j()) {
            i19 = 8;
        } else if (snsObjectF.InTopList == 1) {
            jVar.f234180t.setVisibility(r26);
            i19 = 8;
        } else {
            i19 = 8;
            jVar.f234180t.setVisibility(8);
        }
        C(snsInfo2, snsObjectF, jVar.f234179s, r26);
        if (jVar.f234180t.getVisibility() == i19 && jVar.f234179s.getVisibility() == i19) {
            View view5 = jVar.f234181u;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(Integer.valueOf(i19));
            Collections.reverse(arrayList6);
            ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view6 = jVar.f234181u;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view6, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMpVideoFeed", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("createViewMpVideoFeed", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return view2;
    }

    public View o(int i16, View view) throws Exception {
        i iVar;
        View viewInflate;
        int i17;
        int i18;
        String str;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("createViewMusicMv", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        Activity activity = this.f234102d;
        if (view == null || view.getTag() == null || !(view.getTag() instanceof i)) {
            iVar = new i(this);
            viewInflate = ad.b(activity).inflate(R.layout.csz, (ViewGroup) null);
            iVar.f234147a = viewInflate.findViewById(R.id.chj);
            iVar.f234149c = (TextView) viewInflate.findViewById(R.id.n7u);
            iVar.f234148b = (TextView) viewInflate.findViewById(R.id.n_7);
            iVar.f234150d = (TextView) viewInflate.findViewById(R.id.f43273nd4);
            iVar.f234153g = (TextView) viewInflate.findViewById(R.id.f39474md);
            iVar.f234155i = viewInflate.findViewById(R.id.i26);
            iVar.f234153g = (TextView) viewInflate.findViewById(R.id.f39474md);
            iVar.f234151e = (LinearLayout) viewInflate.findViewById(R.id.i27);
            iVar.f234152f = (ImageView) viewInflate.findViewById(R.id.f42106io4);
            iVar.f234154h = (LinearLayout) viewInflate.findViewById(R.id.i3x);
            iVar.f234160l = (MMNeat7extView) viewInflate.findViewById(R.id.cut);
            iVar.f234161m = (MMRoundCornerImageView) viewInflate.findViewById(R.id.jyi);
            iVar.f234163o = (TextView) viewInflate.findViewById(R.id.f42415k05);
            iVar.f234164p = (TextView) viewInflate.findViewById(R.id.jyl);
            iVar.f234162n = (WeImageView) viewInflate.findViewById(R.id.jzb);
            iVar.f234147a.setOnClickListener(this.f234105g.f234228d);
            iVar.f234165q = viewInflate.findViewById(R.id.jdl);
            iVar.f234166r = (SnsAlbumThumbStateIconView) viewInflate.findViewById(R.id.gu8);
            iVar.f234167s = (WeImageView) viewInflate.findViewById(R.id.f43302ng4);
            iVar.f234168t = viewInflate.findViewById(R.id.nh_);
            iVar.f234156j = (EndMaskView) viewInflate.findViewById(R.id.f41559gf5);
            viewInflate.setTag(iVar);
        } else {
            iVar = (i) view.getTag();
            viewInflate = view;
        }
        iVar.f234150d.setTag(Integer.valueOf(i16));
        HashMap map = (HashMap) this.f234106h;
        int iIntValue = map.get(Integer.valueOf(i16)) != null ? ((Integer) map.get(Integer.valueOf(i16))).intValue() : -1;
        iVar.a();
        if (iIntValue >= this.f234111p || iIntValue == -1) {
            viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, 1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            View view2 = viewInflate;
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("createViewMusicMv", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return viewInflate;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        View view3 = viewInflate;
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i19 = iIntValue - 1;
        if (i19 >= 0) {
            SnsInfo snsInfo = (SnsInfo) getItem(i19);
            int head = snsInfo.getHead();
            s5.i(snsInfo.getLocalPrivate(), this.f234109n);
            i17 = head;
        } else {
            i17 = -1;
        }
        viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        View view4 = viewInflate;
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        HashMap map2 = (HashMap) this.f234107i;
        if (map2.get(Integer.valueOf(i16)) != null) {
            ((Integer) map2.get(Integer.valueOf(i16))).intValue();
        }
        SnsInfo snsInfo2 = (SnsInfo) getItem(iIntValue);
        TimeLineObject timeLine = snsInfo2.getTimeLine();
        if ((this.f234109n && i16 == v()) || i17 == -1 || snsInfo2.getHead() != i17) {
            if (h(i16, snsInfo2.field_snsId)) {
                f(iVar.f234148b, iVar.f234149c, snsInfo2.getCreateTime());
            }
            String strU = u(iIntValue, snsInfo2.getHead(), new PInt());
            if (!x8.K0(strU)) {
                iVar.f234153g.setText(strU);
                iVar.f234153g.setVisibility(0);
            }
            View view5 = iVar.f234155i;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        k(iVar.f234150d, i17, snsInfo2.getHead());
        long j16 = this.f234112q;
        if (j16 == 0 || snsInfo2.field_snsId != j16) {
            i18 = 8;
            iVar.f234156j.setVisibility(8);
            iVar.f234151e.setVisibility(0);
        } else {
            iVar.f234156j.setVisibility(0);
            iVar.f234156j.c(y(), is4.a.r(activity, R.string.f48992jd2), new View.OnClickListener() { // from class: fy3.e$$d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    e eVar = this.f234125d;
                    eVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$createViewMusicMv$2", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(view6);
                    Object[] array = arrayList5.toArray();
                    arrayList5.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", eVar, array);
                    Intent intent = new Intent();
                    intent.putExtra("enter_scene", 2);
                    oq4.l.j(eVar.f234102d, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14098, 8);
                    ie0.a.h(eVar, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("lambda$createViewMusicMv$2", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                }
            });
            i18 = 8;
            iVar.f234151e.setVisibility(8);
        }
        u uVar = new u();
        uVar.f234223b = snsInfo2.localid;
        uVar.f234224c = snsInfo2.getSnsId();
        HashMap map3 = (HashMap) this.f234108m;
        if (map3.get(Integer.valueOf(i16)) != null) {
            uVar.f234222a = ((Integer) map3.get(Integer.valueOf(i16))).intValue();
        } else {
            uVar.f234222a = 0;
        }
        iVar.f234147a.setTag(uVar);
        if (x8.K0(timeLine.ContentDesc)) {
            iVar.f234160l.setVisibility(i18);
        } else {
            iVar.f234160l.setVisibility(0);
            MMNeat7extView mMNeat7extView = iVar.f234160l;
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String str2 = timeLine.ContentDesc;
            float textSize = iVar.f234160l.getTextSize();
            ((w90.e) xVar).getClass();
            mMNeat7extView.b(com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str2, textSize));
        }
        g(iVar.f234160l, iVar.f234165q);
        iVar.f234160l.setMaxLines(1);
        View view6 = iVar.f234165q;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String str3 = this.f234116u.f183870a;
        r50 r50Var = timeLine.ContentObj;
        q84 q84Var = (!(r50Var != null) || !true || (linkedList = r50Var.f408750h) == null || linkedList.isEmpty()) ? null : (q84) timeLine.ContentObj.f408750h.get(0);
        SnsMethodCalculate.markStartTimeMs("getShowCoverUrl", "com.tencent.mm.modelsns.SnsMusicShareObjectUtils");
        String strA = tv0.s.a(timeLine, null);
        SnsMethodCalculate.markEndTimeMs("getShowCoverUrl", "com.tencent.mm.modelsns.SnsMusicShareObjectUtils");
        m2.j("MicroMsg.SnsSelfBaseAdapter", "coverInfo, coverUrl: %s", strA);
        String str4 = "";
        if (x8.K0(strA)) {
            View view7 = iVar.f234165q;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(Integer.valueOf(i18));
            Collections.reverse(arrayList6);
            ie0.a.d(view7, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            iVar.f234162n.setVisibility(0);
            iVar.f234162n.setPressed(false);
            View view8 = iVar.f234165q;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view8, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (q84Var != null) {
                q84Var.f408116s = snsInfo2.localid;
                String str5 = q84Var.f408101f;
                str4 = q84Var.f408108o;
                str = str5;
            } else {
                str = "";
            }
            iVar.f234163o.setVisibility(0);
            iVar.f234163o.setText(str4);
            iVar.f234163o.setMaxLines(1);
            iVar.f234163o.setTextColor(activity.getResources().getColor(R.color.f36338a62));
            rh4 rh4Var = timeLine.ContentObj.f408762w;
            if (rh4Var != null && !x8.K0(rh4Var.getString(4))) {
                iVar.f234164p.setVisibility(0);
                iVar.f234164p.setText(timeLine.ContentObj.f408762w.getString(4));
            } else if (!x8.K0(str)) {
                iVar.f234164p.setVisibility(0);
                iVar.f234164p.setText(str);
            }
            ((m0) ((qa0.t) n0.c(qa0.t.class))).Ia(strA, iVar.f234161m, null);
            if (vk.b(timeLine)) {
                iVar.f234162n.s(R.raw.icons_outlined_pause2, R.color.f35393an);
                iVar.f234162n.setContentDescription(activity.getString(R.string.jfa));
            } else {
                iVar.f234162n.s(R.raw.icons_outlined_play2, R.color.f35393an);
                iVar.f234162n.setContentDescription(activity.getString(R.string.jdm));
            }
            iVar.f234162n.setIconColor(a3.f181960a.getResources().getColor(R.color.f35393an));
            iVar.f234162n.setTag(timeLine);
            iVar.f234162n.setOnClickListener(this.A);
            iVar.f234165q.setTag(timeLine);
            r50 r50Var2 = timeLine.ContentObj;
            if (r50Var2.f408762w == null) {
                r50Var2.f408762w = new rh4();
            }
            rh4 rh4Var2 = timeLine.ContentObj.f408762w;
            StringBuffer stringBuffer = new StringBuffer(activity.getString(R.string.jcb));
            if (!x8.K0(str4)) {
                stringBuffer.append(str4 + ",");
            }
            if (!x8.K0(rh4Var2.getString(4))) {
                stringBuffer.append(rh4Var2.getString(4) + ",");
            }
            q1 q1VarAa = ((ur.d) ((v1) n0.c(v1.class))).aa();
            String str6 = timeLine.AppInfo.f397209d;
            ((f7) q1VarAa).getClass();
            String strCa = ((cs.c) ((ds.i0) n0.c(ds.i0.class))).Ca(activity, str6);
            if (!x8.K0(strCa)) {
                stringBuffer.append(strCa);
            }
            str4 = timeLine.ContentDesc + "\uff0c" + ((Object) stringBuffer);
        }
        E(iVar.f234154h, iVar.f234165q, x(iVar.f234149c), str4);
        SnsInfo snsInfoT = t(snsInfo2, iIntValue);
        if (snsInfoT != null) {
            snsInfo2 = snsInfoT;
        }
        SnsObject snsObjectF = s5.f(snsInfo2);
        if (j()) {
            if (snsObjectF.InTopList == 1) {
                iVar.f234167s.setVisibility(0);
            } else {
                iVar.f234167s.setVisibility(i18);
            }
        }
        C(snsInfo2, snsObjectF, iVar.f234166r, false);
        if (iVar.f234167s.getVisibility() == i18 && iVar.f234166r.getVisibility() == i18) {
            View view9 = iVar.f234168t;
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(Integer.valueOf(i18));
            Collections.reverse(arrayList8);
            ie0.a.d(view9, arrayList8.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view10 = iVar.f234168t;
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view10, arrayList9.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewMusicMv", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("createViewMusicMv", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0565  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View p(int r39, android.view.View r40) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy3.e.p(int, android.view.View):android.view.View");
    }

    public View q(int i16, View view) throws Exception {
        k kVar;
        View view2;
        int head;
        boolean zI;
        boolean z16;
        TimeLineObject timeLineObject;
        int i17;
        boolean z17;
        View view3;
        String str;
        String str2;
        Activity activity;
        int i18;
        SnsInfo snsInfo;
        k kVar2;
        TimeLineObject timeLineObject2;
        int i19;
        int i26;
        int i27;
        SnsInfo snsInfo2;
        k kVar3;
        Activity activity2;
        int i28;
        LinkedList linkedList;
        int i29;
        SnsMethodCalculate.markStartTimeMs("createViewPhotos", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        Activity activity3 = this.f234102d;
        v vVar = this.f234105g;
        if (view == null || view.getTag() == null || !(view.getTag() instanceof k)) {
            k kVar4 = new k(this);
            View viewInflate = ad.b(activity3).inflate(R.layout.f45514ct1, (ViewGroup) null);
            kVar4.f234149c = (TextView) viewInflate.findViewById(R.id.n7u);
            kVar4.f234148b = (TextView) viewInflate.findViewById(R.id.n_7);
            kVar4.f234150d = (TextView) viewInflate.findViewById(R.id.f43273nd4);
            kVar4.f234190l = (MaskImageView) viewInflate.findViewById(R.id.haa);
            kVar4.f234191m = (MaskImageView) viewInflate.findViewById(R.id.hab);
            kVar4.f234192n = (MaskImageView) viewInflate.findViewById(R.id.hac);
            kVar4.f234193o = (FrameLayout) viewInflate.findViewById(R.id.qqg);
            kVar4.f234194p = (MMNeat7extView) viewInflate.findViewById(R.id.f40666cu2);
            kVar4.f234195q = (TextView) viewInflate.findViewById(R.id.png);
            kVar4.f234196r = (TextView) viewInflate.findViewById(R.id.f43869qy1);
            kVar4.f234197s = (TextView) viewInflate.findViewById(R.id.f43870qy2);
            kVar4.f234198t = viewInflate.findViewById(R.id.cuh);
            kVar4.f234199u = viewInflate.findViewById(R.id.jby);
            kVar4.f234153g = (TextView) viewInflate.findViewById(R.id.f39474md);
            kVar4.f234151e = (LinearLayout) viewInflate.findViewById(R.id.i27);
            kVar4.f234152f = (ImageView) viewInflate.findViewById(R.id.f42106io4);
            kVar4.f234154h = (LinearLayout) viewInflate.findViewById(R.id.i3x);
            kVar4.f234155i = viewInflate.findViewById(R.id.i26);
            kVar4.f234193o.setOnClickListener(vVar.f234225a);
            kVar4.f234190l.setOnClickListener(vVar.f234225a);
            kVar4.f234191m.setOnClickListener(vVar.f234226b);
            kVar4.f234192n.setOnClickListener(vVar.f234227c);
            kVar4.f234190l.setOnLongClickListener(vVar.f234232h);
            kVar4.f234191m.setOnLongClickListener(vVar.f234232h);
            kVar4.f234192n.setOnLongClickListener(vVar.f234232h);
            View viewFindViewById = viewInflate.findViewById(R.id.qx6);
            kVar4.F = viewFindViewById;
            kVar4.C = (WeImageView) viewFindViewById.findViewById(R.id.f43302ng4);
            kVar4.f234204z = (SnsAlbumThumbStateIconView) kVar4.F.findViewById(R.id.gu8);
            kVar4.I = (WeImageView) kVar4.F.findViewById(R.id.s6z);
            View viewFindViewById2 = viewInflate.findViewById(R.id.qx7);
            kVar4.G = viewFindViewById2;
            kVar4.D = (WeImageView) viewFindViewById2.findViewById(R.id.f43302ng4);
            kVar4.A = (SnsAlbumThumbStateIconView) kVar4.G.findViewById(R.id.gu8);
            kVar4.f234189J = (WeImageView) kVar4.G.findViewById(R.id.s6z);
            View viewFindViewById3 = viewInflate.findViewById(R.id.qx8);
            kVar4.H = viewFindViewById3;
            kVar4.E = (WeImageView) viewFindViewById3.findViewById(R.id.f43302ng4);
            kVar4.B = (SnsAlbumThumbStateIconView) kVar4.H.findViewById(R.id.gu8);
            kVar4.K = (WeImageView) kVar4.H.findViewById(R.id.s6z);
            kVar4.f234200v = (TextView) viewInflate.findViewById(R.id.okc);
            kVar4.f234201w = (TextView) viewInflate.findViewById(R.id.okd);
            kVar4.f234202x = (TextView) viewInflate.findViewById(R.id.oke);
            MaskLinearLayout maskLinearLayout = (MaskLinearLayout) viewInflate.findViewById(R.id.n9w);
            kVar4.f234203y = maskLinearLayout;
            maskLinearLayout.b(kVar4.f234190l);
            kVar4.f234156j = (EndMaskView) viewInflate.findViewById(R.id.f41559gf5);
            viewInflate.setTag(kVar4);
            kVar = kVar4;
            view2 = viewInflate;
        } else {
            view2 = view;
            kVar = (k) view.getTag();
        }
        l4.Na().Q(kVar.f234190l);
        l4.Na().Q(kVar.f234191m);
        l4.Na().Q(kVar.f234192n);
        Map map = this.f234106h;
        int iIntValue = ((HashMap) map).get(Integer.valueOf(i16)) != null ? ((Integer) ((HashMap) map).get(Integer.valueOf(i16))).intValue() : -1;
        kVar.a();
        kVar.f234150d.setTag(Integer.valueOf(i16));
        kVar.f234203y.settouchEnable(false);
        kVar.f234203y.setBackgroundResource(0);
        kVar.f234203y.setDescendantFocusability(131072);
        kVar.f234203y.setClickable(false);
        boolean z18 = this.f234110o;
        if (z18) {
            kVar.f234198t.setClickable(true);
            kVar.f234198t.setOnClickListener(vVar.f234231g);
        }
        kVar.f234190l.settouchEnable(true);
        kVar.f234190l.setClickable(true);
        kVar.f234190l.setLongClickable(false);
        kVar.f234191m.setLongClickable(false);
        kVar.f234192n.setLongClickable(false);
        kVar.f234203y.setOnClickListener(null);
        kVar.f234203y.setOnLongClickListener(null);
        kVar.f234203y.setLongClickable(false);
        if (iIntValue >= this.f234111p || iIntValue == -1) {
            View view4 = view2;
            view4.setLayoutParams(new AbsListView.LayoutParams(-1, 1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("createViewPhotos", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return view4;
        }
        int i36 = iIntValue - 1;
        if (i36 >= 0) {
            SnsInfo snsInfo3 = (SnsInfo) getItem(i36);
            head = snsInfo3.getHead();
            zI = s5.i(snsInfo3.getLocalPrivate(), this.f234109n);
        } else {
            head = -1;
            zI = false;
        }
        view2.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Map map2 = this.f234107i;
        int iIntValue2 = ((HashMap) map2).get(Integer.valueOf(i16)) != null ? ((Integer) ((HashMap) map2).get(Integer.valueOf(i16))).intValue() : 1;
        SnsInfo snsInfo4 = (SnsInfo) getItem(iIntValue);
        TimeLineObject timeLine = snsInfo4.getTimeLine();
        if ((this.f234109n && i16 == v()) || head == -1 || snsInfo4.getHead() != head) {
            timeLineObject = timeLine;
            if (h(i16, snsInfo4.field_snsId)) {
                f(kVar.f234148b, kVar.f234149c, snsInfo4.getCreateTime());
            }
            String strU = u(iIntValue, snsInfo4.getHead(), new PInt());
            if (x8.K0(strU)) {
                i29 = 0;
            } else {
                kVar.f234153g.setText(strU);
                i29 = 0;
                kVar.f234153g.setVisibility(0);
            }
            View view5 = kVar.f234155i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i29));
            Collections.reverse(arrayList3);
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            z16 = false;
        } else {
            z16 = zI;
            timeLineObject = timeLine;
        }
        long j16 = this.f234112q;
        int i37 = iIntValue2;
        int i38 = iIntValue;
        if (j16 == 0 || snsInfo4.field_snsId != j16) {
            kVar.f234156j.setVisibility(8);
            i17 = 0;
            kVar.f234151e.setVisibility(0);
        } else {
            kVar.f234156j.setVisibility(0);
            kVar.f234156j.c(y(), is4.a.r(activity3, R.string.f48992jd2), new View.OnClickListener() { // from class: fy3.e$$g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view6) {
                    e eVar = this.f234128d;
                    eVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$createViewPhotos$1", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(view6);
                    Object[] array = arrayList4.toArray();
                    arrayList4.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", eVar, array);
                    Intent intent = new Intent();
                    intent.putExtra("enter_scene", 2);
                    oq4.l.j(eVar.f234102d, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14098, 8);
                    ie0.a.h(eVar, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("lambda$createViewPhotos$1", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                }
            });
            kVar.f234151e.setVisibility(8);
            i17 = 0;
        }
        if (z(i16) && A()) {
            kVar.f234193o.setVisibility(i17);
            kVar.f234193o.setContentDescription(activity3.getString(R.string.f49014jg2));
            kVar.f234190l.setVisibility(8);
            kVar.f234194p.b(this.f234113r == 1 ? activity3.getString(R.string.jh9) : "");
            kVar.f234194p.setVisibility(0);
            View view6 = kVar.f234198t;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (z18) {
                View view7 = kVar.f234198t;
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            u uVar = new u();
            uVar.f234223b = -1;
            uVar.f234222a = -1;
            kVar.f234193o.setTag(uVar);
            E(kVar.f234154h, kVar.f234203y, x(kVar.f234149c), kVar.f234193o.getContentDescription() != null ? kVar.f234193o.getContentDescription().toString() : "");
            kVar.f234203y.setImportantForAccessibility(2);
            if (!this.f234121z) {
                kx3.b.f294493a.c(false, "view_exp", 2);
                this.f234121z = true;
            }
            SnsMethodCalculate.markEndTimeMs("createViewPhotos", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return view2;
        }
        k(kVar.f234150d, head, snsInfo4.getHead());
        if (i37 >= 1) {
            str = "createViewPhotos";
            TimeLineObject timeLineObject3 = timeLineObject;
            i19 = 8;
            str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter";
            activity = activity3;
            snsInfo = snsInfo4;
            z17 = z18;
            i18 = i38;
            view3 = view2;
            D(i38, kVar.f234190l, kVar.f234195q, kVar.f234204z, kVar.f234200v, 1, z16, kVar, i16);
            kVar2 = kVar;
            G(kVar2.C, kVar2.I, i18);
            if (kVar2.C.getVisibility() == 0 || kVar2.f234204z.getVisibility() == 0 || kVar2.I.getVisibility() == 0) {
                timeLineObject2 = timeLineObject3;
                View view8 = kVar2.F;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view9 = kVar2.F;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                timeLineObject2 = timeLineObject3;
                ie0.a.d(view9, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            c((SnsInfo) getItem(i18));
            i26 = i37;
            i27 = 2;
        } else {
            z17 = z18;
            view3 = view2;
            str = "createViewPhotos";
            str2 = "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter";
            activity = activity3;
            i18 = i38;
            snsInfo = snsInfo4;
            kVar2 = kVar;
            timeLineObject2 = timeLineObject;
            i19 = 8;
            i26 = i37;
            i27 = 2;
        }
        if (i26 >= i27) {
            int i39 = i18 + 1;
            snsInfo2 = snsInfo;
            kVar3 = kVar2;
            D(i39, kVar2.f234191m, kVar2.f234196r, kVar2.A, kVar2.f234201w, 2, z16, kVar2, i16);
            G(kVar3.D, kVar3.f234189J, i39);
            if (kVar3.D.getVisibility() == 0 || kVar3.A.getVisibility() == 0 || kVar3.f234189J.getVisibility() == 0) {
                View view10 = kVar3.G;
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view10, arrayList8.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view10.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view10, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view11 = kVar3.G;
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(Integer.valueOf(i19));
                Collections.reverse(arrayList9);
                ie0.a.d(view11, arrayList9.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view11.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view11, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            c((SnsInfo) getItem(i39));
        } else {
            snsInfo2 = snsInfo;
            kVar3 = kVar2;
        }
        if (i26 >= 3) {
            int i46 = i18 + 2;
            D(i46, kVar3.f234192n, kVar3.f234197s, kVar3.B, kVar3.f234202x, 3, z16, kVar3, i16);
            G(kVar3.E, kVar3.K, i46);
            if (kVar3.E.getVisibility() == 0 || kVar3.B.getVisibility() == 0 || kVar3.K.getVisibility() == 0) {
                View view12 = kVar3.H;
                ArrayList arrayList10 = new ArrayList();
                arrayList10.add(0);
                Collections.reverse(arrayList10);
                ie0.a.d(view12, arrayList10.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view12.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(view12, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view13 = kVar3.H;
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add(Integer.valueOf(i19));
                Collections.reverse(arrayList11);
                ie0.a.d(view13, arrayList11.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view13.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view13, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewPhotos", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            c((SnsInfo) getItem(i46));
        }
        if (i26 == 1) {
            SnsInfo snsInfo5 = (SnsInfo) getItem(i18);
            if (!x8.K0(snsInfo5.getTimeLine().ContentDesc) && snsInfo5.isPhoto()) {
                if (!z17) {
                    kVar3.f234203y.setDescendantFocusability(393216);
                    kVar3.f234203y.setClickable(true);
                    kVar3.f234190l.setClickable(false);
                    kVar3.f234190l.settouchEnable(false);
                    kVar3.f234203y.setOnClickListener(vVar.f234225a);
                    kVar3.f234203y.settouchEnable(true);
                }
                SnsInfo snsInfo6 = snsInfo2;
                int i47 = snsInfo6.localid;
                u uVar2 = new u();
                uVar2.f234223b = i47;
                uVar2.f234224c = snsInfo6.getSnsId();
                Map map3 = this.f234108m;
                if (((HashMap) map3).get(Integer.valueOf(i16)) != null) {
                    uVar2.f234222a = ((Integer) ((HashMap) map3).get(Integer.valueOf(i16))).intValue();
                } else {
                    uVar2.f234222a = 0;
                }
                if (snsInfo5.isInValid() && snsInfo5.isDieItem()) {
                    kVar3.f234203y.setOnLongClickListener(vVar.f234232h);
                }
                kVar3.f234203y.setTag(uVar2);
            }
        }
        TimeLineObject timeLineObject4 = timeLineObject2;
        r50 r50Var = timeLineObject4.ContentObj;
        int iMax = (r50Var == null || (linkedList = r50Var.f408750h) == null) ? i26 : Math.max(linkedList.size(), i26);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(timeLineObject4.ContentDesc);
        sb6.append("\uff0c");
        if (iMax > 1) {
            i28 = R.string.bku;
            activity2 = activity;
        } else {
            activity2 = activity;
            i28 = R.string.bkt;
        }
        sb6.append(activity2.getString(i28));
        E(kVar3.f234154h, kVar3.f234203y, x(kVar3.f234149c), sb6.toString());
        View view14 = view3;
        view14.setDrawingCacheEnabled(false);
        SnsMethodCalculate.markEndTimeMs(str, str2);
        return view14;
    }

    public View r(int i16, View view) throws Exception {
        l lVar;
        View viewInflate;
        int iIntValue;
        int i17;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("createViewSight", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        v vVar = this.f234105g;
        Activity activity = this.f234102d;
        if (view == null || view.getTag() == null || !(view.getTag() instanceof l)) {
            lVar = new l(this);
            viewInflate = ad.b(activity).inflate(R.layout.ctm, (ViewGroup) null);
            lVar.f234149c = (TextView) viewInflate.findViewById(R.id.n7u);
            lVar.f234148b = (TextView) viewInflate.findViewById(R.id.n_7);
            lVar.f234150d = (TextView) viewInflate.findViewById(R.id.f43273nd4);
            lVar.f234205l = (MaskImageView) viewInflate.findViewById(R.id.haa);
            lVar.f234209p = viewInflate.findViewById(R.id.nas);
            lVar.f234153g = (TextView) viewInflate.findViewById(R.id.f39474md);
            lVar.f234151e = (LinearLayout) viewInflate.findViewById(R.id.i27);
            lVar.f234152f = (ImageView) viewInflate.findViewById(R.id.f42106io4);
            lVar.f234154h = (LinearLayout) viewInflate.findViewById(R.id.i3x);
            lVar.f234155i = viewInflate.findViewById(R.id.i26);
            lVar.f234205l.setOnClickListener(vVar.f234230f);
            lVar.f234210q = (SnsAlbumThumbStateIconView) viewInflate.findViewById(R.id.gu8);
            lVar.f234211r = (WeImageView) viewInflate.findViewById(R.id.f43302ng4);
            lVar.f234212s = viewInflate.findViewById(R.id.nax);
            MaskLinearLayout maskLinearLayout = (MaskLinearLayout) viewInflate.findViewById(R.id.n9w);
            lVar.f234206m = maskLinearLayout;
            maskLinearLayout.b(lVar.f234205l);
            lVar.f234207n = (MMNeat7extView) viewInflate.findViewById(R.id.f40666cu2);
            lVar.f234208o = viewInflate.findViewById(R.id.cuh);
            lVar.f234156j = (EndMaskView) viewInflate.findViewById(R.id.f41559gf5);
            viewInflate.setTag(lVar);
        } else {
            lVar = (l) view.getTag();
            viewInflate = view;
        }
        l4.Na().Q(lVar.f234205l);
        Map map = this.f234106h;
        if (((HashMap) map).get(Integer.valueOf(i16)) != null) {
            iIntValue = ((Integer) ((HashMap) map).get(Integer.valueOf(i16))).intValue();
        } else {
            iIntValue = -1;
        }
        lVar.a();
        lVar.f234150d.setTag(Integer.valueOf(i16));
        lVar.f234206m.settouchEnable(false);
        lVar.f234206m.setBackgroundResource(0);
        lVar.f234206m.setDescendantFocusability(131072);
        lVar.f234206m.setClickable(false);
        lVar.f234206m.setOnClickListener(null);
        boolean z17 = this.f234110o;
        if (z17) {
            lVar.f234208o.setClickable(true);
            lVar.f234208o.setOnClickListener(vVar.f234231g);
        }
        lVar.f234205l.settouchEnable(true);
        lVar.f234205l.setClickable(true);
        if (iIntValue >= this.f234111p || iIntValue == -1) {
            viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, 1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markEndTimeMs("createViewSight", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return viewInflate;
        }
        int i18 = iIntValue - 1;
        if (i18 >= 0) {
            SnsInfo snsInfo = (SnsInfo) getItem(i18);
            int head = snsInfo.getHead();
            s5.i(snsInfo.getLocalPrivate(), this.f234109n);
            i17 = head;
        } else {
            i17 = -1;
        }
        viewInflate.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        int i19 = i17;
        ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Map map2 = this.f234107i;
        if (((HashMap) map2).get(Integer.valueOf(i16)) != null) {
            ((Integer) ((HashMap) map2).get(Integer.valueOf(i16))).intValue();
        }
        SnsInfo snsInfo2 = (SnsInfo) getItem(iIntValue);
        TimeLineObject timeLine = snsInfo2.getTimeLine();
        if ((this.f234109n && i16 == v()) || i19 == -1 || snsInfo2.getHead() != i19) {
            if (h(i16, snsInfo2.field_snsId)) {
                f(lVar.f234148b, lVar.f234149c, snsInfo2.getCreateTime());
            }
            String strU = u(iIntValue, snsInfo2.getHead(), new PInt());
            if (!x8.K0(strU)) {
                lVar.f234153g.setText(strU);
                lVar.f234153g.setVisibility(0);
            }
            View view2 = lVar.f234155i;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        k(lVar.f234150d, i19, snsInfo2.getHead());
        long j16 = this.f234112q;
        if (j16 == 0 || snsInfo2.field_snsId != j16) {
            lVar.f234156j.setVisibility(8);
            lVar.f234151e.setVisibility(0);
        } else {
            lVar.f234156j.setVisibility(0);
            lVar.f234156j.c(y(), is4.a.r(activity, R.string.f48992jd2), new View.OnClickListener() { // from class: fy3.e$$f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    e eVar = this.f234127d;
                    eVar.getClass();
                    SnsMethodCalculate.markStartTimeMs("lambda$createViewSight$0", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(view3);
                    Object[] array = arrayList4.toArray();
                    arrayList4.clear();
                    ie0.a.b("com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", eVar, array);
                    Intent intent = new Intent();
                    intent.putExtra("enter_scene", 2);
                    oq4.l.j(eVar.f234102d, "setting", ".ui.setting.SettingsPrivacyUI", intent, null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14098, 8);
                    ie0.a.h(eVar, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    SnsMethodCalculate.markEndTimeMs("lambda$createViewSight$0", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                }
            });
            lVar.f234151e.setVisibility(8);
        }
        w6 w6Var = new w6(this.f234116u.f183870a);
        w6Var.f183871b = snsInfo2.field_createTime;
        lVar.f234205l.setVisibility(0);
        l4.Na().i0(snsInfo2.getSnsId(), timeLine.ContentObj.f408750h, lVar.f234205l, activity.hashCode(), z1.IMG_SCENE_SNSUSER, w6Var);
        SnsInfo snsInfo3 = (SnsInfo) getItem(iIntValue);
        SnsInfo snsInfoT = t(snsInfo3, iIntValue);
        if (snsInfoT != null) {
            snsInfo3 = snsInfoT;
        }
        SnsObject snsObjectF = s5.f(snsInfo3);
        String str = snsInfo3.getTimeLine().ContentDesc;
        if (j()) {
            z16 = true;
            if (snsObjectF.InTopList == 1) {
                lVar.f234211r.setVisibility(0);
            } else {
                lVar.f234211r.setVisibility(8);
            }
        } else {
            z16 = true;
        }
        if (C(snsInfo3, snsObjectF, lVar.f234210q, z16) || lVar.f234211r.getVisibility() == 0) {
            View view3 = lVar.f234212s;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view4 = lVar.f234212s;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view4, arrayList5.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (str != null && !str.equals("")) {
            View view5 = lVar.f234208o;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view5, arrayList6.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            lVar.f234207n.setVisibility(0);
            MMNeat7extView mMNeat7extView = lVar.f234207n;
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            float textSize = lVar.f234207n.getTextSize();
            ((w90.e) xVar).getClass();
            mMNeat7extView.b(com.tencent.mm.pluginsdk.ui.span.a0.j(activity, str, textSize));
        } else if (z17) {
            View view6 = lVar.f234208o;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(view6, arrayList7.toArray(), "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/adapter/SnsSelfBaseAdapter", "createViewSight", "(ILandroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            lVar.f234207n.setVisibility(4);
        }
        lVar.f234206m.setDescendantFocusability(393216);
        lVar.f234205l.setClickable(false);
        lVar.f234205l.settouchEnable(false);
        int i26 = snsInfo2.localid;
        u uVar = new u();
        uVar.f234223b = i26;
        uVar.f234224c = snsInfo2.getSnsId();
        Map map3 = this.f234108m;
        if (((HashMap) map3).get(Integer.valueOf(i16)) != null) {
            uVar.f234222a = ((Integer) ((HashMap) map3).get(Integer.valueOf(i16))).intValue();
        } else {
            uVar.f234222a = 0;
        }
        if (z17) {
            lVar.f234205l.setClickable(z16);
            lVar.f234205l.settouchEnable(z16);
            lVar.f234205l.setTag(uVar);
            lVar.f234208o.setTag(uVar);
        } else {
            lVar.f234206m.setClickable(z16);
            lVar.f234206m.setOnClickListener(vVar.f234230f);
            lVar.f234206m.settouchEnable(z16);
            lVar.f234206m.setTag(uVar);
        }
        viewInflate.setDrawingCacheEnabled(false);
        c(snsInfo3);
        lVar.f234207n.setImportantForAccessibility(2);
        E(lVar.f234154h, lVar.f234206m, x(lVar.f234149c), timeLine.ContentDesc + "," + activity.getString(R.string.bkv));
        SnsMethodCalculate.markEndTimeMs("createViewSight", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return viewInflate;
    }

    public int s() {
        SnsMethodCalculate.markStartTimeMs("getEdTime", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        int i16 = this.f234120y;
        SnsMethodCalculate.markEndTimeMs("getEdTime", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return i16;
    }

    public abstract SnsInfo t(SnsInfo snsInfo, int i16);

    public final String u(int i16, int i17, PInt pInt) {
        TimeLineObject timeLine;
        i24 i24Var;
        SnsMethodCalculate.markStartTimeMs("getNextShowLocation", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        String str = "";
        while (i16 < ((ArrayList) this.f234103e).size()) {
            SnsInfo snsInfo = (SnsInfo) getItem(i16);
            if (snsInfo.getHead() != i17) {
                SnsMethodCalculate.markEndTimeMs("getNextShowLocation", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
                return str;
            }
            pInt.value++;
            if (x8.K0(str) && (i24Var = (timeLine = snsInfo.getTimeLine()).Location) != null) {
                boolean zK0 = x8.K0(i24Var.f401273g);
                i24 i24Var2 = timeLine.Location;
                String str2 = zK0 ? i24Var2.f401272f : i24Var2.f401273g;
                if (!x8.K0(str2)) {
                    str = str2;
                }
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("getNextShowLocation", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return str;
    }

    public abstract int v();

    public int w() {
        SnsMethodCalculate.markStartTimeMs("getStTime", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        int i16 = this.f234119x;
        SnsMethodCalculate.markEndTimeMs("getStTime", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return i16;
    }

    public final String x(View view) {
        String string;
        SnsMethodCalculate.markStartTimeMs("getTimeDesc", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        if (view.getContentDescription() != null) {
            string = view.getContentDescription().toString();
            view.setContentDescription("");
        } else {
            string = null;
        }
        SnsMethodCalculate.markEndTimeMs("getTimeDesc", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return string;
    }

    public final String y() {
        fy5 fy5VarG1;
        SnsMethodCalculate.markStartTimeMs("getUserSelfTips", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        if (q0.c() != null) {
            fy5VarG1 = ((com.tencent.mm.plugin.sns.storage.z1) q0.c()).g1(this.f234114s);
        } else {
            fy5VarG1 = null;
        }
        Activity activity = this.f234102d;
        String strR = is4.a.r(activity, R.string.f48991jd1);
        if (fy5VarG1 == null) {
            m2.e("MicroMsg.SnsSelfBaseAdapter", "userinfo is null", null);
            SnsMethodCalculate.markEndTimeMs("getUserSelfTips", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
            return strR;
        }
        int i16 = fy5VarG1.f399503g;
        int i17 = fy5VarG1.f399504h;
        if (i17 == 4320 && (i16 & 4096) > 0) {
            strR = is4.a.r(activity, R.string.ly_);
        } else if (i17 == 72 && (i16 & 4096) > 0) {
            strR = is4.a.r(activity, R.string.lya);
        } else if (i17 == 720 && (i16 & 4096) > 0) {
            strR = is4.a.r(activity, R.string.f49028ni);
        }
        SnsMethodCalculate.markEndTimeMs("getUserSelfTips", "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter");
        return strR;
    }

    public abstract boolean z(int i16);
}
