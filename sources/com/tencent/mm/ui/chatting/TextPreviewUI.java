package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MessageScheduleReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.MessageSecurityInterceptStruct;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMsgRemindRemake;
import com.tencent.mm.repairer.config.chatting.RepairerConfigTextPreviewSupportQuote;
import com.tencent.mm.ui.AllRemindMsgUI;
import com.tencent.mm.ui.base.CustomScrollView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes7.dex */
public class TextPreviewUI extends BaseMvvmActivity implements com.tencent.mm.modelbase.u0 {

    /* renamed from: J */
    public static final /* synthetic */ int f186689J = 0;
    public eb B;
    public ToolsBar G;
    public View H;
    public View I;

    /* renamed from: h */
    public wn4.e f186693h;

    /* renamed from: i */
    public int f186694i;

    /* renamed from: m */
    public r55.t f186695m;

    /* renamed from: n */
    public o55.r f186696n;

    /* renamed from: o */
    public CharSequence f186697o;

    /* renamed from: p */
    public View f186698p;

    /* renamed from: q */
    public View f186699q;

    /* renamed from: r */
    public View f186700r;

    /* renamed from: s */
    public CustomScrollView f186701s;

    /* renamed from: t */
    public Animation f186702t;

    /* renamed from: u */
    public Animation f186703u;

    /* renamed from: v */
    public com.tencent.mm.storage.i8 f186704v;

    /* renamed from: z */
    public String f186708z;

    /* renamed from: e */
    public TextView f186690e = null;

    /* renamed from: f */
    public TextView f186691f = null;

    /* renamed from: g */
    public CharSequence f186692g = null;

    /* renamed from: w */
    public int f186705w = 0;

    /* renamed from: x */
    public boolean f186706x = false;

    /* renamed from: y */
    public boolean f186707y = false;
    public boolean A = false;
    public com.tencent.mm.ui.chatting.view.l C = null;
    public boolean D = false;
    public final com.tencent.mm.pluginsdk.ui.span.x E = new xc(this);
    public boolean F = false;

