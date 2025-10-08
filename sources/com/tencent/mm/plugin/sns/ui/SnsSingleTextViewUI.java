package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.ContextMenu;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsTranslateFinishEvent;
import com.tencent.mm.autogen.events.SnsTranslateStartEvent;
import com.tencent.mm.autogen.events.SnsUnTranslateEvent;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.io.IOException;
import wq4.mv5;
import wq4.w66;

/* loaded from: classes4.dex */
public class SnsSingleTextViewUI extends MMSecDataActivity {

    /* renamed from: e, reason: collision with root package name */
    public TextView f157614e;

    /* renamed from: f, reason: collision with root package name */
    public String f157615f;

    /* renamed from: g, reason: collision with root package name */
    public String f157616g;

    /* renamed from: m, reason: collision with root package name */
    public int f157619m;

    /* renamed from: o, reason: collision with root package name */
    public int f157621o;

    /* renamed from: q, reason: collision with root package name */
    public SnsInfo f157623q;

    /* renamed from: s, reason: collision with root package name */
    public SnsTranslateResultView f157625s;

    /* renamed from: t, reason: collision with root package name */
    public final IListener f157626t;

    /* renamed from: u, reason: collision with root package name */
    public final IListener f157627u;

    /* renamed from: v, reason: collision with root package name */
    public final IListener f157628v;

    /* renamed from: w, reason: collision with root package name */
    public final tw4.t4 f157629w;

    /* renamed from: h, reason: collision with root package name */
    public String f157617h = null;

    /* renamed from: i, reason: collision with root package name */
    public String f157618i = null;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f157620n = null;

    /* renamed from: p, reason: collision with root package name */
    public mv5 f157622p = null;

    /* renamed from: r, reason: collision with root package name */
    public boolean f157624r = false;

    public SnsSingleTextViewUI() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f157626t = new IListener<SnsTranslateStartEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI.1
            {
                this.__eventId = 1200144606;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$1");
                SnsTranslateStartEvent snsTranslateStartEvent = (SnsTranslateStartEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$1");
                if (snsTranslateStartEvent instanceof SnsTranslateStartEvent) {
                    SnsSingleTextViewUI snsSingleTextViewUI = SnsSingleTextViewUI.this;
                    if (SnsSingleTextViewUI.L6(snsSingleTextViewUI) != null && com.tencent.mm.sdk.platformtools.x8.D0(SnsSingleTextViewUI.M6(snsSingleTextViewUI), snsTranslateStartEvent.f52188g.f212522b)) {
                        com.tencent.mm.plugin.sns.model.s6.a(SnsSingleTextViewUI.M6(snsSingleTextViewUI), 8);
                        SnsSingleTextViewUI.N6(snsSingleTextViewUI).setVisibility(0);
                        SnsTranslateResultView snsTranslateResultViewN6 = SnsSingleTextViewUI.N6(snsSingleTextViewUI);
                        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                        int i16 = snsSingleTextViewUI.f157619m;
                        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                        snsTranslateResultViewN6.j(i16);
                        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                        snsSingleTextViewUI.f157624r = false;
                        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$1");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$1");
                return false;
            }
        };
        this.f157627u = new IListener<SnsTranslateFinishEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI.2
            {
                this.__eventId = 2139223297;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$2");
                SnsTranslateFinishEvent snsTranslateFinishEvent = (SnsTranslateFinishEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$2");
                if (snsTranslateFinishEvent instanceof SnsTranslateFinishEvent) {
                    SnsSingleTextViewUI snsSingleTextViewUI = SnsSingleTextViewUI.this;
                    if (SnsSingleTextViewUI.L6(snsSingleTextViewUI) != null && com.tencent.mm.sdk.platformtools.x8.D0(SnsSingleTextViewUI.M6(snsSingleTextViewUI), snsTranslateFinishEvent.f52186g.f212349b)) {
                        com.tencent.mm.plugin.sns.model.s6.a(SnsSingleTextViewUI.M6(snsSingleTextViewUI), 8);
                        dl.ax axVar = snsTranslateFinishEvent.f52186g;
                        String str = axVar.f212350c;
                        String str2 = axVar.f212351d;
                        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            SnsSingleTextViewUI.N6(snsSingleTextViewUI).setVisibility(8);
                            com.tencent.mm.plugin.sns.model.s6.k(SnsSingleTextViewUI.M6(snsSingleTextViewUI), 8);
                        } else {
                            SnsSingleTextViewUI.N6(snsSingleTextViewUI).setVisibility(0);
                            SnsTranslateResultView snsTranslateResultViewN6 = SnsSingleTextViewUI.N6(snsSingleTextViewUI);
                            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                            int i16 = snsSingleTextViewUI.f157619m;
                            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                            snsTranslateResultViewN6.d(null, i16, str, str2, true);
                            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                            snsSingleTextViewUI.f157624r = true;
                            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$2");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$2");
                return false;
            }
        };
        this.f157628v = new IListener<SnsUnTranslateEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI.3
            {
                this.__eventId = -868441523;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$3");
                SnsUnTranslateEvent snsUnTranslateEvent = (SnsUnTranslateEvent) iEvent;
                SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$3");
                if (snsUnTranslateEvent instanceof SnsUnTranslateEvent) {
                    SnsSingleTextViewUI snsSingleTextViewUI = SnsSingleTextViewUI.this;
                    if (com.tencent.mm.sdk.platformtools.x8.D0(SnsSingleTextViewUI.M6(snsSingleTextViewUI), snsUnTranslateEvent.f52189g.f212661b)) {
                        com.tencent.mm.plugin.sns.model.s6.k(snsUnTranslateEvent.f52189g.f212661b, 8);
                        SnsSingleTextViewUI.N6(snsSingleTextViewUI).setVisibility(8);
                        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                        snsSingleTextViewUI.f157624r = false;
                        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
                    }
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$3");
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI$3");
                return false;
            }
        };
        this.f157629w = new Cdo(this);
    }

    public static /* synthetic */ SnsInfo L6(SnsSingleTextViewUI snsSingleTextViewUI) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        SnsInfo snsInfo = snsSingleTextViewUI.f157623q;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return snsInfo;
    }

