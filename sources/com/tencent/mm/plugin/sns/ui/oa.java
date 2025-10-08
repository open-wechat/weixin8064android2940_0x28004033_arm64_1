package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdLivingStreamJumpEvent;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class oa implements View.OnClickListener, v4 {
    public int A;
    public final au3.k B;

    /* renamed from: d */
    public final int f160111d;

    /* renamed from: e */
    public final Context f160112e;

    /* renamed from: f */
    public final View f160113f;

    /* renamed from: g */
    public final RoundedCornerFrameLayout f160114g;

    /* renamed from: h */
    public final ImageView f160115h;

    /* renamed from: i */
    public final TextView f160116i;

    /* renamed from: m */
    public final TextView f160117m;

    /* renamed from: n */
    public Button f160118n;

    /* renamed from: o */
    public final View f160119o;

    /* renamed from: p */
    public final View f160120p;

    /* renamed from: q */
    public final View f160121q;

    /* renamed from: r */
    public final View f160122r;

    /* renamed from: s */
    public SnsInfo f160123s;

    /* renamed from: t */
    public ADXml.AdCardActionBtnInfo f160124t;

    /* renamed from: u */
    public final au3.l f160125u;

    /* renamed from: v */
    public final au3.n f160126v;

    /* renamed from: w */
    public ma f160127w;

    /* renamed from: x */
    public final List f160128x;

    /* renamed from: y */
    public int f160129y;

    /* renamed from: z */
    public com.tencent.mm.plugin.sns.ui.widget.ad.v0 f160130z;

    /* JADX WARN: Multi-variable type inference failed */
    public oa(Context context, View view, int i16, mt3.a1 a1Var, au3.l lVar) {
        ArrayList arrayList = new ArrayList();
        this.f160128x = arrayList;
        this.f160129y = 0;
        this.A = 0;
        q9 q9Var = new q9(this);
        this.B = q9Var;
        Objects.toString(context);
        Objects.toString(a1Var);
        this.f160112e = context;
        this.f160111d = i16;
        this.f160125u = lVar;
        this.f160113f = view;
        View viewFindViewById = view.findViewById(R.id.ey);
        this.f160122r = viewFindViewById;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "<init>", "(Landroid/content/Context;Landroid/view/View;ILcom/tencent/mm/plugin/sns/ad/model/SnsAdStatistic;Lcom/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler$CardAnimPrepareListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "<init>", "(Landroid/content/Context;Landroid/view/View;ILcom/tencent/mm/plugin/sns/ad/model/SnsAdStatistic;Lcom/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler$CardAnimPrepareListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view.findViewById(R.id.ex);
        this.f160121q = viewFindViewById2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "<init>", "(Landroid/content/Context;Landroid/view/View;ILcom/tencent/mm/plugin/sns/ad/model/SnsAdStatistic;Lcom/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler$CardAnimPrepareListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "<init>", "(Landroid/content/Context;Landroid/view/View;ILcom/tencent/mm/plugin/sns/ad/model/SnsAdStatistic;Lcom/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler$CardAnimPrepareListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = view.findViewById(R.id.ew);
        this.f160120p = viewFindViewById3;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "<init>", "(Landroid/content/Context;Landroid/view/View;ILcom/tencent/mm/plugin/sns/ad/model/SnsAdStatistic;Lcom/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler$CardAnimPrepareListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "<init>", "(Landroid/content/Context;Landroid/view/View;ILcom/tencent/mm/plugin/sns/ad/model/SnsAdStatistic;Lcom/tencent/mm/plugin/sns/ad/timeline/clicker/actionbutton/AdClickActionHandler$CardAnimPrepareListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f160119o = view.findViewById(R.id.jdk);
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewFindViewById3.findViewById(R.id.fe);
        this.f160114g = roundedCornerFrameLayout;
        this.f160115h = (ImageView) viewFindViewById3.findViewById(R.id.fd);
        this.f160116i = (TextView) viewFindViewById3.findViewById(R.id.gb);
        this.f160117m = (TextView) viewFindViewById3.findViewById(R.id.f8);
        Button button = (Button) viewFindViewById3.findViewById(R.id.es);
        this.f160118n = button;
        button.setOnClickListener(this);
        roundedCornerFrameLayout.setRadius(is4.a.b(context, 4));
        this.f160126v = new au3.n(context, i16, a1Var, q9Var, new r9(this));
        viewFindViewById.findViewById(R.id.es).setOnClickListener(new s9(this, this.f160118n));
        SnsMethodCalculate.markStartTimeMs("initComponents", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
        arrayList.add(new t9(this, "baseActionView", yVar, view));
        arrayList.add(new u9(this, "sellingPointView", yVar, view));
        v9 v9Var = new v9(this, "singleActionButton", yVar, view);
        arrayList.add(v9Var);
        arrayList.add(new x9(this, "actionButtonAnim", yVar, view));
        z9 z9Var = new z9(this, view, view.getContext(), "adMultiProductComponent", yVar, view, v9Var);
        this.f160130z = z9Var;
        arrayList.add(z9Var);
        SnsMethodCalculate.markEndTimeMs("initComponents", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public static void c(oa oaVar, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        Context context = oaVar.f160112e;
        SnsMethodCalculate.markStartTimeMs("updateActionBtn", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        try {
            oaVar.f160118n.setTextColor(context.getResources().getColor(R.color.ff));
            oaVar.f160118n.setBackground(context.getResources().getDrawable(R.drawable.b1f));
            oaVar.f160118n.setEnabled(true);
            oaVar.v(true);
            oaVar.x();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", th6.toString(), null);
        }
        oaVar.y(snsInfo);
        SnsMethodCalculate.markEndTimeMs("updateActionBtn", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public static /* synthetic */ Context d(oa oaVar) {
        SnsMethodCalculate.markStartTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        Context context = oaVar.f160112e;
        SnsMethodCalculate.markEndTimeMs("access$1300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return context;
    }

    public static /* synthetic */ View e(oa oaVar) {
        SnsMethodCalculate.markStartTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        View view = oaVar.f160113f;
        SnsMethodCalculate.markEndTimeMs("access$1900", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return view;
    }

    public static int f(oa oaVar, int i16, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        oaVar.getClass();
        SnsMethodCalculate.markStartTimeMs("selectColor", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        if (com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            i16 = bv3.c0.a(str, i16);
        } else if (!com.tencent.mm.ui.oj.C() && !com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            i16 = bv3.c0.a(str2, i16);
        }
        SnsMethodCalculate.markEndTimeMs("selectColor", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        SnsMethodCalculate.markEndTimeMs("access$2200", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return i16;
    }

    public static /* synthetic */ View g(oa oaVar) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        View view = oaVar.f160122r;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return view;
    }

    public static /* synthetic */ View h(oa oaVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        View view = oaVar.f160120p;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return view;
    }

    public static /* synthetic */ Button i(oa oaVar) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        Button button = oaVar.f160118n;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return button;
    }

    public static /* synthetic */ Button j(oa oaVar, Button button) {
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        oaVar.f160118n = button;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return button;
    }

    public static /* synthetic */ ADXml.AdCardActionBtnInfo k(oa oaVar) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        ADXml.AdCardActionBtnInfo adCardActionBtnInfo = oaVar.f160124t;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return adCardActionBtnInfo;
    }

    public static /* synthetic */ SnsInfo l(oa oaVar) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        SnsInfo snsInfo = oaVar.f160123s;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return snsInfo;
    }

    public static ShapeDrawable p(Context context, int i16, float f16) {
        SnsMethodCalculate.markStartTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f16, f16, f16, f16, f16, f16, f16, f16}, null, null));
        shapeDrawable.getPaint().setColor(i16);
        shapeDrawable.getPaint().setStrokeWidth(0.0f);
        SnsMethodCalculate.markEndTimeMs("getShapeDrawable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return shapeDrawable;
    }

    public static void u(SnsInfo snsInfo, int i16, int i17) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("reportChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("reportChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("snsid", pw3.x0.t0(snsInfo.field_snsId));
            jSONObject.put("uxinfo", snsInfo.getUxinfo());
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, i16);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("switchCount", i17);
            jSONObject.put("extInfo", jSONObject2);
            pw3.l0.a("timeline_sellingpoint_report", jSONObject.toString());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", "reportChangeCount, exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("reportChangeCount", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public static boolean w(SnsInfo snsInfo, Context context) {
        SnsMethodCalculate.markStartTimeMs("shouldUseSellingAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        boolean z16 = false;
        if (snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("shouldUseSellingAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            return false;
        }
        if (snsInfo.getAdXml().adSellingPointInfo != null && !pw3.l0.S(context)) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("shouldUseSellingAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return z16;
    }

    public void A(int i16) {
        SnsMethodCalculate.markStartTimeMs("updateAddFinderBtnText", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        if (i16 == 0) {
            this.f160118n.setText(this.f160124t.btnTitle);
        } else {
            this.f160118n.setText(this.f160124t.clickActionInfo.f152838j0);
        }
        SnsMethodCalculate.markEndTimeMs("updateAddFinderBtnText", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public void B(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        try {
            if (this.f160118n != null) {
                boolean zO = o();
                this.f160118n.setEnabled(z16);
                v(z16);
                if (!q()) {
                    Context context = this.f160112e;
                    if (z16) {
                        this.f160118n.setTextColor(context.getResources().getColor(R.color.ff));
                    } else {
                        this.f160118n.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
                    }
                } else if (zO != z16) {
                    x();
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public final void C(String str) {
        AdClickActionInfo adClickActionInfo;
        SnsMethodCalculate.markStartTimeMs("updateNewOrderUI", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        ADXml.AdCardActionBtnInfo adCardActionBtnInfo = this.f160124t;
        if (adCardActionBtnInfo != null && (adClickActionInfo = adCardActionBtnInfo.clickActionInfo) != null && adClickActionInfo.f152844m0 != null) {
            if ("0".equals(str)) {
                this.f160118n.setText(this.f160124t.btnTitle);
                B(true);
            } else if ("1".equals(str)) {
                this.f160118n.setText(this.f160124t.clickActionInfo.f152844m0.f374835i);
                B(true);
                v(false);
                if (q()) {
                    x();
                } else {
                    this.f160118n.setTextColor(this.f160112e.getResources().getColor(R.color.BW_0_Alpha_0_2));
                }
            } else if ("1000".equals(str)) {
                this.f160118n.setText(this.f160124t.clickActionInfo.f152844m0.f374841o);
                B(false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateNewOrderUI", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    @Override // com.tencent.mm.plugin.sns.ui.v4
    public void a(boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        try {
            Button button = this.f160118n;
            if (button != null) {
                button.setEnabled(z16);
                boolean zO = o();
                v(z17);
                if (!q()) {
                    Context context = this.f160112e;
                    if (z17) {
                        this.f160118n.setTextColor(context.getResources().getColor(R.color.ff));
                    } else {
                        this.f160118n.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_2));
                    }
                } else if (zO != z17) {
                    x();
                }
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("updateButtonState", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    @Override // com.tencent.mm.plugin.sns.ui.v4
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("updateButtonText", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        try {
            Button button = this.f160118n;
            if (button != null) {
                button.setText(str);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("updateButtonText", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public void m(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("fillSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", "fillSnsInfo, snsInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("fillSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        } else {
            this.f160123s = snsInfo;
            this.f160124t = snsInfo.getAdXml().adCardActionBtnInfo;
            SnsMethodCalculate.markEndTimeMs("fillSnsInfo", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        }
    }

    public final StateListDrawable n(float f16, int i16) {
        SnsMethodCalculate.markStartTimeMs("genButtonBgDrawable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {android.R.attr.state_pressed};
        int iC = x3.b.c(i16, -16777216, 0.125f);
        Context context = this.f160112e;
        stateListDrawable.addState(iArr, p(context, iC, f16));
        stateListDrawable.addState(new int[0], p(context, i16, f16));
        SnsMethodCalculate.markEndTimeMs("genButtonBgDrawable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return stateListDrawable;
    }

    public final boolean o() {
        SnsMethodCalculate.markStartTimeMs("getActionButtonColorEnable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        Button button = this.f160118n;
        if (button == null) {
            SnsMethodCalculate.markEndTimeMs("getActionButtonColorEnable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            return false;
        }
        Object tag = button.getTag();
        if (!(tag instanceof Boolean)) {
            SnsMethodCalculate.markEndTimeMs("getActionButtonColorEnable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            return true;
        }
        boolean zBooleanValue = ((Boolean) tag).booleanValue();
        SnsMethodCalculate.markEndTimeMs("getActionButtonColorEnable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        return zBooleanValue;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f160126v.k(view);
        try {
            TimeLineObject timeLine = this.f160123s.getTimeLine();
            if ((com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f160123s) && timeLine.ContentObj.f408747e == 15) || timeLine.ContentObj.f408747e == 5) {
                SnsAdLivingStreamJumpEvent snsAdLivingStreamJumpEvent = new SnsAdLivingStreamJumpEvent();
                snsAdLivingStreamJumpEvent.f52135g.f212446a = pw3.x0.V(this.f160123s);
                snsAdLivingStreamJumpEvent.e();
            }
        } catch (Throwable unused) {
        }
        if (w(this.f160123s, this.f160112e)) {
            int i16 = this.f160111d == 0 ? 1 : 2;
            SnsInfo snsInfo = this.f160123s;
            u(snsInfo, i16, na.a(i16, snsInfo != null ? snsInfo.field_snsId : 0L));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q() {
        /*
            r6 = this;
            java.lang.String r0 = "hasSetTextColorsWithConfigInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            boolean r3 = com.tencent.mm.ui.oj.C()     // Catch: java.lang.IllegalArgumentException -> L2c
            r4 = 1
            if (r3 == 0) goto L1b
            com.tencent.mm.plugin.sns.storage.ADXml$AdCardActionBtnInfo r3 = r6.f160124t     // Catch: java.lang.IllegalArgumentException -> L2c
            java.lang.String r3 = r3.btnDarkColor     // Catch: java.lang.IllegalArgumentException -> L2c
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)     // Catch: java.lang.IllegalArgumentException -> L2c
            if (r3 != 0) goto L1b
        L19:
            r2 = r4
            goto L35
        L1b:
            boolean r3 = com.tencent.mm.ui.oj.C()     // Catch: java.lang.IllegalArgumentException -> L2c
            if (r3 != 0) goto L35
            com.tencent.mm.plugin.sns.storage.ADXml$AdCardActionBtnInfo r3 = r6.f160124t     // Catch: java.lang.IllegalArgumentException -> L2c
            java.lang.String r3 = r3.btnColor     // Catch: java.lang.IllegalArgumentException -> L2c
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)     // Catch: java.lang.IllegalArgumentException -> L2c
            if (r3 != 0) goto L35
            goto L19
        L2c:
            r3 = 0
            java.lang.String r4 = "MicroMsg.SnsAdCardActionBtnCtrl"
            java.lang.String r5 = "parse color error!"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r5, r3)
        L35:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.oa.q():boolean");
    }

    public void r(float f16) {
        SnsMethodCalculate.markStartTimeMs("onNormalViewAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        this.f160114g.setAlpha(f16);
        this.f160116i.setAlpha(f16);
        this.f160117m.setAlpha(f16);
        SnsMethodCalculate.markEndTimeMs("onNormalViewAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public void s(float f16) {
        SnsMethodCalculate.markStartTimeMs("onSellPointViewAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        View view = this.f160121q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "onSellPointViewAnim", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsAdCardActionBtnCtrl", "onSellPointViewAnim", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        SnsMethodCalculate.markEndTimeMs("onSellPointViewAnim", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public final void t(String str, String str2, TextView textView, TextView textView2) {
        SnsMethodCalculate.markStartTimeMs("refreshTitleAndDesc", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        if (TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                textView.setVisibility(8);
            } else {
                com.tencent.mm.smiley.w1 w1VarGa = com.tencent.mm.smiley.w1.ga();
                textView.getContext();
                textView.setText(w1VarGa.sa(str2, true));
                textView.setVisibility(0);
                textView.setTypeface(Typeface.defaultFromStyle(0));
            }
            textView2.setVisibility(8);
        } else {
            com.tencent.mm.smiley.w1 w1VarGa2 = com.tencent.mm.smiley.w1.ga();
            textView.getContext();
            textView.setText(w1VarGa2.sa(str, true));
            textView.setVisibility(0);
            textView.setTypeface(Typeface.defaultFromStyle(1));
            if (TextUtils.isEmpty(str2)) {
                textView2.setVisibility(8);
            } else {
                com.tencent.mm.smiley.w1 w1VarGa3 = com.tencent.mm.smiley.w1.ga();
                textView2.getContext();
                textView2.setText(w1VarGa3.sa(str2, true));
                textView2.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("refreshTitleAndDesc", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public final void v(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setActionButtonColorEnable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        Button button = this.f160118n;
        if (button == null) {
            SnsMethodCalculate.markEndTimeMs("setActionButtonColorEnable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        } else {
            button.setTag(Boolean.valueOf(z16));
            SnsMethodCalculate.markEndTimeMs("setActionButtonColorEnable", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:52|54|103|55|(9:63|(2:67|(1:69))|71|73|100|74|(2:84|(1:94)(3:88|(1:90)(1:91)|92))(4:78|(1:80)(1:81)|101|82)|97|98)(2:59|(1:61))|62|73|100|74|(3:76|84|(2:86|94)(0))(0)|97|98|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00f4, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00bd A[Catch: IllegalArgumentException -> 0x00f4, TRY_ENTER, TryCatch #0 {IllegalArgumentException -> 0x00f4, blocks: (B:74:0x0080, B:76:0x008e, B:78:0x0098, B:80:0x009e, B:81:0x00ab, B:84:0x00bd, B:86:0x00c3, B:88:0x00cd, B:90:0x00d3, B:92:0x00ec, B:91:0x00e0), top: B:100:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.util.Pair x() {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.oa.x():android.util.Pair");
    }

    public final void y(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("updateActionBtnText", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        int i16 = this.f160124t.clickActionInfo.f152821b;
        boolean z16 = false;
        if (i16 == 2) {
            if (TextUtils.isEmpty(this.f160118n.getText().toString())) {
                this.f160118n.setText(this.f160124t.btnTitle);
            }
            Button button = this.f160118n;
            ADXml.AdCardActionBtnInfo adCardActionBtnInfo = this.f160124t;
            AdClickActionInfo adClickActionInfo = adCardActionBtnInfo.clickActionInfo;
            new da(button, adClickActionInfo.B, adClickActionInfo.A, adCardActionBtnInfo.btnTitle).execute(new Void[0]);
        } else if (i16 == 6) {
            try {
                String strT0 = pw3.x0.t0(snsInfo.field_snsId);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strT0)) {
                    if ("1".equals(com.tencent.mm.plugin.sns.storage.r2.a(strT0))) {
                        if (!q()) {
                            this.f160118n.setTextColor(-7829368);
                        }
                        this.f160118n.setText(this.f160124t.clickActionInfo.f152849p);
                        this.f160118n.setEnabled(false);
                        v(false);
                        x();
                    } else {
                        this.f160118n.setText(this.f160124t.btnTitle);
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsAdCardActionBtnCtrl", th6.toString(), null);
            }
        } else if (i16 == 7) {
            ((rd5.t0) rd5.t0.f344539d).g(new ba(this));
        } else if (i16 == 13) {
            z();
        } else if (i16 == 16) {
            String strD = nr3.d.d(pw3.x0.t0(this.f160123s.field_snsId), this.f160124t.clickActionInfo.f152844m0);
            C(strD);
            if (this.f160124t.clickActionInfo.f152844m0 != null && !"1000".equals(strD)) {
                nr3.d.c(pw3.x0.t0(this.f160123s.field_snsId), this.f160123s.getUxinfo(), this.f160124t.clickActionInfo.f152844m0.f374827a, new ca(this));
            }
        } else {
            CharSequence text = this.f160118n.getText();
            if (text == null || TextUtils.isEmpty(text.toString())) {
                this.f160118n.setText(this.f160124t.btnTitle);
            } else {
                SnsMethodCalculate.markStartTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                if (snsInfo == null || snsInfo.getAdXml() == null || snsInfo.getAdXml().adLiveInfo == null) {
                    SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                } else {
                    SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
                    z16 = true;
                }
                if (!z16) {
                    this.f160118n.setText(this.f160124t.btnTitle);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateActionBtnText", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }

    public final void z() {
        SnsMethodCalculate.markStartTimeMs("updateAddFinderBtnInfo", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        A(this.A);
        ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).ya(this.f160124t.clickActionInfo.finderUsername, new p9(this), 4);
        SnsMethodCalculate.markEndTimeMs("updateAddFinderBtnInfo", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
    }
}
