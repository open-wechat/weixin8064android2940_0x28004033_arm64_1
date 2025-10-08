package s65;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.PhotoEditText;
import com.tencent.mm.view.TextModeSelectView;
import com.tencent.mm.view.footer.SelectColorBar;
import java.util.ArrayList;
import java.util.Collections;
import vj.n9;
import vj.x9;
import vj.y9;

/* loaded from: classes13.dex */
public abstract class h extends vj.s implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: e */
    public n9 f352460e;

    /* renamed from: f */
    public v65.f f352461f;

    /* renamed from: g */
    public vj.k6[] f352462g;

    /* renamed from: h */
    public View f352463h;

    /* renamed from: i */
    public x65.c f352464i;

    /* renamed from: m */
    public View f352465m;

    /* renamed from: n */
    public View f352466n;

    /* renamed from: o */
    public View f352467o;

    /* renamed from: p */
    public ChatFooterPanel f352468p;

    /* renamed from: q */
    public qq4.q f352469q;

    /* renamed from: r */
    public Button f352470r;

    /* renamed from: s */
    public Button f352471s;

    /* renamed from: t */
    public PhotoEditText f352472t;

    /* renamed from: u */
    public TextModeSelectView f352473u;

    /* renamed from: v */
    public boolean f352474v;

    /* renamed from: w */
    public boolean f352475w;

    public h(Context context) {
        super(context);
        this.f352474v = true;
        this.f352475w = true;
    }

    public abstract v65.f a();

    public abstract x65.c b();

    public void c(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseDrawingView", "[hideSimleyPanel] isHide:%s", Boolean.valueOf(z16));
        ChatFooterPanel chatFooterPanel = this.f352468p;
        if (chatFooterPanel == null) {
            return;
        }
        if (chatFooterPanel.getVisibility() == 0 && z16) {
            this.f352468p.setVisibility(8);
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.dd);
            animationLoadAnimation.setAnimationListener(new i(this));
            this.f352468p.startAnimation(animationLoadAnimation);
            return;
        }
        if (this.f352468p.getVisibility() != 8 || z16) {
            return;
        }
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.df);
        animationLoadAnimation2.setAnimationListener(new j(this));
        this.f352468p.startAnimation(animationLoadAnimation2);
    }

    public void d() throws Throwable {
        ((qq4.n) getPresenter()).l(getConfig());
        removeAllViews();
        addView(getBaseBoardView(), new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) getResources().getDimension(R.dimen.x6));
        layoutParams.gravity = 80;
        addView(getFooterBg(), layoutParams);
        addView(getBaseFooterView(), layoutParams);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        View textEditView = getTextEditView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(textEditView, arrayList.toArray(), "com/tencent/mm/view/BaseDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textEditView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textEditView, "com/tencent/mm/view/BaseDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(getTextEditView(), layoutParams2);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) getRubbishView().getLayoutParams();
        layoutParams3.gravity = 81;
        int iC = layoutParams3.bottomMargin + nk.c(getContext());
        layoutParams3.bottomMargin = iC;
        layoutParams3.bottomMargin = iC + is4.a.b(getContext(), 32);
        View rubbishView = getRubbishView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(rubbishView, arrayList2.toArray(), "com/tencent/mm/view/BaseDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rubbishView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(rubbishView, "com/tencent/mm/view/BaseDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(getRubbishView(), layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, y9.a(getContext()));
        layoutParams4.gravity = 80;
        layoutParams4.bottomMargin += nk.c(getContext());
        addView(getChatFooterPanel(), layoutParams4);
        new FrameLayout.LayoutParams(-1, (int) getResources().getDimension(R.dimen.ax)).gravity = 48;
        if (this.f352460e.f383234c) {
            addView(getActionBar());
        } else {
            getBaseFooterView().setVisibility(8);
        }
    }

    public View getActionBar() {
        if (this.f352465m == null) {
            this.f352465m = LayoutInflater.from(getContext()).inflate(R.layout.c9q, (ViewGroup) null);
            this.f352465m.setPadding(0, oj.u(getContext(), false) ? oj.p(getContext()) + 0 : 0, 0, 0);
            Button button = (Button) this.f352465m.findViewById(R.id.d6w);
            this.f352470r = button;
            button.setOnClickListener(new l(this));
            Button button2 = (Button) this.f352465m.findViewById(R.id.d6s);
            this.f352471s = button2;
            button2.setOnClickListener(new m(this));
        }
        return this.f352465m;
    }

    public <T extends v65.f> T getBaseBoardView() {
        if (this.f352461f == null) {
            this.f352461f = a();
        }
        return (T) this.f352461f;
    }

    public <T extends x65.c> T getBaseFooterView() {
        if (this.f352464i == null) {
            this.f352464i = b();
        }
        return (T) this.f352464i;
    }

    public TextModeSelectView getBgSwitch() {
        return this.f352473u;
    }

    public ChatFooterPanel getChatFooterPanel() throws Exception {
        if (this.f352468p == null) {
            try {
                SmileyPanel smileyPanelB = y9.b(getContext());
                this.f352468p = smileyPanelB;
                int i16 = ChatFooterPanel.f179466e;
                smileyPanelB.setEntranceScene(3);
                this.f352468p.setSearchSource(6);
                this.f352468p.setShowSmiley(false);
                this.f352468p.setShowClose(true);
                this.f352468p.setVisibility(8);
                this.f352468p.i();
                x9 x9VarD = y9.d();
                x9VarD.f383329a = new o(this);
                this.f352468p.setCallback(x9VarD);
            } catch (Exception e16) {
                Object[] objArr = new Object[2];
                objArr[0] = e16.getMessage();
                objArr[1] = Boolean.valueOf(getContext() == null);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseDrawingView", "exception:%s,getContext() is null?", objArr);
                throw e16;
            }
        }
        return this.f352468p;
    }

    public n9 getConfig() {
        return this.f352460e;
    }

    public abstract vj.k6[] getFeatures();

    public View getFooterBg() {
        if (this.f352463h == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bb7, (ViewGroup) null);
            this.f352463h = viewInflate;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/view/BaseDrawingView", "getFooterBg", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/view/BaseDrawingView", "getFooterBg", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return this.f352463h;
    }

    public qq4.q getPresenter() {
        if (this.f352469q == null) {
            qq4.n nVar = new qq4.n();
            this.f352469q = nVar;
            nVar.f339129a = this;
        }
        return this.f352469q;
    }

    public View getRubbishView() {
        if (this.f352466n == null) {
            this.f352467o = LayoutInflater.from(getContext()).inflate(R.layout.chf, (ViewGroup) this, false);
        }
        return this.f352467o;
    }

    public View getTextEditView() {
        if (this.f352466n == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a57, (ViewGroup) null);
            this.f352466n = viewInflate;
            PhotoEditText photoEditText = (PhotoEditText) viewInflate.findViewById(R.id.o4a);
            this.f352472t = photoEditText;
            int dimension = (int) photoEditText.getResources().getDimension(R.dimen.ua);
            int dimension2 = (int) this.f352472t.getResources().getDimension(R.dimen.sk);
            if (oj.u(getContext(), false)) {
                dimension2 += oj.p(getContext());
            }
            this.f352472t.setPadding(dimension, dimension2, dimension, 0);
            final SelectColorBar selectColorBar = (SelectColorBar) this.f352466n.findViewById(R.id.mii);
            TextModeSelectView textModeSelectView = (TextModeSelectView) this.f352466n.findViewById(R.id.agw);
            this.f352473u = textModeSelectView;
            textModeSelectView.setTag(-707825);
            this.f352473u.setModeChangeListener(new y5() { // from class: s65.h$$a
                @Override // s65.y5
                public final void a(int i16) {
                    h hVar = this.f352476a;
                    SelectColorBar selectColorBar2 = selectColorBar;
                    if (i16 == 3) {
                        selectColorBar2.setSelectColor(((Integer) hVar.f352473u.getTag()).intValue());
                        hVar.f352472t.setTextBackground(((Integer) hVar.f352473u.getTag()).intValue());
                    } else {
                        hVar.f352473u.setTag(Integer.valueOf(selectColorBar2.getCurColor()));
                        hVar.f352472t.setTextBackground(0);
                    }
                    hVar.f352472t.setEnableStoke(i16 == 2);
                }
            });
            this.f352472t.setTextColor(-1);
            selectColorBar.setSelectColor(-1);
            selectColorBar.setSelectColorListener(new n(this));
        }
        return this.f352466n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new p(this));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (getTextEditView().getVisibility() == 0) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f352472t.postDelayed(new k(this), 160L);
        }
    }

    @Override // vj.s
    public void setActionBarCallback(vj.m6 m6Var) {
        ((qq4.n) getPresenter()).f339133e = m6Var;
    }

    @Override // vj.s
    public void setActionBarVisible(boolean z16) {
        if (this.f352475w == z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseDrawingView", "[setActionBarVisible] isShowActionBar == isShow", null);
            return;
        }
        this.f352475w = z16;
        if (z16) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.k);
            animationLoadAnimation.setAnimationListener(new q(this));
            getActionBar().startAnimation(animationLoadAnimation);
        } else {
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.l);
            animationLoadAnimation2.setAnimationListener(new r(this));
            getActionBar().startAnimation(animationLoadAnimation2);
        }
    }

    @Override // vj.s
    public void setAutoShowFooterAndBar(boolean z16) {
        ((qq4.n) getPresenter()).f339135g = z16;
    }

    public void setFooterBgVisible(boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseDrawingView", "setFooterBgVisible: isShow=%b", Boolean.valueOf(z16));
        if (z16) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.k);
            animationLoadAnimation.setAnimationListener(new s(this));
            getActionBar().startAnimation(animationLoadAnimation);
        } else {
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.l);
            animationLoadAnimation2.setAnimationListener(new t(this));
            getActionBar().startAnimation(animationLoadAnimation2);
        }
    }

    @Override // vj.s
    public void setFooterVisible(boolean z16) {
        boolean z17 = getConfig().f383234c;
        if (this.f352474v == z16 || !getConfig().f383234c) {
            return;
        }
        getBaseFooterView().setFooterVisible(z16);
        setFooterBgVisible(z16);
        this.f352474v = z16;
    }

    public void setup(n9 n9Var) throws Throwable {
        this.f352460e = n9Var;
        d();
        this.f352461f.i();
    }
}