    public static /* synthetic */ String M6(SnsSingleTextViewUI snsSingleTextViewUI) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        String str = snsSingleTextViewUI.f157618i;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return str;
    }

    public static /* synthetic */ SnsTranslateResultView N6(SnsSingleTextViewUI snsSingleTextViewUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        SnsTranslateResultView snsTranslateResultView = snsSingleTextViewUI.f157625s;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return snsTranslateResultView;
    }

    public static /* synthetic */ TextView O6(SnsSingleTextViewUI snsSingleTextViewUI) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        TextView textView = snsSingleTextViewUI.f157614e;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return textView;
    }

    public static /* synthetic */ String P6(SnsSingleTextViewUI snsSingleTextViewUI) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        String str = snsSingleTextViewUI.f157616g;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return str;
    }

    public static /* synthetic */ mv5 Q6(SnsSingleTextViewUI snsSingleTextViewUI) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        mv5 mv5Var = snsSingleTextViewUI.f157622p;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return mv5Var;
    }

    public final boolean R6() {
        SnsMethodCalculate.markStartTimeMs("isValidComment", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        mv5 mv5Var = this.f157622p;
        boolean z16 = false;
        if (mv5Var != null && ((mv5Var.f405210m != 0 || mv5Var.f405215r != 0) && !com.tencent.mm.sdk.platformtools.x8.K0(mv5Var.f405208h))) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isValidComment", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return z16;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        return R.layout.ctn;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int i16;
        Bundle bundle2;
        com.tencent.mm.plugin.sns.model.r6 r6VarF;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        super.onCreate(bundle);
        setMMTitle(R.string.j9b);
        setBackBtn(new co(this));
        SnsMethodCalculate.markStartTimeMs("registerReporterData", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        qo3.g gVar = new qo3.g(1);
        ((y80.e) eVar).getClass();
        vo3.a aVar = (vo3.a) d05.z.f207384a.a(this).a(vo3.a.class);
        if (aVar != null) {
            aVar.F3(gVar);
        }
        SnsMethodCalculate.markEndTimeMs("registerReporterData", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        this.f157615f = getIntent().getStringExtra("sns_text_show");
        String stringExtra = getIntent().getStringExtra("sns_local_id");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f157616g = stringExtra;
        SnsMethodCalculate.markStartTimeMs("initCommentInfo", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        this.f157620n = getIntent().getByteArrayExtra("sns_comment_buf");
        this.f157621o = getIntent().getIntExtra("sns_content_source", 0);
        byte[] bArr = this.f157620n;
        if (bArr != null && bArr.length > 0) {
            mv5 mv5Var = new mv5();
            this.f157622p = mv5Var;
            try {
                mv5Var.parseFrom(this.f157620n);
                StringBuilder sb6 = new StringBuilder();
                mv5 mv5Var2 = this.f157622p;
                int i17 = mv5Var2.f405210m;
                sb6.append(i17 != 0 ? i17 : mv5Var2.f405215r);
                sb6.append("");
                this.f157617h = sb6.toString();
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsSingleTextViewUI", e16, "initCommentInfo error.", new Object[0]);
            }
        }
        SnsMethodCalculate.markEndTimeMs("initCommentInfo", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSingleTextViewUI", "oncreate localId:%s", this.f157616g);
        this.f157623q = com.tencent.mm.plugin.sns.model.l4.ic().J1(this.f157616g);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f157615f)) {
            this.f157615f = "";
        }
        TextView textView = (TextView) findViewById(R.id.nbx);
        this.f157614e = textView;
        textView.setText(this.f157615f, TextView.BufferType.SPANNABLE);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        TextView textView2 = this.f157614e;
        SnsMethodCalculate.markStartTimeMs("getSpanExtra", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        if (this.f157623q == null) {
            SnsMethodCalculate.markEndTimeMs("getSpanExtra", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
            bundle2 = null;
        } else {
            Bundle bundle3 = new Bundle();
            String str = this.f157623q.getUserName() + "#" + pw3.x0.t0(this.f157623q.field_snsId);
            mv5 mv5Var3 = this.f157622p;
            if (mv5Var3 != null) {
                i16 = pw3.x0.n0(mv5Var3) ? 5 : 4;
                str = str + "#" + this.f157622p.f405204d + "#" + this.f157622p.f405210m;
            } else {
                i16 = 3;
            }
            bundle3.putInt("ShareScene", i16);
            bundle3.putString("ShareSceneId", str);
            bundle3.putLong("CreateTime", this.f157622p != null ? r9.f405209i : this.f157623q.getCreateTime());
            bundle3.putInt("TimelineEnterSource", 1);
            bundle3.putInt("SnsContentType", this.f157623q.field_type);
            SnsMethodCalculate.markEndTimeMs("getSpanExtra", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
            bundle2 = bundle3;
        }
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.a0.o(textView2, 2, 2, bundle2, null, true, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f157614e.getText());
        com.tencent.mm.plugin.sns.ui.widget.n2.k(getContext(), pw3.x0.t0(this.f157623q.field_snsId), this.f157622p, spannableStringBuilder, null);
        this.f157614e.setText(spannableStringBuilder);
        if (kx3.g.x(this.f157623q)) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(this.f157614e.getText());
            CharSequence text = this.f157614e.getText();
            SnsMethodCalculate.markStartTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
            pw3.d1.f331405a.h(text, true);
            SnsMethodCalculate.markEndTimeMs("checkStyleAndReplaceClickSpanColor", "com.tencent.mm.plugin.sns.data.SnsUtilExt");
            this.f157614e.setText(spannableStringBuilder2, TextView.BufferType.SPANNABLE);
        }
        SnsInfo snsInfo = this.f157623q;
        mv5 mv5Var4 = this.f157622p;
        TextView view = this.f157614e;
        SnsMethodCalculate.markStartTimeMs("onSnsSingleTextViewBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
        kotlin.jvm.internal.o.g(view, "view");
        w66 w66Var = new w66();
        if (mv5Var4 != null) {
            w66Var.f413193e = pw3.x0.n0(mv5Var4) ? 5 : 4;
            w66Var.f413194f = snsInfo.getUserName() + '#' + pw3.x0.t0(snsInfo.field_snsId) + '#' + mv5Var4.f405204d + '#' + mv5Var4.f405210m;
            w66Var.f413195g = (long) mv5Var4.f405209i;
        } else {
            w66Var.f413193e = 3;
            w66Var.f413194f = snsInfo.getUserName() + '#' + pw3.x0.t0(snsInfo.field_snsId);
            w66Var.f413195g = (long) snsInfo.getCreateTime();
        }
        w66Var.f413196h = 1;
        w66Var.f413197i = snsInfo.field_type;
        z80.e eVar2 = (z80.e) bv4.n0.c(z80.e.class);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qo3.n nVarFa = ((y80.e) eVar2).fa(context, 1);
        if (nVarFa != null) {
            ((qo3.g) nVarFa).b(String.valueOf(view.hashCode()), w66Var);
        }
        SnsMethodCalculate.markEndTimeMs("onSnsSingleTextViewBindView", "com.tencent.mm.plugin.sns.reportflow.SnsTagSearchSpanClickReportFlow$Companion");
        this.f157614e.setOnTouchListener(new com.tencent.mm.pluginsdk.ui.span.w0());
        new com.tencent.mm.ui.tools.m5(this).c(this.f157614e, this, this.f157629w);
        SnsTranslateResultView snsTranslateResultView = (SnsTranslateResultView) findViewById(R.id.nc8);
        this.f157625s = snsTranslateResultView;
        snsTranslateResultView.setResultTextSize(this.f157614e.getTextSize());
        if (this.f157623q != null) {
            if (R6()) {
                this.f157618i = com.tencent.mm.plugin.sns.model.s6.e(this.f157623q.getSnsId(), this.f157617h);
                this.f157619m = 2;
            } else {
                this.f157618i = this.f157623q.getSnsId();
                this.f157619m = 1;
            }
            if (com.tencent.mm.plugin.sns.model.s6.h(this.f157618i, 8) && (r6VarF = com.tencent.mm.plugin.sns.model.s6.f(this.f157618i)) != null && r6VarF.f154889d) {
                this.f157625s.setVisibility(0);
                this.f157625s.d(null, this.f157619m, r6VarF.f154887b, r6VarF.f154888c, false);
                this.f157624r = true;
            }
        }
        this.f157626t.alive();
        this.f157627u.alive();
        this.f157628v.alive();
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        if (view instanceof TextView) {
            SnsInfo snsInfo = this.f157623q;
            int i17 = 0;
            if (snsInfo != null && !snsInfo.isNoCopy()) {
                contextMenu.add(0, 0, 0, getString(R.string.f46330sr));
            }
            oq4.l.g("favorite");
            if (!R6()) {
                contextMenu.add(0, 1, 0, getString(R.string.c__));
            }
            contextMenu.add(0, 6, 1, getString(R.string.f46365tr));
            if (this.f157624r) {
                com.tencent.mm.plugin.sns.model.s6.d(contextMenu, !R6());
            } else {
                com.tencent.mm.plugin.sns.model.s6.c(contextMenu, !R6());
            }
            mv5 mv5Var = this.f157622p;
            if (mv5Var != null && com.tencent.mm.plugin.sns.ui.widget.n2.b(mv5Var)) {
                contextMenu.add(0, 37, 0, getContext().getString(R.string.f48966o92));
            }
            contextMenu.add(0, 12, 0, getContext().getString(R.string.f47173cg4));
            String string = this.f157614e.getText().toString();
            SnsInfo snsInfo2 = this.f157623q;
            long j16 = snsInfo2 != null ? snsInfo2.field_snsId : 0L;
            int i18 = this.f157621o;
            if (i18 == 2) {
                i17 = 7;
            } else {
                if (i18 == 1) {
                    i16 = 6;
                }
                tb0.z0 z0Var = (tb0.z0) bv4.n0.c(tb0.z0.class);
                ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
                String strK = es2.n.k(77);
                String strT0 = pw3.x0.t0(j16);
                long length = string.length();
                ((sb0.w2) z0Var).getClass();
                mh4.e3.d(1, strK, 77, 0, "", "", strT0, "", 3, "", 0L, length, i16, "", "", -1, 0);
            }
            i16 = i17;
            tb0.z0 z0Var2 = (tb0.z0) bv4.n0.c(tb0.z0.class);
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            String strK2 = es2.n.k(77);
            String strT02 = pw3.x0.t0(j16);
            long length2 = string.length();
            ((sb0.w2) z0Var2).getClass();
            mh4.e3.d(1, strK2, 77, 0, "", "", strT02, "", 3, "", 0L, length2, i16, "", "", -1, 0);
        }
        SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
        super.onDestroy();
        this.f157626t.dead();
        this.f157627u.dead();
        this.f157628v.dead();
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.SnsSingleTextViewUI");
    }
}
