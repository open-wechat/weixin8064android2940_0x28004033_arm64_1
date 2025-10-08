package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.cover.preview.SnsCoverContainerLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class SnsHeader extends LinearLayout {
    public Boolean A;
    public final View.OnClickListener B;

    /* renamed from: d */
    public gh f157400d;

    /* renamed from: e */
    public eh f157401e;

    /* renamed from: f */
    public String f157402f;

    /* renamed from: g */
    public com.tencent.mm.plugin.sns.storage.s1 f157403g;

    /* renamed from: h */
    public long f157404h;

    /* renamed from: i */
    public Context f157405i;

    /* renamed from: m */
    public int f157406m;

    /* renamed from: n */
    public boolean f157407n;

    /* renamed from: o */
    public boolean f157408o;

    /* renamed from: p */
    public boolean f157409p;

    /* renamed from: q */
    public boolean f157410q;

    /* renamed from: r */
    public final Map f157411r;

    /* renamed from: s */
    public String f157412s;

    /* renamed from: t */
    public String f157413t;

    /* renamed from: u */
    public String f157414u;

    /* renamed from: v */
    public final Animation f157415v;

    /* renamed from: w */
    public boolean f157416w;

    /* renamed from: x */
    public com.tencent.mm.plugin.sns.ui.widget.z2 f157417x;

    /* renamed from: y */
    public ListView f157418y;

    /* renamed from: z */
    public View f157419z;

    public SnsHeader(Context context) {
        super(context);
        this.f157404h = 0L;
        this.f157407n = false;
        this.f157408o = false;
        this.f157409p = false;
        this.f157410q = true;
        this.f157411r = new HashMap();
        this.f157412s = "";
        this.f157415v = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.f157416w = false;
        this.A = Boolean.FALSE;
        this.B = new wg(this);
        h(context);
    }

    public static /* synthetic */ Context a(SnsHeader snsHeader) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        Context context = snsHeader.f157405i;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return context;
    }

    public static void b(SnsHeader snsHeader, float f16) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        snsHeader.getClass();
        SnsMethodCalculate.markStartTimeMs("onCoverOpening", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        snsHeader.f157400d.f158629c.setVisibility(0);
        snsHeader.f157400d.f158627a.setVisibility(0);
        View view = snsHeader.f157400d.f158641o;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsHeader", "onCoverOpening", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsHeader", "onCoverOpening", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (snsHeader.f157406m == 1) {
            snsHeader.f157400d.f158628b.setVisibility(8);
        } else {
            snsHeader.f157400d.f158628b.setVisibility(0);
        }
        if (snsHeader.f157409p) {
            snsHeader.f157400d.f158630d.setVisibility(0);
        }
        if (snsHeader.f157407n) {
            snsHeader.f157400d.f158638l.setVisibility(0);
        } else if (snsHeader.i()) {
            snsHeader.f157400d.f158639m.setVisibility(0);
        } else {
            snsHeader.f157400d.f158639m.setVisibility(8);
        }
        double d16 = f16;
        if (d16 <= 0.01d) {
            if (snsHeader.f157407n) {
                snsHeader.f157400d.f158638l.setVisibility(4);
            } else if (snsHeader.i()) {
                snsHeader.f157400d.f158639m.setVisibility(4);
            } else {
                snsHeader.f157400d.f158639m.setVisibility(8);
            }
        } else if (d16 >= 0.99d) {
            snsHeader.f157400d.f158629c.setVisibility(4);
            snsHeader.f157400d.f158627a.setVisibility(4);
            View view2 = snsHeader.f157400d.f158641o;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsHeader", "onCoverOpening", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsHeader", "onCoverOpening", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (snsHeader.f157406m == 1) {
                snsHeader.f157400d.f158628b.setVisibility(8);
            } else {
                snsHeader.f157400d.f158628b.setVisibility(4);
            }
            if (snsHeader.f157409p) {
                snsHeader.f157400d.f158630d.setVisibility(4);
            }
        }
        float f17 = 1.0f - f16;
        snsHeader.f157400d.f158629c.setAlpha(f17);
        snsHeader.f157400d.f158627a.setAlpha(f17);
        snsHeader.f157400d.f158628b.setAlpha(f17);
        snsHeader.f157400d.f158630d.setAlpha(f17);
        if (snsHeader.f157407n) {
            snsHeader.f157400d.f158638l.setAlpha(f16);
        } else {
            snsHeader.f157400d.f158639m.setAlpha(f16);
        }
        SnsMethodCalculate.markEndTimeMs("onCoverOpening", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.ui.widget.z2 c(SnsHeader snsHeader) {
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        com.tencent.mm.plugin.sns.ui.widget.z2 z2Var = snsHeader.f157417x;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return z2Var;
    }

    public static void d(SnsHeader snsHeader) {
        Context context;
        int i16;
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        snsHeader.getClass();
        SnsMethodCalculate.markStartTimeMs("onCoverClick", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        int previewType = snsHeader.f157400d.f158637k.getPreviewType();
        if (!jw3.a.f284448a.b()) {
            SnsMethodCalculate.markStartTimeMs("legacyClick", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            String[] strArr = snsHeader.f157407n ? new String[]{snsHeader.f157405i.getString(R.string.jgq)} : snsHeader.f157403g.field_isLike ? new String[0] : new String[]{snsHeader.f157405i.getString(R.string.jch)};
            String string = (snsHeader.f157407n || !snsHeader.f157403g.field_isLike) ? "" : snsHeader.f157405i.getString(R.string.jed);
            if (snsHeader.f157407n || !snsHeader.f157403g.field_isLike) {
                context = snsHeader.f157405i;
                i16 = R.string.sg;
            } else {
                context = snsHeader.f157405i;
                i16 = R.string.x1;
            }
            tw4.e1.e(snsHeader.getContext(), string, strArr, null, context.getString(i16), new vg(snsHeader));
            SnsMethodCalculate.markEndTimeMs("legacyClick", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        } else if (snsHeader.f157410q || previewType == 0) {
            snsHeader.g();
        } else {
            ListView listView = snsHeader.f157418y;
            if (listView != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(listView, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsHeader", "onCoverClick", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                listView.smoothScrollToPosition(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(listView, "com/tencent/mm/plugin/sns/ui/SnsHeader", "onCoverClick", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            }
            if (snsHeader.f157417x.k()) {
                snsHeader.f157417x.h();
            } else {
                com.tencent.mm.plugin.sns.ui.widget.z2 z2Var = snsHeader.f157417x;
                z2Var.getClass();
                SnsMethodCalculate.markStartTimeMs("open", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
                z2Var.f161460g = false;
                tw4.y4.a(z2Var.f161454a, -z2Var.f161456c, 0, 2, null);
                z2Var.g(false);
                z2Var.f161461h = true;
                SnsMethodCalculate.markEndTimeMs("open", "com.tencent.mm.plugin.sns.ui.widget.SnsOpenScroller");
                com.tencent.mm.plugin.sns.statistics.l0.f155111l0.h(2);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onCoverClick", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.storage.s1 e(SnsHeader snsHeader) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        com.tencent.mm.plugin.sns.storage.s1 s1Var = snsHeader.f157403g;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return s1Var;
    }

    public static /* synthetic */ eh f(SnsHeader snsHeader) {
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        eh ehVar = snsHeader.f157401e;
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return ehVar;
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("changeCover", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        if (!this.f157407n) {
            SnsMethodCalculate.markEndTimeMs("changeCover", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        eh ehVar = this.f157401e;
        if (ehVar != null) {
            SnsMethodCalculate.markStartTimeMs("onChangeCover", "com.tencent.mm.plugin.sns.ui.SnsUIAction$2");
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            SnsUIAction snsUIAction = ((pt) ehVar).f160295a;
            boolean z16 = snsUIAction.V;
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            if (z16 || SnsUIAction.d(snsUIAction).getType() == 1) {
                snsUIAction.C(2, 4);
            }
            SnsMethodCalculate.markEndTimeMs("onChangeCover", "com.tencent.mm.plugin.sns.ui.SnsUIAction$2");
        }
        SnsMethodCalculate.markEndTimeMs("selectPhoto", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        SnsMethodCalculate.markEndTimeMs("changeCover", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public View getFinderSnsRecyclerView() {
        SnsMethodCalculate.markStartTimeMs("getFinderSnsRecyclerView", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        gh ghVar = this.f157400d;
        if (ghVar != null) {
            ghVar.getClass();
        }
        SnsMethodCalculate.markEndTimeMs("getFinderSnsRecyclerView", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return null;
    }

    public int getLoadingGroupHeight() {
        LinearLayout linearLayout;
        SnsMethodCalculate.markStartTimeMs("getLoadingGroupHeight", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        gh ghVar = this.f157400d;
        int height = (ghVar == null || (linearLayout = ghVar.f158634h) == null) ? 0 : linearLayout.getHeight() + com.tencent.mm.ui.lk.a(getContext(), 32);
        SnsMethodCalculate.markEndTimeMs("getLoadingGroupHeight", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return height;
    }

    public gh getViewHeader() {
        SnsMethodCalculate.markStartTimeMs("getViewHeader", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        gh ghVar = this.f157400d;
        SnsMethodCalculate.markEndTimeMs("getViewHeader", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return ghVar;
    }

    public final void h(Context context) {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsHeader");
        this.f157405i = context;
        ((q14.f) bv4.n0.c(q14.f.class)).getClass();
        this.f157416w = s14.f.f351463b.f();
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.cs4, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R.id.nb7);
        gh ghVar = new gh(this);
        this.f157400d = ghVar;
        ghVar.f158629c = (TextView) viewInflate.findViewById(R.id.kbq);
        this.f157400d.f158627a = (ImageView) viewInflate.findViewById(R.id.a_4);
        this.f157400d.f158630d = (TextView) viewInflate.findViewById(R.id.kjp);
        this.f157400d.f158628b = (TextView) viewInflate.findViewById(R.id.mwr);
        gh ghVar2 = this.f157400d;
        ghVar2.getClass();
        this.f157400d.f158631e = (LinearLayout) viewInflate.findViewById(R.id.n88);
        this.f157400d.f158633g = (RelativeLayout) viewInflate.findViewById(R.id.n8w);
        this.f157400d.f158634h = (LinearLayout) viewInflate.findViewById(R.id.n8x);
        this.f157400d.f158635i = (ImageView) viewInflate.findViewById(R.id.n8y);
        this.f157400d.f158636j = (ViewGroup) viewInflate.findViewById(R.id.n8i);
        this.f157400d.f158637k = (SnsCoverContainerLayout) viewInflate.findViewById(R.id.n6n);
        this.f157400d.f158638l = (ViewGroup) viewInflate.findViewById(R.id.n6v);
        this.f157400d.f158641o = viewInflate.findViewById(R.id.qko);
        viewInflate.findViewById(R.id.n6v).setContentDescription(context.getString(R.string.j9i));
        viewInflate.findViewById(R.id.n6v).setOnClickListener(new yg(this));
        this.f157400d.f158637k.setCoverClickListener(new zg(this));
        this.f157400d.f158637k.setOnViewSizeChanged(new ah(this));
        this.f157400d.f158639m = (ViewGroup) viewInflate.findViewById(R.id.n7o);
        this.f157400d.f158640n = (WeImageView) viewInflate.findViewById(R.id.n7n);
        this.f157400d.f158639m.setOnClickListener(new bh(this));
        Animation animation = this.f157415v;
        animation.setDuration(1000L);
        animation.setRepeatCount(-1);
        animation.setInterpolator(new LinearInterpolator());
        if (!s44.r1.f()) {
            gh ghVar3 = this.f157400d;
            ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).getClass();
            fy0.f fVar = v14.j0.f377860a;
            ghVar3.getClass();
            this.f157400d.f158632f = new SnsStoryHeaderView(context, null);
            if (this.f157416w) {
                this.f157400d.getClass();
            } else {
                frameLayout.addView(this.f157400d.f158632f);
                this.f157400d.f158632f.setSessionId(this.f157413t);
                this.f157400d.f158632f.setEnterObjectId(this.f157414u);
            }
        }
        TextView textView = this.f157400d.f158629c;
        View.OnClickListener onClickListener = this.B;
        textView.setOnClickListener(onClickListener);
        this.f157400d.f158627a.setOnClickListener(onClickListener);
        if (((Activity) context).getIntent().getBooleanExtra("sns_timeline_NeedShowChangeAlbumDialog", false)) {
            postDelayed(new ch(this), 150L);
        }
        getViewTreeObserver().addOnGlobalLayoutListener(new dh(this));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public final boolean i() {
        SnsMethodCalculate.markStartTimeMs("isCoverShowLike", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        boolean z16 = (this.f157408o || this.f157410q || this.f157403g.getType() == 5 || !nt0.b2.H(this.f157402f)) ? false : true;
        SnsMethodCalculate.markEndTimeMs("isCoverShowLike", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return z16;
    }

    public boolean j(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("isFinderSnsRecyclerViewVisible", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        View finderSnsRecyclerView = getFinderSnsRecyclerView();
        boolean z16 = false;
        if (finderSnsRecyclerView == null) {
            SnsMethodCalculate.markEndTimeMs("isFinderSnsRecyclerViewVisible", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            return false;
        }
        if (!(finderSnsRecyclerView.getVisibility() == 0)) {
            SnsMethodCalculate.markEndTimeMs("isFinderSnsRecyclerViewVisible", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            return false;
        }
        Rect rect = new Rect();
        int i16 = view.getGlobalVisibleRect(rect) ? rect.bottom : 0;
        boolean globalVisibleRect = finderSnsRecyclerView.getGlobalVisibleRect(new Rect());
        int dimension = (int) (r4.bottom - this.f157405i.getResources().getDimension(R.dimen.cn));
        if (globalVisibleRect && dimension > i16) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("isFinderSnsRecyclerViewVisible", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return z16;
    }

    public void k() {
        SnsMethodCalculate.markStartTimeMs("refreshAvatar", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        gh ghVar = this.f157400d;
        if (ghVar == null || ghVar.f158627a == null) {
            SnsMethodCalculate.markEndTimeMs("refreshAvatar", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            return;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).da(this.f157400d.f158627a, this.f157402f, fz3.d.f234378a.i());
        SnsMethodCalculate.markEndTimeMs("refreshAvatar", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:106|(1:108)(2:109|(1:111)(1:112))|113|(1:118)(1:117)|119|(1:121)(6:122|(0)(2:124|(1:126)(2:127|(1:129)))|141|131|153|135)|130|141|131|153|135|104) */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0191, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0192, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsHeader", "addView error:%s", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l() {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsHeader.l():boolean");
    }

    public void m(String str, String str2, String str3, String str4) {
        SnsMethodCalculate.markStartTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        if (str == null || str2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsHeader", "userName or selfName is null ", null);
            SnsMethodCalculate.markEndTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            return;
        }
        this.f157402f = str.trim();
        this.f157407n = str2.equals(str);
        this.f157400d.f158637k.setPreview(this.A.booleanValue());
        this.f157400d.f158637k.c(this.f157407n, str);
        k();
        if (str.length() > 0) {
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
            String strV0 = (d3VarN == null || com.tencent.mm.sdk.platformtools.x8.K0(d3VarN.l2())) ? pw3.x0.v0(str3) : d3VarN.l2();
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = this.f157405i;
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strV0);
            ja0.k0 k0Var = (ja0.k0) bv4.n0.c(ja0.k0.class);
            this.f157400d.f158629c.setText(((ia0.f1) k0Var).da(this.f157400d.f158629c, str, spannableStringI, s44.c.SNS_TIMELINE_NICK, (int) (r2.getTextSize() * 1.15d)));
            TextView textView = this.f157400d.f158628b;
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = this.f157405i;
            float textSize = this.f157400d.f158628b.getTextSize();
            ((w90.e) xVar2).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context2, str4, textSize));
            boolean zD4 = com.tencent.mm.storage.d3.d4(str);
            this.f157409p = zD4;
            if (zD4) {
                this.f157400d.f158630d.setVisibility(0);
                this.f157400d.f158630d.setText(vx0.g.a(d3VarN));
            } else {
                this.f157400d.f158630d.setVisibility(8);
            }
            this.f157408o = false;
            com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = com.tencent.mm.plugin.sns.model.l4.hc().R0(str);
            if (this.f157409p && (com.tencent.mm.sdk.platformtools.x8.K0(y1VarR0.field_bgUrl) || com.tencent.mm.sdk.platformtools.x8.K0(y1VarR0.field_imBGmd5sum) || com.tencent.mm.sdk.platformtools.x8.K0(y1VarR0.field_imBGfileid))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsHeader", "openim bg error, do not show like btn", null);
                this.f157408o = true;
            }
        }
        gh ghVar = this.f157400d;
        ghVar.f158627a.setContentDescription(this.f157405i.getString(R.string.j9d, ghVar.f158629c.getText()));
        SnsMethodCalculate.markEndTimeMs("setUserName", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public final void n() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("updateLikeInfo", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsHeader", "updateLikeInfo: ", null);
        com.tencent.mm.plugin.sns.storage.s1 s1Var = this.f157403g;
        if (s1Var == null || !s1Var.field_isLike) {
            this.f157400d.f158640n.setImageResource(R.raw.icons_outlined_like);
            this.f157400d.f158640n.setIconColor(this.f157405i.getResources().getColor(R.color.an));
        } else {
            this.f157400d.f158640n.setImageResource(R.raw.icons_filled_like);
            this.f157400d.f158640n.setIconColor(this.f157405i.getResources().getColor(R.color.ac));
        }
        SnsMethodCalculate.markEndTimeMs("updateLikeInfo", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        if (!this.f157400d.f158637k.getStatus().f274829a) {
            this.f157400d.f158637k.b();
            SnsMethodCalculate.markStartTimeMs("onCoverPreClose", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            View view = this.f157419z;
            if (view != null) {
                view.animate().translationY(0.0f).start();
            }
            SnsMethodCalculate.markEndTimeMs("onCoverPreClose", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            this.f157400d.f158637k.a();
        }
        boolean zOnKeyDown = super.onKeyDown(i16, keyEvent);
        SnsMethodCalculate.markEndTimeMs("onKeyDown", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        return zOnKeyDown;
    }

    public void setActionBarView(View view) {
        SnsMethodCalculate.markStartTimeMs("setActionBarView", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        this.f157419z = view;
        SnsMethodCalculate.markEndTimeMs("setActionBarView", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public void setAvatarOnClickListener(View.OnClickListener onClickListener) {
        ImageView imageView;
        SnsMethodCalculate.markStartTimeMs("setAvatarOnClickListener", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        gh ghVar = this.f157400d;
        if (ghVar != null && (imageView = ghVar.f158627a) != null) {
            imageView.setOnClickListener(onClickListener);
        }
        SnsMethodCalculate.markEndTimeMs("setAvatarOnClickListener", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public void setBackClickListener(eh ehVar) {
        SnsMethodCalculate.markStartTimeMs("setBackClickListener", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        this.f157401e = ehVar;
        SnsMethodCalculate.markEndTimeMs("setBackClickListener", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public void setEnterObjectId(String str) {
        SnsStoryHeaderView snsStoryHeaderView;
        SnsMethodCalculate.markStartTimeMs("setEnterObjectId", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        this.f157414u = str;
        gh ghVar = this.f157400d;
        if (ghVar != null && (snsStoryHeaderView = ghVar.f158632f) != null && !this.f157416w) {
            snsStoryHeaderView.setEnterObjectId(str);
        }
        SnsMethodCalculate.markEndTimeMs("setEnterObjectId", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public void setHeadBgListener(fh fhVar) {
        SnsMethodCalculate.markStartTimeMs("setHeadBgListener", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        SnsMethodCalculate.markEndTimeMs("setHeadBgListener", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public void setIsCoverPreview(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsCoverPreview", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        this.A = Boolean.valueOf(z16);
        this.f157400d.f158637k.setPreview(z16);
        SnsMethodCalculate.markEndTimeMs("setIsCoverPreview", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public void setSessionId(String str) {
        SnsStoryHeaderView snsStoryHeaderView;
        SnsMethodCalculate.markStartTimeMs("setSessionId", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        this.f157413t = str;
        gh ghVar = this.f157400d;
        if (ghVar != null && (snsStoryHeaderView = ghVar.f158632f) != null && !this.f157416w) {
            snsStoryHeaderView.setSessionId(str);
        }
        SnsMethodCalculate.markEndTimeMs("setSessionId", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public void setStoryAction(o04.c cVar) {
        SnsStoryHeaderView snsStoryHeaderView;
        SnsMethodCalculate.markStartTimeMs("setStoryAction", "com.tencent.mm.plugin.sns.ui.SnsHeader");
        gh ghVar = this.f157400d;
        if (ghVar != null && (snsStoryHeaderView = ghVar.f158632f) != null && !this.f157416w) {
            snsStoryHeaderView.setStoryAction(cVar);
        }
        SnsMethodCalculate.markEndTimeMs("setStoryAction", "com.tencent.mm.plugin.sns.ui.SnsHeader");
    }

    public SnsHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f157404h = 0L;
        this.f157407n = false;
        this.f157408o = false;
        this.f157409p = false;
        this.f157410q = true;
        this.f157411r = new HashMap();
        this.f157412s = "";
        this.f157415v = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        this.f157416w = false;
        this.A = Boolean.FALSE;
        this.B = new wg(this);
        h(context);
    }
}