    public static void L6(TextPreviewUI textPreviewUI, Context context, CharSequence charSequence) {
        textPreviewUI.getClass();
        Intent intent = new Intent(context, (Class<?>) MsgRetransmitUI.class);
        intent.putExtra("Retr_Msg_content", charSequence);
        intent.putExtra("Retr_Msg_Id", textPreviewUI.f186704v.getMsgId());
        intent.putExtra("Retr_MsgTalker", textPreviewUI.f186704v.V0());
        intent.putExtra("Retr_Msg_Type", 4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/chatting/TextPreviewUI", "sendMsg", "(Landroid/content/Context;Ljava/lang/CharSequence;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/chatting/TextPreviewUI", "sendMsg", "(Landroid/content/Context;Ljava/lang/CharSequence;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ((tv.y) ((uv.f0) bv4.n0.c(uv.f0.class))).db(5);
    }

    public static void M6(TextPreviewUI textPreviewUI) {
        if (textPreviewUI.H == null || !com.tencent.mm.sdk.platformtools.x8.K0(nt0.s9.t(textPreviewUI.f186704v)) || textPreviewUI.A) {
            return;
        }
        textPreviewUI.H.setAnimation(textPreviewUI.f186702t);
        View view = textPreviewUI.H;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/TextPreviewUI", "showToolsBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/TextPreviewUI", "showToolsBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static void N6(com.tencent.mm.storage.i8 i8Var, int i16, int i17) {
        int iJ;
        if (i8Var != null && (iJ = nt0.s9.j(i8Var)) > 0) {
            MessageSecurityInterceptStruct messageSecurityInterceptStruct = new MessageSecurityInterceptStruct();
            int i18 = com.tencent.mm.storage.d3.E4(i8Var.V0()) || com.tencent.mm.storage.d3.h4(i8Var.V0()) ? 2 : 1;
            int i19 = i8Var.J0() == 1 ? 1 : 0;
            messageSecurityInterceptStruct.f56298f = i8Var.P0();
            messageSecurityInterceptStruct.f56296d = i18;
            messageSecurityInterceptStruct.f56297e = i19;
            messageSecurityInterceptStruct.f56301i = iJ;
            messageSecurityInterceptStruct.f56299g = i16;
            messageSecurityInterceptStruct.f56300h = i17;
            messageSecurityInterceptStruct.k();
        }
    }

    public static void O6(TextPreviewUI textPreviewUI) {
        r55.t tVar = textPreviewUI.f186695m;
        if (tVar != null) {
            tVar.h();
            r55.t tVar2 = textPreviewUI.f186695m;
            tVar2.H = true;
            tVar2.I = true;
            tVar2.f();
        }
    }

    public final void P6() {
        View view = this.I;
        if (view == null || this.f186690e == null) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        this.f186690e.getLocationOnScreen(iArr2);
        boolean z16 = false;
        int i16 = iArr[0];
        int i17 = iArr[1];
        int width = this.I.getWidth() + i16;
        int height = this.I.getHeight() + i17;
        int i18 = iArr2[0];
        int i19 = iArr2[1];
        int width2 = this.f186690e.getWidth() + i18;
        int height2 = this.f186690e.getHeight() + i19;
        if (width >= i18 && i16 <= width2 && height >= i19 && i17 <= height2) {
            z16 = true;
        }
        if (z16) {
            this.I.setElevation(10.0f);
        } else {
            this.I.setElevation(0.0f);
        }
    }

    public String Q6(com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        int i16;
        if (i8Var.a3() || i8Var.t2()) {
            String strJ = i8Var.j();
            int iT = nt0.g9.t(strJ);
            return iT != -1 ? strJ.substring(iT + 1).trim() : strJ;
        }
        if ((i8Var.J2() || i8Var.T2()) && (qVarU = rn0.q.u(i8Var.X1())) != null && ((i16 = qVarU.f347435i) == 53 || i16 == 57)) {
            return qVarU.f347423f;
        }
        String strK6 = AllRemindMsgUI.K6(getContext(), i8Var.V0(), i8Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextPreviewUI", "[getRemindTitle] msgId:%s type:%s title:%s", Long.valueOf(i8Var.getMsgId()), Integer.valueOf(i8Var.getType()), strK6);
        return strK6;
    }

    public final void R6(com.tencent.mm.storage.i8 i8Var) {
        if (qy1.d.g().c(new RepairerConfigMsgRemindRemake()) == 1) {
            AppCompatActivity context = getContext();
            String words = this.f186692g.toString();
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(words, "words");
            this.C = new com.tencent.mm.ui.chatting.view.h0(context, words, null);
        } else {
            this.C = new com.tencent.mm.ui.chatting.view.u(getContext(), this.f186692g.toString());
        }
        this.C.b(new tc(this, i8Var));
        this.C.show();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextPreviewUI", "performScheduleRemindMenu", null);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.vz;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        wn4.d dVarB;
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        if (eo.h.c(19)) {
            getWindow().setFlags(67109888, 67109888);
        }
        this.f186698p = findViewById(R.id.o4t);
        this.f186692g = getIntent().getCharSequenceExtra("key_chat_text");
        this.f186694i = getIntent().getIntExtra("key_msg_type", 0);
        getIntent().getIntExtra("key_quote_msg_wait_send", 0);
        long longExtra = getIntent().getLongExtra("Chat_Msg_Id", 0L);
        String stringExtra = getIntent().getStringExtra("Chat_User");
        Object objA = m45.d.a(getIntent(), "kPartialQuoteContent");
        if (objA instanceof wn4.e) {
            this.f186693h = (wn4.e) objA;
        }
        this.f186704v = sn0.g0.Ve(stringExtra, longExtra, true);
        this.f186690e = (TextView) findViewById(R.id.ghb);
        this.f186691f = (TextView) findViewById(R.id.ghc);
        View viewFindViewById = findViewById(R.id.hrp);
        this.f186699q = viewFindViewById;
        this.f186700r = viewFindViewById.findViewById(R.id.hpz);
        this.f186701s = (CustomScrollView) findViewById(R.id.gh8);
        bb bbVar = new bb(this.f186690e);
        CustomScrollView customScrollView = this.f186701s;
        bbVar.f186859b = customScrollView;
        bbVar.f186860c = customScrollView != null;
        bbVar.f186863f = new di5.a() { // from class: com.tencent.mm.ui.chatting.TextPreviewUI$$a
            @Override // di5.a
            public final Object invoke() {
                r55.t tVar = this.f186709d.f186695m;
                if (tVar == null) {
                    return null;
                }
                View view = tVar.f342664f;
                if (!(r55.u.m(view) instanceof Spannable)) {
                    return null;
                }
                tVar.f342673o = (Spannable) r55.u.m(view);
                return null;
            }
        };
        this.B = new eb(bbVar, null);
        TextView textView = this.f186691f;
        CharSequence charSequenceReplaceAll = this.f186692g;
        String strV0 = this.f186704v.V0();
        if (charSequenceReplaceAll instanceof String) {
            charSequenceReplaceAll = ((String) charSequenceReplaceAll).replaceAll(APLogFileUtil.SEPARATOR_LINE, "\n").replaceAll("\r", "\n");
        }
        String string = new SpannableString(charSequenceReplaceAll).toString();
        Bundle bundleA = com.tencent.mm.pluginsdk.ui.span.k1.a(getIntent().getBooleanExtra("is_group_chat", false), vt0.d.a(strV0));
        com.tencent.mm.plugin.wallet_core.utils.s.f170948a.a(bundleA, this.f186704v);
        bundleA.putString("geta8key_username", strV0);
        bundleA.putInt("KMsgType", this.f186704v.getType());
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = textView.getContext();
        int textSize = (int) textView.getTextSize();
        x90.r rVar = x90.x.f421566i1;
        boolean z16 = !nt0.s9.C(this.f186704v);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.s(context, string, textSize, 1, bundleA, null, 1, rVar, z16));
        this.f186692g = textView.getText();
        TextView textView2 = this.f186690e;
        com.tencent.mm.smiley.w1 w1VarGa = com.tencent.mm.smiley.w1.ga();
        getContext();
        textView2.setText(w1VarGa.sa(this.f186692g, true));
        if (this.f186693h != null && (dVarB = wn4.f.b(this.f186692g.toString(), this.f186693h)) != null) {
            eb ebVar = this.B;
            ebVar.f188508e = dVarB.f394024a;
            ebVar.f188509f = dVarB.f394025b;
            this.f186690e.post(new zc(this));
        }
        this.f186708z = nt0.w1.s();
        wy4.g gVar = wy4.h.f418166a;
        TextView textView3 = this.f186690e;
        com.tencent.mm.storage.i8 i8Var = this.f186704v;
        gVar.a(textView3, i8Var, com.tencent.mm.storage.d3.E4(i8Var.V0()) || com.tencent.mm.storage.d3.h4(i8Var.V0()), this.f186708z);
        this.f186690e.setMovementMethod(LinkMovementMethod.getInstance());
        ViewTreeObserver viewTreeObserver = this.f186690e.getViewTreeObserver();
        this.A = getIntent().getBooleanExtra("key_chat_preview_hide_toolbar", false);
        viewTreeObserver.addOnPreDrawListener(new ad(this));
        this.f186702t = AnimationUtils.loadAnimation(getContext(), R.anim.df);
        this.f186703u = AnimationUtils.loadAnimation(getContext(), R.anim.dd);
        boolean z17 = qy1.d.g().c(new RepairerConfigTextPreviewSupportQuote()) == 1 && l73.i.m(this.f186704v);
        o55.r rVar2 = new o55.r(getContext(), this.f186690e);
        this.f186696n = rVar2;
        rVar2.C = true;
        rVar2.Q = false;
        rVar2.f316751y = new bd(this, z17);
        rVar2.f316747u = new cd(this);
        rVar2.f316750x = new ed(this);
        gd gdVar = new gd(this);
        if (this.f186695m == null && !nt0.s9.z(this.f186704v) && !nt0.s9.x(this.f186704v) && !nt0.s9.w(this.f186704v)) {
            r55.m mVar = new r55.m(this.f186690e, this.f186696n, null, null, gdVar);
            mVar.f342633g = R.color.a3y;
            mVar.f342632f = R.color.j6;
            mVar.a(lk.a(getContext(), 20));
            r55.t tVar = new r55.t(mVar);
            this.f186695m = tVar;
            tVar.f342662d = new hd(this);
        }
        this.f186698p.setOnClickListener(new id(this));
        this.f186690e.setOnClickListener(new nc(this));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(nt0.s9.t(this.f186704v))) {
            View view = this.f186699q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/TextPreviewUI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/TextPreviewUI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f186700r.setOnClickListener(new oc(this));
        } else if (!nt0.s9.z(this.f186704v) && !nt0.s9.x(this.f186704v)) {
            if (!(this.f186694i == 1) && !nt0.s9.w(this.f186704v)) {
                if (!com.tencent.mm.storage.d3.F3(this.f186704v.V0())) {
                    ViewStub viewStub = (ViewStub) findViewById(R.id.p34);
                    if (viewStub != null) {
                        this.H = viewStub.inflate();
                    }
                    ToolsBar toolsBar = (ToolsBar) findViewById(R.id.of0);
                    this.G = toolsBar;
                    toolsBar.setVisibility(!this.A ? 0 : 8);
                }
                ToolsBar toolsBar2 = this.G;
                if (toolsBar2 != null) {
                    toolsBar2.a(0, new uc(this));
                    this.G.a(1, new vc(this));
                    this.G.a(2, new wc(this));
                }
            }
        }
        if ((this.f186694i == 1) && ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).Ba()) {
            View viewFindViewById2 = findViewById(R.id.tf3);
            this.I = viewFindViewById2;
            if (viewFindViewById2 != null) {
                viewFindViewById2.setElevation(0.0f);
                Button button = (Button) this.I.findViewById(R.id.tf4);
                this.I.setOutlineProvider(new yc(this));
                TextPaint paint = button.getPaint();
                paint.setFakeBoldText(true);
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                paint.setStrokeWidth(0.8f);
                button.setGravity(16);
                this.I.post(new Runnable() { // from class: com.tencent.mm.ui.chatting.TextPreviewUI$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i16 = TextPreviewUI.f186689J;
                        this.f186711d.P6();
                    }
                });
            }
            View view2 = this.I;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/TextPreviewUI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/TextPreviewUI", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.I.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.chatting.TextPreviewUI$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    int i16 = TextPreviewUI.f186689J;
                    TextPreviewUI textPreviewUI = this.f186710d;
                    textPreviewUI.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(view3);
                    Object[] array = arrayList3.toArray();
                    arrayList3.clear();
                    ie0.a.b("com/tencent/mm/ui/chatting/TextPreviewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", textPreviewUI, array);
                    textPreviewUI.setResult(100);
                    textPreviewUI.finish();
                    ie0.a.h(textPreviewUI, "com/tencent/mm/ui/chatting/TextPreviewUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
        }
        setBackBtn(new pc(this));
        this.f186701s.setOnTouchListener(new qc(this));
        this.f186701s.setOnScrollChangeListener(new rc(this));
        nt0.n8.e().a(525, this);
        ToolsBar toolsBar3 = this.G;
        if (toolsBar3 == null || toolsBar3.getVisibility() != 0) {
            setNavigationbarColor(getContext().getResources().getColor(R.color.a));
        } else {
            setNavigationbarColor(getContext().getResources().getColor(R.color.c));
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        eb ebVar = this.B;
        if (ebVar != null) {
            ebVar.f188506c.removeCallbacksAndMessages(null);
        }
        nt0.n8.e().s(525, this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        eb ebVar = this.B;
        if (ebVar != null) {
            ebVar.f188506c.removeCallbacksAndMessages(null);
        }
        ji1.h0.b();
        ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).ma(this.E);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Resources.NotFoundException {
        super.onResume();
        ji1.h0.a(true, true, true);
        r55.t tVar = this.f186695m;
        if (tVar != null) {
            if (!tVar.H) {
                tVar.m();
            }
            r55.t tVar2 = this.f186695m;
            if (!tVar2.I) {
                tVar2.k();
            }
        }
        ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).aa(this.E);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.chatting.view.l lVar;
        com.tencent.mm.ui.chatting.view.l lVar2;
        if (i16 == 0 && i17 == 0) {
            if (n1Var.getType() != 525) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextPreviewUI", "set msg remind!", null);
            AppCompatActivity context = getContext();
            int i18 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = getResources().getString(R.string.fw5);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
            if ((qy1.d.g().c(new RepairerConfigMsgRemindRemake()) == 1) && (lVar2 = this.C) != null) {
                lVar2.a(true);
                return;
            }
            String strV0 = this.f186704v.V0();
            MessageScheduleReportStruct messageScheduleReportStruct = new MessageScheduleReportStruct();
            messageScheduleReportStruct.f56289d = 1L;
            if (com.tencent.mm.storage.d3.E4(strV0)) {
                messageScheduleReportStruct.f56290e = 2L;
            } else {
                messageScheduleReportStruct.f56290e = 1L;
            }
            messageScheduleReportStruct.k();
            return;
        }
        if (n1Var.getType() == 525) {
            Object[] objArr = new Object[4];
            objArr[0] = 525;
            objArr[1] = Integer.valueOf(i17);
            objArr[2] = Integer.valueOf(i16);
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr[3] = str == null ? "" : str;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextPreviewUI", "[setMsgRemind] scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
            tw4.e1.r(getContext(), com.tencent.mm.sdk.platformtools.x8.K0(str) ? getResources().getString(R.string.hy4) : str, getContext().getResources().getString(R.string.hy5));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(795L, 4L, 1L, false);
            if ((qy1.d.g().c(new RepairerConfigMsgRemindRemake()) == 1) && (lVar = this.C) != null) {
                lVar.a(false);
                return;
            }
            String strV02 = this.f186704v.V0();
            MessageScheduleReportStruct messageScheduleReportStruct2 = new MessageScheduleReportStruct();
            messageScheduleReportStruct2.f56289d = 2L;
            if (com.tencent.mm.storage.d3.E4(strV02)) {
                messageScheduleReportStruct2.f56290e = 2L;
            } else {
                messageScheduleReportStruct2.f56290e = 1L;
            }
            messageScheduleReportStruct2.k();
        }
    }
}
