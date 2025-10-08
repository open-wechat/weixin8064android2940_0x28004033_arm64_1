package qu3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper$FollowUserEventListener;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public class d {

    /* renamed from: s */
    public static String f340264s;

    /* renamed from: a */
    public final Context f340265a;

    /* renamed from: b */
    public com.tencent.mm.ui.widget.dialog.i1 f340266b;

    /* renamed from: c */
    public r3 f340267c;

    /* renamed from: d */
    public SnsInfo f340268d;

    /* renamed from: e */
    public AdClickActionInfo f340269e;

    /* renamed from: f */
    public uq3.x f340270f;

    /* renamed from: g */
    public com.tencent.mm.plugin.sns.model.t f340271g;

    /* renamed from: h */
    public ActionBtnFollowFinderHelper$FollowUserEventListener f340272h;

    /* renamed from: i */
    public View f340273i;

    /* renamed from: j */
    public Button f340274j;

    /* renamed from: k */
    public ImageView f340275k;

    /* renamed from: l */
    public TextView f340276l;

    /* renamed from: m */
    public TextView f340277m;

    /* renamed from: n */
    public TextView f340278n;

    /* renamed from: o */
    public TextView f340279o;

    /* renamed from: p */
    public final au3.k f340280p;

    /* renamed from: q */
    public final int f340281q;

    /* renamed from: r */
    public String f340282r;

    public d(Context context, int i16, au3.k kVar) {
        this.f340265a = context;
        this.f340281q = i16;
        this.f340280p = kVar;
    }

    public static String a(int i16) {
        SnsMethodCalculate.markStartTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        if (f340264s == null) {
            f340264s = k2.f(a3.f181960a);
        }
        if (f340264s == null) {
            f340264s = "";
        }
        if (i16 <= 0) {
            SnsMethodCalculate.markEndTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            return "0";
        }
        if (i16 <= 999) {
            String strValueOf = String.valueOf(i16);
            SnsMethodCalculate.markEndTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            return strValueOf;
        }
        if (!f340264s.equals("zh_CN") && !f340264s.equals("zh_HK") && !f340264s.equals("zh_TW")) {
            if (i16 <= 999000) {
                String string = a3.f181960a.getString(R.string.jd5, Double.valueOf(((i16 * 1.0f) / 1000.0f) - 0.05d));
                SnsMethodCalculate.markEndTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
                return string;
            }
            String string2 = a3.f181960a.getString(R.string.jd7, 999);
            SnsMethodCalculate.markEndTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            return string2;
        }
        if (i16 <= 9999) {
            String strValueOf2 = String.valueOf(i16);
            SnsMethodCalculate.markEndTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            return strValueOf2;
        }
        if (i16 <= 990000) {
            String string3 = a3.f181960a.getString(R.string.jd4, Double.valueOf(((i16 * 1.0f) / 10000.0f) - 0.05d));
            SnsMethodCalculate.markEndTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            return string3;
        }
        String string4 = a3.f181960a.getString(R.string.jd6, 99);
        SnsMethodCalculate.markEndTimeMs("formatNumber", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        return string4;
    }

    public String b() {
        String str;
        SnsMethodCalculate.markStartTimeMs("getFinderUserName", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        uq3.x xVar = this.f340270f;
        if (xVar == null || (str = xVar.f375046a) == null) {
            SnsMethodCalculate.markEndTimeMs("getFinderUserName", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            return "";
        }
        SnsMethodCalculate.markEndTimeMs("getFinderUserName", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        return str;
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("hideProgressDlg", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        r3 r3Var = this.f340267c;
        if (r3Var != null && r3Var.isShowing()) {
            this.f340267c.dismiss();
            m2.j("ActionBtnFollowFinderHelper", "hideProgressDlg", null);
        }
        SnsMethodCalculate.markEndTimeMs("hideProgressDlg", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
    }

    public void d(uq3.x xVar, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f340266b;
        Context context = this.f340265a;
        if (i1Var == null) {
            SnsMethodCalculate.markStartTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.bj_, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R.id.close_icon);
            this.f340274j = (Button) viewInflate.findViewById(R.id.gac);
            this.f340275k = (ImageView) viewInflate.findViewById(R.id.a9m);
            this.f340276l = (TextView) viewInflate.findViewById(R.id.kbf);
            this.f340277m = (TextView) viewInflate.findViewById(R.id.cu2);
            this.f340278n = (TextView) viewInflate.findViewById(R.id.gb0);
            this.f340279o = (TextView) viewInflate.findViewById(R.id.dzz);
            this.f340273i = viewInflate;
            viewFindViewById.setOnClickListener(new a(this));
            this.f340274j.setOnClickListener(new b(this));
            SnsMethodCalculate.markEndTimeMs("initContentView", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1(context, true, 0);
            this.f340266b = i1Var2;
            i1Var2.r(this.f340273i, true);
            com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.f340266b;
            i1Var3.M1 = true;
            i1Var3.e(true);
        }
        SnsMethodCalculate.markStartTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        this.f340276l.setText(xVar.f375048c);
        this.f340277m.setText(xVar.f375049d);
        if (this.f340281q == 1000) {
            this.f340274j.setText(x8.K0(this.f340282r) ? "\u5173\u6ce8\u89c6\u9891\u53f7" : this.f340282r);
        }
        if (i16 > 0) {
            this.f340278n.setText(context.getResources().getString(R.string.j76, a(i16)));
            this.f340278n.setVisibility(0);
        } else {
            this.f340278n.setVisibility(8);
        }
        if (i17 > 0) {
            this.f340279o.setText(context.getResources().getString(R.string.j75, a(i17)));
            this.f340279o.setVisibility(0);
        } else {
            this.f340279o.setVisibility(8);
        }
        bv3.z.c(xVar.f375047b, this.f340275k);
        SnsMethodCalculate.markEndTimeMs("refreshUI", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        if (!this.f340266b.i()) {
            this.f340266b.u();
        }
        SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
    }
}
