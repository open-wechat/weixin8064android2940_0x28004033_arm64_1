package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class RangeWidget extends BaseRangeWidget {

    /* renamed from: x */
    public static final /* synthetic */ int f156858x = 0;

    /* renamed from: e */
    public Activity f156859e;

    /* renamed from: f */
    public View f156860f;

    /* renamed from: g */
    public SnsUploadConfigView f156861g;

    /* renamed from: h */
    public WeImageView f156862h;

    /* renamed from: i */
    public TextView f156863i;

    /* renamed from: m */
    public TextView f156864m;

    /* renamed from: n */
    public LinearLayout f156865n;

    /* renamed from: o */
    public TextView f156866o;

    /* renamed from: p */
    public View f156867p;

    /* renamed from: q */
    public int f156868q;

    /* renamed from: r */
    public jx3.v f156869r;

    /* renamed from: s */
    public String f156870s;

    /* renamed from: t */
    public String f156871t;

    /* renamed from: u */
    public String f156872u;

    /* renamed from: v */
    public View.OnClickListener f156873v;

    /* renamed from: w */
    public int f156874w;

    public RangeWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156868q = 0;
        this.f156869r = null;
        this.f156870s = "";
        this.f156871t = "";
        this.f156872u = "";
        this.f156873v = null;
        this.f156874w = 0;
        c(context);
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public void a(SnsUploadConfigView snsUploadConfigView) {
        SnsMethodCalculate.markStartTimeMs("initWidget", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        this.f156861g = snsUploadConfigView;
        SnsMethodCalculate.markEndTimeMs("initWidget", "com.tencent.mm.plugin.sns.ui.RangeWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public boolean b(int i16, int i17, Intent intent, AtContactWidget atContactWidget) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        this.f156868q = intent.getIntExtra("Ktag_range_index", 0);
        this.f156870s = intent.getStringExtra("Klabel_name_list");
        this.f156871t = intent.getStringExtra("Kother_user_name_list");
        this.f156872u = intent.getStringExtra("Kchat_room_name_list");
        int maxTagNameLen = getMaxTagNameLen();
        String str = "";
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156872u)) {
            str = "" + com.tencent.mm.sdk.platformtools.x8.c1(d(Arrays.asList(this.f156872u.split(","))), ",");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156870s)) {
            if (str.length() > 0) {
                str = str + "," + this.f156870s;
            } else {
                str = str + this.f156870s;
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f156871t)) {
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(d(Arrays.asList(this.f156871t.split(","))), ",");
            if (str.length() > 0) {
                str = str + "," + strC1;
            } else {
                str = str + strC1;
            }
        }
        if (maxTagNameLen != -1 && str != null && str.length() > maxTagNameLen) {
            str = str.substring(0, maxTagNameLen) + "...";
        }
        int i18 = this.f156868q;
        SnsMethodCalculate.markStartTimeMs("handleRangeChoose", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        float textSize = this.f156864m.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize);
        WeImageView weImageView = this.f156862h;
        if (weImageView != null) {
            weImageView.s(R.raw.album_group_icon_pressed, R.color.aaq);
            this.f156863i.setTextColor(getResources().getColor(R.color.su));
            this.f156864m.setTextColor(getResources().getColor(R.color.su));
        }
        SnsUploadConfigView snsUploadConfigView = this.f156861g;
        if (snsUploadConfigView != null) {
            snsUploadConfigView.setPrivated(false);
        }
        if (i18 == 0) {
            WeImageView weImageView2 = this.f156862h;
            if (weImageView2 != null) {
                weImageView2.s(R.raw.album_group_icon_normal, R.color.ui);
                this.f156863i.setTextColor(getResources().getColor(R.color.a0c));
                this.f156864m.setTextColor(getResources().getColor(R.color.jj));
            }
            this.f156864m.setText(R.string.jbq);
        } else if (i18 == 1) {
            SnsUploadConfigView snsUploadConfigView2 = this.f156861g;
            if (snsUploadConfigView2 != null) {
                snsUploadConfigView2.setPrivated(true);
            }
            if (atContactWidget != null && this.f156861g != null && atContactWidget.getAtList().size() > 0) {
                tw4.e1.i(this.f156859e, R.string.jfw, R.string.yv);
                atContactWidget.a();
            }
            this.f156864m.setText(R.string.jbo);
        } else if (i18 == 2) {
            if (this.f156862h != null) {
                this.f156863i.setText(getResources().getString(R.string.jg1));
                if (com.tencent.mm.sdk.platformtools.x8.J0(spannableStringJ)) {
                    this.f156862h.s(R.raw.album_group_icon_normal, R.color.ui);
                    this.f156863i.setTextColor(getResources().getColor(R.color.a0c));
                    this.f156864m.setTextColor(getResources().getColor(R.color.jj));
                } else {
                    this.f156863i.setTextColor(getResources().getColor(R.color.su));
                    this.f156864m.setTextColor(getResources().getColor(R.color.su));
                }
            }
            this.f156864m.setText(spannableStringJ);
        } else if (i18 == 3) {
            if (this.f156862h != null) {
                this.f156863i.setText(getResources().getString(R.string.jfj));
                if (com.tencent.mm.sdk.platformtools.x8.J0(spannableStringJ)) {
                    this.f156862h.s(R.raw.album_group_icon_normal, R.color.ui);
                    this.f156863i.setTextColor(getResources().getColor(R.color.a0c));
                    this.f156864m.setTextColor(getResources().getColor(R.color.jj));
                } else {
                    this.f156862h.setIconColor(-65536);
                    this.f156863i.setTextColor(-65536);
                    this.f156864m.setTextColor(-65536);
                }
            }
            this.f156864m.setText(spannableStringJ);
        }
        SnsMethodCalculate.markEndTimeMs("handleRangeChoose", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        return true;
    }

    public final void c(Context context) {
        jx3.v vVar;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.RangeWidget");
        this.f156859e = (Activity) context;
        this.f156860f = View.inflate(context, getLayoutResource(), this);
        this.f156869r = com.tencent.mm.plugin.sns.model.l4.Vc().g();
        this.f156864m = (TextView) this.f156860f.findViewById(R.id.nbu);
        this.f156863i = (TextView) this.f156860f.findViewById(R.id.i0l);
        this.f156862h = (WeImageView) this.f156860f.findViewById(R.id.li0);
        this.f156865n = (LinearLayout) this.f156860f.findViewById(R.id.nbs);
        this.f156866o = (TextView) this.f156860f.findViewById(R.id.nbr);
        this.f156867p = this.f156860f.findViewById(R.id.li3);
        this.f156860f.setOnClickListener(new b8(this));
        LinearLayout linearLayout = this.f156865n;
        if (linearLayout != null && this.f156866o != null && this.f156867p != null) {
            linearLayout.setOnClickListener(new c8(this));
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_last_range_enable, 1) == 1;
            this.f156867p.setBackground(null);
            this.f156865n.setVisibility(8);
            if (z16 && (vVar = this.f156869r) != null && (linkedList = vVar.f284572d) != null && !linkedList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f156869r.f284572d.iterator();
                while (it.hasNext()) {
                    jx3.w wVar = (jx3.w) it.next();
                    int i16 = wVar.f284576e;
                    if (i16 == 1) {
                        String strG = ((kz2.b) lz2.a.a()).g(wVar.f284575d);
                        if (strG != null) {
                            arrayList.add(strG);
                        }
                    } else if (i16 == 2) {
                        rg0.j1.i();
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(wVar.f284575d, true);
                        if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                            arrayList.add(wVar.f284575d);
                        }
                    } else {
                        arrayList.add(wVar.f284575d);
                    }
                }
                if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
                    this.f156867p.setBackground(context.getResources().getDrawable(R.drawable.bfj));
                    this.f156865n.setVisibility(0);
                    String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(d(arrayList), ",");
                    TextView textView = this.f156866o;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Context context2 = getContext();
                    String str = String.format(context.getResources().getString(R.string.jfk), strC1);
                    float textSize = this.f156866o.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize));
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().f58316f = this.f156869r.f284574f ? 2 : 1;
                    com.tencent.mm.plugin.sns.model.l4.rd().execute(new d8(this));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.RangeWidget");
    }

    public final List d(List list) {
        SnsMethodCalculate.markStartTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        LinkedList linkedList = new LinkedList();
        rg0.j1.i();
        if (!rg0.j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.RangeWidget");
            return linkedList;
        }
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.RangeWidget");
            return linkedList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strL2 = (String) it.next();
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strL2, true);
            if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                strL2 = d3VarN.l2();
            }
            linkedList.add(strL2);
        }
        SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        return linkedList;
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public int getLabelRange() {
        SnsMethodCalculate.markStartTimeMs("getLabelRange", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        int i16 = this.f156868q;
        SnsMethodCalculate.markEndTimeMs("getLabelRange", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        return i16;
    }

    public int getLayoutResource() {
        SnsMethodCalculate.markStartTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        SnsMethodCalculate.markEndTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        return R.layout.cby;
    }

    public int getMaxTagNameLen() {
        SnsMethodCalculate.markStartTimeMs("getMaxTagNameLen", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        SnsMethodCalculate.markEndTimeMs("getMaxTagNameLen", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        return -1;
    }

    public void setEnablePrivate(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnablePrivate", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        SnsMethodCalculate.markEndTimeMs("setEnablePrivate", "com.tencent.mm.plugin.sns.ui.RangeWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public void setRangeTipClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setRangeTipClickListener", "com.tencent.mm.plugin.sns.ui.RangeWidget");
        this.f156873v = onClickListener;
        SnsMethodCalculate.markEndTimeMs("setRangeTipClickListener", "com.tencent.mm.plugin.sns.ui.RangeWidget");
    }

    public RangeWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156868q = 0;
        this.f156869r = null;
        this.f156870s = "";
        this.f156871t = "";
        this.f156872u = "";
        this.f156873v = null;
        this.f156874w = 0;
        c(context);
    }
}
