package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.TimelineGroupUserBehaviorStruct;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class NewRangeWidget extends BaseRangeWidget {

    /* renamed from: z, reason: collision with root package name */
    public static final String f156651z = com.tencent.mm.sdk.platformtools.a3.j(R.string.jbm);

    /* renamed from: e, reason: collision with root package name */
    public Activity f156652e;

    /* renamed from: f, reason: collision with root package name */
    public View f156653f;

    /* renamed from: g, reason: collision with root package name */
    public SnsUploadConfigView f156654g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f156655h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f156656i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f156657m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f156658n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f156659o;

    /* renamed from: p, reason: collision with root package name */
    public View f156660p;

    /* renamed from: q, reason: collision with root package name */
    public int f156661q;

    /* renamed from: r, reason: collision with root package name */
    public jx3.v f156662r;

    /* renamed from: s, reason: collision with root package name */
    public String f156663s;

    /* renamed from: t, reason: collision with root package name */
    public String f156664t;

    /* renamed from: u, reason: collision with root package name */
    public String f156665u;

    /* renamed from: v, reason: collision with root package name */
    public ArrayList f156666v;

    /* renamed from: w, reason: collision with root package name */
    public View.OnClickListener f156667w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f156668x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f156669y;

    public NewRangeWidget(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156661q = 0;
        this.f156662r = null;
        this.f156663s = "";
        this.f156664t = "";
        this.f156665u = "";
        this.f156666v = new ArrayList();
        this.f156667w = null;
        d(context);
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public void a(SnsUploadConfigView snsUploadConfigView) {
        SnsMethodCalculate.markStartTimeMs("initWidget", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        this.f156654g = snsUploadConfigView;
        SnsMethodCalculate.markEndTimeMs("initWidget", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public boolean b(int i16, int i17, Intent intent, AtContactWidget atContactWidget) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        this.f156661q = intent.getIntExtra("Ktag_range_index", 0);
        this.f156663s = intent.getStringExtra("Klabel_name_list");
        this.f156664t = intent.getStringExtra("Kother_user_name_list");
        this.f156665u = intent.getStringExtra("Kchat_room_name_list");
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("label_id");
        this.f156666v = stringArrayListExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRangeWidget", "[onActivityResult] by intent LabelIdList:%s", com.tencent.mm.sdk.platformtools.x8.c1(stringArrayListExtra, ","));
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f156664t)) {
            str = "";
        } else {
            List<String> listAsList = Arrays.asList(this.f156664t.split(","));
            SnsMethodCalculate.markStartTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            LinkedList linkedList = new LinkedList();
            rg0.j1.i();
            if (rg0.j1.b().m() && listAsList != null) {
                int i18 = 0;
                for (String str2 : listAsList) {
                    if (i18 > 20) {
                        break;
                    }
                    String strE = e(str2);
                    if (!TextUtils.isEmpty(strE)) {
                        linkedList.add(strE);
                    }
                    i18++;
                }
                SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            } else {
                SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            }
            str = "" + com.tencent.mm.sdk.platformtools.x8.c1(linkedList, ", ");
        }
        if (com.tencent.mm.sdk.platformtools.x8.L0(this.f156666v) && !com.tencent.mm.sdk.platformtools.x8.K0(this.f156663s)) {
            this.f156666v = new ArrayList();
            List listO1 = com.tencent.mm.sdk.platformtools.x8.O1(this.f156663s, ",");
            for (int i19 = 0; i19 < listO1.size(); i19++) {
                String str3 = (String) listO1.get(i19);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    String strE2 = ((kz2.b) lz2.a.a()).e(str3);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strE2)) {
                        this.f156666v.add(strE2);
                    }
                }
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.L0(this.f156666v)) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f156666v.iterator();
            while (it.hasNext()) {
                String strC = c((String) it.next());
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                    arrayList.add(strC);
                }
            }
            this.f156663s = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, f156651z);
        }
        String str4 = !TextUtils.isEmpty(this.f156663s) ? String.format(is4.a.r(getContext(), R.string.jc7), this.f156663s) : "";
        String str5 = !TextUtils.isEmpty(str) ? String.format(is4.a.r(getContext(), R.string.jc6), str) : "";
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
            this.f156668x.setVisibility(0);
            this.f156668x.setText(com.tencent.mm.smiley.w1.ga().sa(str4, true));
            this.f156668x.setPadding(0, 0, 0, 0);
            this.f156669y.setVisibility(0);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = getContext();
            float textSize = this.f156669y.getTextSize();
            ((w90.e) xVar).getClass();
            this.f156669y.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str5, textSize));
            this.f156669y.setPadding(0, 0, 0, is4.a.h(getContext(), R.dimen.f36506cn));
            this.f156658n.setVisibility(8);
        } else if (!TextUtils.isEmpty(str4)) {
            this.f156668x.setVisibility(0);
            this.f156669y.setVisibility(8);
            this.f156668x.setText(com.tencent.mm.smiley.w1.ga().sa(str4, true));
            this.f156668x.setPadding(0, 0, 0, is4.a.h(getContext(), R.dimen.f36506cn));
            this.f156658n.setVisibility(8);
        } else if (TextUtils.isEmpty(str5)) {
            this.f156668x.setVisibility(8);
            this.f156669y.setVisibility(8);
            TextView textView = this.f156659o;
            if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                this.f156658n.setVisibility(0);
            }
        } else {
            this.f156668x.setVisibility(0);
            this.f156669y.setVisibility(8);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = getContext();
            float textSize2 = this.f156669y.getTextSize();
            ((w90.e) xVar2).getClass();
            this.f156668x.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str5, textSize2));
            this.f156668x.setPadding(0, 0, 0, is4.a.h(getContext(), R.dimen.f36506cn));
            this.f156658n.setVisibility(8);
        }
        String str6 = this.f156663s;
        int i26 = this.f156661q;
        SnsMethodCalculate.markStartTimeMs("handleRangeChoose", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        WeImageView weImageView = this.f156655h;
        if (weImageView != null) {
            weImageView.s(R.raw.album_group_icon_pressed, R.color.aaq);
            this.f156656i.setTextColor(getResources().getColor(R.color.f36036su));
            this.f156657m.setTextColor(getResources().getColor(R.color.f36036su));
        }
        SnsUploadConfigView snsUploadConfigView = this.f156654g;
        if (snsUploadConfigView != null) {
            snsUploadConfigView.setPrivated(false);
        }
        if (i26 == 0) {
            WeImageView weImageView2 = this.f156655h;
            if (weImageView2 != null) {
                weImageView2.s(R.raw.album_group_icon_normal, R.color.f36094ui);
                this.f156656i.setTextColor(getResources().getColor(R.color.a0c));
                this.f156657m.setTextColor(getResources().getColor(R.color.f35705jj));
            }
            this.f156657m.setText(R.string.jbq);
        } else if (i26 == 1) {
            SnsUploadConfigView snsUploadConfigView2 = this.f156654g;
            if (snsUploadConfigView2 != null) {
                snsUploadConfigView2.setPrivated(true);
            }
            if (atContactWidget != null && this.f156654g != null && atContactWidget.getAtList().size() > 0) {
                tw4.e1.i(this.f156652e, R.string.jfw, R.string.f46545yv);
                atContactWidget.a();
            }
            this.f156657m.setText(R.string.jbo);
        } else if (i26 == 2) {
            if (this.f156655h != null) {
                this.f156656i.setText(getResources().getString(R.string.f49013jg1));
                if (com.tencent.mm.sdk.platformtools.x8.J0(str6) && com.tencent.mm.sdk.platformtools.x8.J0(str)) {
                    this.f156655h.s(R.raw.album_group_icon_normal, R.color.f36094ui);
                    this.f156656i.setTextColor(getResources().getColor(R.color.a0c));
                    this.f156657m.setTextColor(getResources().getColor(R.color.f35705jj));
                } else {
                    this.f156656i.setTextColor(getResources().getColor(R.color.f36036su));
                    this.f156657m.setTextColor(getResources().getColor(R.color.f36036su));
                }
            }
            this.f156657m.setText("");
        } else if (i26 == 3) {
            if (this.f156655h != null) {
                this.f156656i.setText(getResources().getString(R.string.jfj));
                if (com.tencent.mm.sdk.platformtools.x8.J0(str6) && com.tencent.mm.sdk.platformtools.x8.J0(str)) {
                    this.f156655h.s(R.raw.album_group_icon_normal, R.color.f36094ui);
                    this.f156656i.setTextColor(getResources().getColor(R.color.a0c));
                    this.f156657m.setTextColor(getResources().getColor(R.color.f35705jj));
                } else {
                    this.f156655h.setIconColor(-65536);
                    this.f156656i.setTextColor(-65536);
                    this.f156657m.setTextColor(-65536);
                }
            }
            this.f156657m.setText("");
        }
        SnsMethodCalculate.markEndTimeMs("handleRangeChoose", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStructE = com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E();
        timelineGroupUserBehaviorStructE.C = timelineGroupUserBehaviorStructE.b("SelectedLabelidList", com.tencent.mm.sdk.platformtools.x8.c1(this.f156666v, ";"), true);
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        return true;
    }

    public final String c(String str) {
        SnsMethodCalculate.markStartTimeMs("getDisplayLabelNameByLabelId", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        String strG = ((kz2.b) lz2.a.a()).g(str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
            strG = "";
        } else if (com.tencent.mm.sdk.platformtools.x8.L0(((kz2.b) lz2.a.a()).j(str))) {
            SnsMethodCalculate.markEndTimeMs("getDisplayLabelNameByLabelId", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            return "";
        }
        SnsMethodCalculate.markEndTimeMs("getDisplayLabelNameByLabelId", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        return strG;
    }

    public final void d(Context context) {
        jx3.v vVar;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        this.f156652e = (Activity) context;
        this.f156653f = View.inflate(context, getLayoutResource(), this);
        this.f156668x = (TextView) findViewById(R.id.g6s);
        this.f156669y = (TextView) findViewById(R.id.f43038mg1);
        this.f156662r = com.tencent.mm.plugin.sns.model.l4.Vc().g();
        this.f156657m = (TextView) this.f156653f.findViewById(R.id.nbu);
        this.f156656i = (TextView) this.f156653f.findViewById(R.id.i0l);
        this.f156655h = (WeImageView) this.f156653f.findViewById(R.id.f42814li0);
        this.f156658n = (LinearLayout) this.f156653f.findViewById(R.id.nbs);
        this.f156659o = (TextView) this.f156653f.findViewById(R.id.nbr);
        this.f156660p = this.f156653f.findViewById(R.id.f42817li3);
        this.f156653f.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.sns.ui.NewRangeWidget$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str = NewRangeWidget.f156651z;
                NewRangeWidget newRangeWidget = this.f156670d;
                newRangeWidget.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/NewRangeWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", newRangeWidget, array);
                SnsMethodCalculate.markStartTimeMs("lambda$init$0", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/plugin/sns/ui/NewRangeWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", newRangeWidget, array2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRangeWidget", "click to jump to SnsLabelUI", null);
                Activity activity = newRangeWidget.f156652e;
                int i16 = NewSnsLabelUI.Q;
                SnsMethodCalculate.markStartTimeMs("getJumpIntent", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewSnsLabelUI", "getJumpIntent", null);
                Intent intent = new Intent(activity, (Class<?>) NewSnsLabelUI.class);
                com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
                l0Var.E().D = 1L;
                l0Var.E().E = 0L;
                SnsMethodCalculate.markEndTimeMs("getJumpIntent", "com.tencent.mm.plugin.sns.ui.NewSnsLabelUI");
                intent.putStringArrayListExtra("label_id", newRangeWidget.f156666v);
                intent.putExtra("KLabel_range_index", newRangeWidget.f156661q);
                intent.putExtra("Klabel_name_list", newRangeWidget.f156663s);
                intent.putExtra("Kother_user_name_list", newRangeWidget.f156664t);
                intent.putExtra("Kchat_room_name_list", newRangeWidget.f156665u);
                intent.putExtra("k_sns_label_ui_style", 0);
                intent.putExtra("Kis_with_together", newRangeWidget.f156516d);
                intent.putExtra("CONTACT_INFO_UI_SOURCE", 81);
                Activity activity2 = newRangeWidget.f156652e;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(5);
                arrayList3.add(intent);
                Collections.reverse(arrayList3);
                ie0.a.k(activity2, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/NewRangeWidget", "lambda$init$0", "(Landroid/view/View;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                SnsMethodCalculate.markStartTimeMs("increaseRangeClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                TimelineGroupUserBehaviorStruct timelineGroupUserBehaviorStruct = l0Var.f155135m;
                if (timelineGroupUserBehaviorStruct != null) {
                    int i17 = timelineGroupUserBehaviorStruct.f58315e;
                    if (i17 <= 0) {
                        timelineGroupUserBehaviorStruct.f58315e = 1;
                    } else {
                        timelineGroupUserBehaviorStruct.f58315e = i17 + 1;
                    }
                }
                SnsMethodCalculate.markEndTimeMs("increaseRangeClick", "com.tencent.mm.plugin.sns.statistics.SnsReportHelper");
                ie0.a.h(newRangeWidget, "com/tencent/mm/plugin/sns/ui/NewRangeWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$init$0", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
                ie0.a.h(newRangeWidget, "com/tencent/mm/plugin/sns/ui/NewRangeWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        LinearLayout linearLayout = this.f156658n;
        if (linearLayout != null && this.f156659o != null && this.f156660p != null) {
            linearLayout.setOnClickListener(new g6(this));
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_last_range_enable, 1) == 1;
            this.f156660p.setBackground(null);
            this.f156658n.setVisibility(8);
            if (!rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SNS_UPLOAD_USED_NEW_GROUP_BOOLEAN_SYNC, false)) {
                SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
                return;
            }
            if (z16 && (vVar = this.f156662r) != null && (linkedList = vVar.f284572d) != null && !linkedList.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int iMin = Math.min(this.f156662r.f284572d.size(), 20) - 1; iMin >= 0; iMin--) {
                    jx3.w wVar = (jx3.w) this.f156662r.f284572d.get(iMin);
                    int i16 = wVar.f284576e;
                    if (i16 == 1) {
                        if (!hashSet.contains(wVar.f284575d) && !com.tencent.mm.sdk.platformtools.x8.K0(wVar.f284575d)) {
                            String strC = c(wVar.f284575d);
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(strC)) {
                                arrayList.add(0, strC);
                                hashSet.add(wVar.f284575d);
                            }
                        }
                    } else if (i16 == 2) {
                        rg0.j1.i();
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(wVar.f284575d, true);
                        if (d3VarN != null && ((int) d3VarN.f61774x2) != 0) {
                            arrayList.add(wVar.f284575d);
                        }
                    } else {
                        String strE = e(wVar.f284575d);
                        if (!TextUtils.isEmpty(strE)) {
                            arrayList.add(strE);
                        }
                    }
                }
                if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList)) {
                    this.f156660p.setBackground(context.getResources().getDrawable(R.drawable.bfj));
                    this.f156658n.setVisibility(0);
                    String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, f156651z);
                    TextView textView = this.f156659o;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Context context2 = getContext();
                    String str = String.format(context.getResources().getString(R.string.jfk), strC1);
                    float textSize = this.f156659o.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str, textSize));
                    com.tencent.mm.plugin.sns.statistics.l0.f155111l0.E().f58316f = this.f156662r.f284574f ? 2 : 1;
                    com.tencent.mm.plugin.sns.model.l4.rd().execute(new h6(this));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
    }

    public final String e(String str) {
        SnsMethodCalculate.markStartTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        String strE = nt0.x1.e(str);
        if (!TextUtils.isEmpty(strE)) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            return strE;
        }
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null || TextUtils.isEmpty(d3VarN.k2())) {
            SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
            return "";
        }
        String strK2 = d3VarN.k2();
        SnsMethodCalculate.markEndTimeMs("usernameToDisplayName", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        return strK2;
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public int getLabelRange() {
        SnsMethodCalculate.markStartTimeMs("getLabelRange", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        int i16 = this.f156661q;
        SnsMethodCalculate.markEndTimeMs("getLabelRange", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        return i16;
    }

    public int getLayoutResource() {
        SnsMethodCalculate.markStartTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        SnsMethodCalculate.markEndTimeMs("getLayoutResource", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        return R.layout.c7r;
    }

    public int getMaxTagNameLen() {
        SnsMethodCalculate.markStartTimeMs("getMaxTagNameLen", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        SnsMethodCalculate.markEndTimeMs("getMaxTagNameLen", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        return -1;
    }

    public void setEnablePrivate(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setEnablePrivate", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        SnsMethodCalculate.markEndTimeMs("setEnablePrivate", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
    }

    @Override // com.tencent.mm.plugin.sns.ui.BaseRangeWidget
    public void setRangeTipClickListener(View.OnClickListener onClickListener) {
        SnsMethodCalculate.markStartTimeMs("setRangeTipClickListener", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
        this.f156667w = onClickListener;
        SnsMethodCalculate.markEndTimeMs("setRangeTipClickListener", "com.tencent.mm.plugin.sns.ui.NewRangeWidget");
    }

    public NewRangeWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156661q = 0;
        this.f156662r = null;
        this.f156663s = "";
        this.f156664t = "";
        this.f156665u = "";
        this.f156666v = new ArrayList();
        this.f156667w = null;
        d(context);
    }
}
