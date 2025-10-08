package com.tencent.mm.pluginsdk.ui.chat;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.os.Message;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyChatRoomStatusChangeEvent;
import com.tencent.mm.autogen.events.OPPOFloatWindowModeChangedEvent;
import com.tencent.mm.autogen.mmdata.rpt.AndroidChatInputStruct;
import com.tencent.mm.autogen.mmdata.rpt.ChatRoomToolPanelOperateLogStruct;
import com.tencent.mm.feature.emoji.qa;
import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;
import com.tencent.mm.plugin.transvoice.ui.LanguageChoiceLayout;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoice2TxtLLM;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInputSwipeUp;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.transvoice.ui.RingView;
import com.tencent.mm.transvoice.ui.SoundWaveView;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.blur.BlurView;
import com.tencent.mm.ui.chatting.component.ga;
import com.tencent.mm.ui.chatting.component.ia;
import com.tencent.mm.ui.chatting.component.kk;
import com.tencent.mm.ui.chatting.component.li;
import com.tencent.mm.ui.chatting.component.pj;
import com.tencent.mm.ui.chatting.viewitems.ss;
import com.tencent.mm.ui.chatting.viewitems.vd;
import com.tencent.mm.ui.chatting.viewitems.wd;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.textview.CircleTextView;
import com.tencent.mm.view.MaxHeightScrollView;
import dl.jl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import nt0.kc;
import vj.y9;
import wq4.be3;
import wq4.ut4;

/* loaded from: classes7.dex */
public class ChatFooter extends FrameLayout implements t7, com.tencent.mm.ui.tools.w3, ai4.a {

    /* renamed from: y5 */
    public static ai4.l f179661y5;
    public com.tencent.mm.ui.widget.dialog.g0 A;
    public TextView A1;
    public boolean A2;
    public View A3;
    public final ValueAnimator A4;
    public int B;
    public View B1;
    public MMFragment B2;
    public View B3;
    public final ValueAnimator B4;
    public RelativeLayout C;
    public View C1;
    public Activity C2;
    public ViewGroup C3;
    public final ValueAnimator C4;
    public LinearLayout D;
    public View D1;
    public j4 D2;
    public EditText D3;
    public final int[] D4;
    public View E;
    public View E1;
    public boolean E2;
    public SoundWaveView E3;
    public final int E4;
    public View F;
    public InputMethodManager F1;
    public Activity F2;
    public ImageView F3;
    public final int F4;
    public TextView G;
    public int G1;
    public Future G2;
    public TextView G3;
    public final int G4;
    public ImageView H;
    public boolean H1;
    public Future H2;
    public View H3;
    public final int H4;
    public ImageView I;
    public boolean I1;
    public final Animation[] I2;
    public View I3;
    public final int I4;

    /* renamed from: J */
    public FrameLayout f179663J;
    public boolean J1;
    public final Animation[] J2;
    public View J3;
    public final float J4;
    public FrameLayout K;
    public boolean K1;
    public boolean K2;
    public TextView K3;
    public int K4;
    public View L;
    public boolean L1;
    public final n4 L2;
    public LanguageChoiceLayout L3;
    public int L4;
    public a8 M;
    public boolean M1;
    public final n4 M2;
    public TextView M3;
    public int M4;
    public r7 N;
    public boolean N1;
    public String N2;
    public ViewGroup N3;
    public int N4;
    public int O1;
    public String O2;
    public ViewGroup O3;
    public int O4;
    public ix2.f1 P;
    public int P1;
    public boolean P2;
    public ViewGroup P3;
    public int P4;
    public v4 Q;
    public ChattingScrollLayout Q1;
    public boolean Q2;
    public View Q3;
    public int Q4;
    public p4 R;
    public boolean R1;
    public final Runnable R2;
    public View R3;
    public int R4;
    public o4 S;
    public com.tencent.mm.ui.tools.z3 S1;
    public final boolean S2;
    public View S3;
    public boolean S4;
    public final i4 T;
    public int T1;
    public ViewGroup T2;
    public View T3;
    public final int T4;
    public boolean U;
    public int U1;
    public View U2;
    public TextView U3;
    public final int U4;
    public boolean V;
    public boolean V1;
    public BlurView V2;
    public ViewGroup V3;
    public final int V4;
    public boolean W;
    public boolean W1;
    public View W2;
    public FrameLayout.LayoutParams W3;
    public final int W4;
    public boolean X1;
    public View X2;
    public RelativeLayout.LayoutParams X3;
    public final com.tencent.mm.sdk.platformtools.q3 X4;
    public boolean Y1;
    public ImageView Y2;
    public View Y3;
    public boolean Y4;
    public boolean Z1;
    public ImageView Z2;
    public View Z3;
    public int Z4;

    /* renamed from: a2 */
    public int f179664a2;

    /* renamed from: a3 */
    public View f179665a3;

    /* renamed from: a4 */
    public RingView f179666a4;

    /* renamed from: a5 */
    public boolean f179667a5;

    /* renamed from: b2 */
    public boolean f179668b2;

    /* renamed from: b3 */
    public TextView f179669b3;

    /* renamed from: b4 */
    public RingView f179670b4;

    /* renamed from: b5 */
    public int f179671b5;

    /* renamed from: c2 */
    public int f179672c2;

    /* renamed from: c3 */
    public ImageView f179673c3;

    /* renamed from: c4 */
    public View f179674c4;

    /* renamed from: c5 */
    public int f179675c5;

    /* renamed from: d */
    public String f179676d;

    /* renamed from: d2 */
    public int f179677d2;

    /* renamed from: d3 */
    public View f179678d3;

    /* renamed from: d4 */
    public CircleTextView f179679d4;

    /* renamed from: d5 */
    public final int f179680d5;

    /* renamed from: e */
    public View f179681e;

    /* renamed from: e2 */
    public int f179682e2;

    /* renamed from: e3 */
    public View f179683e3;

    /* renamed from: e4 */
    public CircleTextView f179684e4;

    /* renamed from: e5 */
    public final int f179685e5;

    /* renamed from: f */
    public ChatFooterPanel f179686f;

    /* renamed from: f2 */
    public int f179687f2;

    /* renamed from: f3 */
    public WeImageView f179688f3;

    /* renamed from: f4 */
    public CircleTextView f179689f4;

    /* renamed from: f5 */
    public final Runnable f179690f5;

    /* renamed from: g */
    public t9 f179691g;

    /* renamed from: g2 */
    public int f179692g2;

    /* renamed from: g3 */
    public TextView f179693g3;

    /* renamed from: g4 */
    public CircleTextView f179694g4;

    /* renamed from: g5 */
    public final int f179695g5;

    /* renamed from: h */
    public AppPanel f179696h;

    /* renamed from: h2 */
    public boolean f179697h2;

    /* renamed from: h3 */
    public View f179698h3;

    /* renamed from: h4 */
    public View f179699h4;

    /* renamed from: h5 */
    public final int f179700h5;

    /* renamed from: i */
    public com.tencent.mm.pluginsdk.ui.n1 f179701i;

    /* renamed from: i2 */
    public n7 f179702i2;

    /* renamed from: i3 */
    public WeImageView f179703i3;

    /* renamed from: i4 */
    public View f179704i4;

    /* renamed from: i5 */
    public m4 f179705i5;

    /* renamed from: j2 */
    public h8 f179706j2;

    /* renamed from: j3 */
    public TextView f179707j3;

    /* renamed from: j4 */
    public View f179708j4;

    /* renamed from: j5 */
    public m4 f179709j5;

    /* renamed from: k2 */
    public String f179710k2;

    /* renamed from: k3 */
    public View f179711k3;

    /* renamed from: k4 */
    public TextView f179712k4;

    /* renamed from: k5 */
    public final Map f179713k5;

    /* renamed from: l1 */
    public ImageView f179714l1;

    /* renamed from: l2 */
    public String f179715l2;

    /* renamed from: l3 */
    public BlurView f179716l3;

    /* renamed from: l4 */
    public View f179717l4;

    /* renamed from: l5 */
    public final Map f179718l5;

    /* renamed from: m */
    public d55.g f179719m;

    /* renamed from: m2 */
    public final IListener f179720m2;

    /* renamed from: m3 */
    public ia4.l0 f179721m3;

    /* renamed from: m4 */
    public int f179722m4;

    /* renamed from: m5 */
    public final Map f179723m5;

    /* renamed from: n */
    public Button f179724n;

    /* renamed from: n2 */
    public ia f179725n2;

    /* renamed from: n3 */
    public com.tencent.mm.plugin.transvoice.model.a f179726n3;

    /* renamed from: n4 */
    public boolean f179727n4;

    /* renamed from: n5 */
    public String f179728n5;

    /* renamed from: o */
    public TextView f179729o;

    /* renamed from: o2 */
    public final ga f179730o2;

    /* renamed from: o3 */
    public gw0.z f179731o3;

    /* renamed from: o4 */
    public boolean f179732o4;

    /* renamed from: o5 */
    public String f179733o5;

    /* renamed from: p */
    public Button f179734p;

    /* renamed from: p0 */
    public boolean f179735p0;

    /* renamed from: p1 */
    public ImageView f179736p1;

    /* renamed from: p2 */
    public hx4.t f179737p2;

    /* renamed from: p3 */
    public tw4.d5 f179738p3;

    /* renamed from: p4 */
    public u5 f179739p4;

    /* renamed from: p5 */
    public boolean f179740p5;

    /* renamed from: q */
    public WeImageButton f179741q;

    /* renamed from: q1 */
    public ViewGroup f179742q1;

    /* renamed from: q2 */
    public pj f179743q2;

    /* renamed from: q3 */
    public final com.tencent.mm.plugin.transvoice.model.g f179744q3;

    /* renamed from: q4 */
    public final com.tencent.mm.pluginsdk.ui.k0 f179745q4;

    /* renamed from: q5 */
    public com.tencent.mm.plugin.transvoice.model.e f179746q5;

    /* renamed from: r */
    public ViewGroup f179747r;

    /* renamed from: r1 */
    public ViewGroup f179748r1;

    /* renamed from: r2 */
    public final hx4.b2 f179749r2;

    /* renamed from: r3 */
    public long f179750r3;

    /* renamed from: r4 */
    public final v f179751r4;

    /* renamed from: r5 */
    public final jw0.d f179752r5;

    /* renamed from: s */
    public View f179753s;

    /* renamed from: s1 */
    public boolean f179754s1;

    /* renamed from: s2 */
    public final ix2.d1 f179755s2;

    /* renamed from: s3 */
    public s4 f179756s3;

    /* renamed from: s4 */
    public final j4 f179757s4;

    /* renamed from: s5 */
    public final List f179758s5;

    /* renamed from: t */
    public View f179759t;

    /* renamed from: t1 */
    public boolean f179760t1;

    /* renamed from: t2 */
    public final AndroidChatInputStruct f179761t2;

    /* renamed from: t3 */
    public t4 f179762t3;

    /* renamed from: t4 */
    public final com.tencent.mm.sdk.platformtools.q3 f179763t4;

    /* renamed from: t5 */
    public com.tencent.mm.sdk.platformtools.e4 f179764t5;

    /* renamed from: u */
    public ChatFooterBottom f179765u;

    /* renamed from: u1 */
    public final List f179766u1;

    /* renamed from: u2 */
    public k4 f179767u2;

    /* renamed from: u3 */
    public boolean f179768u3;

    /* renamed from: u4 */
    public r4 f179769u4;

    /* renamed from: u5 */
    public com.tencent.mm.sdk.platformtools.q3 f179770u5;

    /* renamed from: v */
    public TextView f179771v;

    /* renamed from: v1 */
    public final o50.e f179772v1;

    /* renamed from: v2 */
    public l4 f179773v2;

    /* renamed from: v3 */
    public boolean f179774v3;

    /* renamed from: v4 */
    public int f179775v4;

    /* renamed from: v5 */
    public boolean f179776v5;

    /* renamed from: w */
    public ImageButton f179777w;

    /* renamed from: w1 */
    public tw4.d5 f179778w1;

    /* renamed from: w2 */
    public final com.tencent.mm.sdk.platformtools.q3 f179779w2;

    /* renamed from: w3 */
    public boolean f179780w3;

    /* renamed from: w4 */
    public int f179781w4;

    /* renamed from: w5 */
    public int f179782w5;

    /* renamed from: x */
    public ImageView f179783x;

    /* renamed from: x0 */
    public boolean f179784x0;

    /* renamed from: x1 */
    public ViewGroup f179785x1;

    /* renamed from: x2 */
    public String f179786x2;

    /* renamed from: x3 */
    public boolean f179787x3;

    /* renamed from: x4 */
    public final TextWatcher f179788x4;

    /* renamed from: x5 */
    public final IListener f179789x5;

    /* renamed from: y */
    public WeImageButton f179790y;

    /* renamed from: y0 */
    public String f179791y0;

    /* renamed from: y1 */
    public View f179792y1;

    /* renamed from: y2 */
    public final s53.z f179793y2;

    /* renamed from: y3 */
    public float f179794y3;

    /* renamed from: y4 */
    public final ValueAnimator f179795y4;

    /* renamed from: z */
    public MaxHeightScrollView f179796z;

    /* renamed from: z1 */
    public ImageView f179797z1;

    /* renamed from: z2 */
    public boolean f179798z2;

    /* renamed from: z3 */
    public tw4.d5 f179799z3;

    /* renamed from: z4 */
    public final ValueAnimator f179800z4;

    /* renamed from: z5 */
    public static final int[] f179662z5 = {0, 15, 30, 45, 60, 75, 90, 95, 100};
    public static final int[] A5 = {R.raw.amp1, R.raw.amp2, R.raw.amp3, R.raw.amp4, R.raw.amp5, R.raw.amp6, R.raw.amp7, R.raw.amp8};
    public static final String B5 = com.tencent.mm.sdk.platformtools.a3.f181961b + "chat_footer_sp";

    /* renamed from: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$1 */
    public class AnonymousClass1 extends IListener<OPPOFloatWindowModeChangedEvent> {
        public AnonymousClass1(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -553854139;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            OPPOFloatWindowModeChangedEvent oPPOFloatWindowModeChangedEvent = (OPPOFloatWindowModeChangedEvent) iEvent;
            ChatFooter chatFooter = ChatFooter.this;
            boolean z16 = chatFooter.X1;
            boolean z17 = oPPOFloatWindowModeChangedEvent.f51901g.f212326a;
            if (z16 == z17) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "MultiWindowModeChanged: %b", Boolean.valueOf(z17));
            chatFooter.X1 = oPPOFloatWindowModeChangedEvent.f51901g.f212326a;
            return false;
        }
    }

    /* renamed from: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$108 */
    public class AnonymousClass108 extends IListener<NotifyChatRoomStatusChangeEvent> {
        public AnonymousClass108(androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = -692279828;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            NotifyChatRoomStatusChangeEvent notifyChatRoomStatusChangeEvent = (NotifyChatRoomStatusChangeEvent) iEvent;
            if (!(notifyChatRoomStatusChangeEvent instanceof NotifyChatRoomStatusChangeEvent) || !com.tencent.mm.sdk.platformtools.x8.D0(notifyChatRoomStatusChangeEvent.f51884g.f213288a, ChatFooter.this.D2.c())) {
                return false;
            }
            com.tencent.mm.storage.h7 h7VarR = nt0.n8.b().r();
            jl jlVar = notifyChatRoomStatusChangeEvent.f51884g;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) h7VarR).n(jlVar.f213288a, true);
            if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "Get contact from db return null.(username : %s)", jlVar.f213288a);
                return false;
            }
            com.tencent.mm.sdk.platformtools.x3.h(new l0(this, notifyChatRoomStatusChangeEvent, d3VarN));
            return false;
        }
    }

    public ChatFooter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void c(ChatFooter chatFooter) {
        chatFooter.B3.setBackground(chatFooter.getGradientBg());
        chatFooter.f179727n4 = true;
        m4 m4Var = m4.MODE_VOICE;
        chatFooter.f179705i5 = m4Var;
        chatFooter.f179709j5 = m4Var;
        ((HashMap) chatFooter.f179713k5).clear();
        ((ArrayList) chatFooter.f179758s5).clear();
        chatFooter.f179740p5 = false;
        com.tencent.mm.plugin.transvoice.model.e eVar = chatFooter.f179746q5;
        if (eVar != null) {
            eVar.b(false, true);
        }
        chatFooter.f179746q5 = null;
        chatFooter.K4 = chatFooter.E4;
        chatFooter.P4 = lk.a(chatFooter.getContext(), 176);
        chatFooter.Q4 = 60;
        chatFooter.p();
        chatFooter.j0();
        chatFooter.k0();
        chatFooter.O3.setVisibility(8);
        chatFooter.P3.setVisibility(8);
        View view = chatFooter.T3;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txtEdit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txtEdit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.U3.setVisibility(8);
        chatFooter.W3.topMargin = chatFooter.getResources().getDimensionPixelSize(R.dimen.c3);
        chatFooter.V3.setLayoutParams(chatFooter.W3);
        chatFooter.V3.setAlpha(1.0f);
        chatFooter.V3.setVisibility(0);
        View view2 = chatFooter.Y3;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txtEdit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txtEdit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = chatFooter.Z3;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txtEdit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txtEdit", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.N3.setVisibility(0);
        chatFooter.f179666a4.setAlpha(1.0f);
        chatFooter.f179666a4.setProgress(97.8f);
        chatFooter.f179666a4.setStartAngle(274.0f);
        chatFooter.f179670b4.setAlpha(1.0f);
        chatFooter.f179670b4.setProgress(4.4f);
        chatFooter.f179670b4.setStartAngle(274.4f);
        chatFooter.f179679d4.setTextAlpha(1.0f);
        chatFooter.f179684e4.setTextAlpha(1.0f);
        chatFooter.L3.a();
        chatFooter.P3.setVisibility(8);
        chatFooter.O3.setVisibility(8);
        chatFooter.D3.setText("");
        chatFooter.D3.removeTextChangedListener(chatFooter.f179788x4);
        View view4 = chatFooter.f179708j4;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.Z4 = 0;
        chatFooter.f179776v5 = false;
        chatFooter.D3.setFocusable(false);
        chatFooter.D3.setFocusableInTouchMode(false);
        View view5 = chatFooter.B3;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(0);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.L3.setVisibility(8);
        View view6 = chatFooter.A3;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "resetNewVoice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.f179764t5.d();
        chatFooter.f179770u5.removeMessages(5000);
        chatFooter.f179733o5 = null;
        ((HashMap) chatFooter.f179718l5).clear();
        chatFooter.f179728n5 = null;
        chatFooter.f179732o4 = false;
    }

    public static void d(ChatFooter chatFooter) throws Resources.NotFoundException {
        String str = (String) ((HashMap) chatFooter.f179713k5).get(Integer.valueOf(chatFooter.f179782w5));
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            String strTrim = str.trim();
            String strSubstring = strTrim.substring(strTrim.length() - 1);
            com.tencent.mm.sdk.platformtools.x8.G1(strTrim);
            if (strSubstring.equals("\u3002") || strSubstring.equals(".")) {
                strTrim = strTrim.substring(0, strTrim.length() - 1);
                chatFooter.D3.setText(strTrim);
            } else {
                chatFooter.D3.setText(strTrim);
            }
            chatFooter.S3.setEnabled(true);
            chatFooter.U3.setVisibility(0);
            chatFooter.U3.setEnabled(true);
            View view = chatFooter.T3;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "delPunctuation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "delPunctuation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            chatFooter.D3.setSelection(strTrim.length());
            return;
        }
        boolean zS = com.tencent.mm.sdk.platformtools.w4.s(chatFooter.getContext());
        com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
        if (!zS) {
            gVar.b(3);
            View view2 = chatFooter.H3;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNetworkTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNetworkTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = chatFooter.I3;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNetworkTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNetworkTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            chatFooter.S3.setEnabled(false);
            chatFooter.D3.setText("");
            chatFooter.M3.setCompoundDrawables(null, null, null, null);
            chatFooter.M3.setText(chatFooter.getContext().getResources().getString(R.string.h8t));
            chatFooter.M3.setVisibility(0);
            chatFooter.C3.setActivated(false);
            chatFooter.F3.setImageDrawable(gk.e(chatFooter.getContext(), R.raw.icons_filled_voice2txt_cursor, chatFooter.getContext().getResources().getColor(R.color.ac)));
            chatFooter.U3.setVisibility(0);
            chatFooter.U3.setEnabled(false);
            View view4 = chatFooter.T3;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNetworkTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNetworkTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            chatFooter.E3.setVisibility(8);
            chatFooter.D3.setVisibility(8);
            return;
        }
        gVar.b(3);
        View view5 = chatFooter.H3;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNoContentTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNoContentTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = chatFooter.I3;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNoContentTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNoContentTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.S3.setEnabled(false);
        chatFooter.D3.setText("");
        Drawable drawableE = gk.e(chatFooter.getContext(), R.raw.icons_filled_error, -1);
        int iA = lk.a(chatFooter.getContext(), 24);
        drawableE.setBounds(0, 0, iA, iA);
        chatFooter.M3.setCompoundDrawables(drawableE, null, null, null);
        chatFooter.M3.setText(chatFooter.getContext().getResources().getString(R.string.h8u));
        chatFooter.M3.setVisibility(0);
        chatFooter.C3.setActivated(false);
        chatFooter.F3.setImageDrawable(gk.e(chatFooter.getContext(), R.raw.icons_filled_voice2txt_cursor, chatFooter.getContext().getResources().getColor(R.color.ac)));
        chatFooter.U3.setVisibility(0);
        chatFooter.U3.setEnabled(false);
        View view7 = chatFooter.T3;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNoContentTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "showNoContentTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        chatFooter.E3.setVisibility(8);
        chatFooter.D3.setVisibility(8);
    }

    public static void e(ChatFooter chatFooter) {
        gw0.f0 f0Var;
        gw0.f0 f0Var2;
        gw0.f0 f0Var3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "updateSimplifyBtn isSupportLLM:%s", Boolean.valueOf(chatFooter.f179780w3));
        if (chatFooter.f179780w3) {
            if (!chatFooter.f179787x3) {
                View view = chatFooter.H3;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            HashMap map = (HashMap) chatFooter.f179718l5;
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0((String) map.get(Integer.valueOf(chatFooter.f179782w5)));
            Map map2 = chatFooter.f179723m5;
            com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
            if (!zK0) {
                View view2 = chatFooter.I3;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                gVar.D = 1;
                TextView textView = chatFooter.K3;
                boolean z16 = chatFooter.f179732o4;
                Integer numValueOf = Integer.valueOf(chatFooter.f179782w5);
                textView.setText((CharSequence) (z16 ? map.get(numValueOf) : ((HashMap) map2).get(numValueOf)));
                return;
            }
            com.tencent.mm.plugin.transvoice.model.e eVar = chatFooter.f179746q5;
            if (!((!eVar.f165395n || (f0Var3 = eVar.f165394m) == null) ? eVar.f165390f : f0Var3.f256507u)) {
                View view3 = chatFooter.I3;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (!chatFooter.f179787x3) {
                View view4 = chatFooter.H3;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = chatFooter.I3;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateSimplifyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            gVar.D = 1;
            if (com.tencent.mm.sdk.platformtools.x8.K0(chatFooter.f179733o5)) {
                chatFooter.f179732o4 = true;
                com.tencent.mm.plugin.transvoice.model.e eVar2 = chatFooter.f179746q5;
                String str = (!eVar2.f165395n || (f0Var2 = eVar2.f165394m) == null) ? eVar2.f165391g : f0Var2.f256508v;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    map.put(Integer.valueOf(chatFooter.f179782w5), str);
                }
                com.tencent.mm.plugin.transvoice.model.e eVar3 = chatFooter.f179746q5;
                String str2 = (!eVar3.f165395n || (f0Var = eVar3.f165394m) == null) ? eVar3.f165392h : f0Var.f256509w;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                    ((HashMap) map2).put(Integer.valueOf(chatFooter.f179782w5), str2);
                }
            }
            TextView textView2 = chatFooter.K3;
            boolean z17 = chatFooter.f179732o4;
            Integer numValueOf2 = Integer.valueOf(chatFooter.f179782w5);
            textView2.setText((CharSequence) (z17 ? map.get(numValueOf2) : ((HashMap) map2).get(numValueOf2)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:289:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x032e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean g(com.tencent.mm.pluginsdk.ui.chat.ChatFooter r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.ChatFooter.g(com.tencent.mm.pluginsdk.ui.chat.ChatFooter, java.lang.String):boolean");
    }

    private Animation getAlphaInAnim() {
        Animation[] animationArr = this.I2;
        Animation animation = animationArr[0];
        if (animation != null) {
            return animation;
        }
        synchronized (animationArr) {
            Animation[] animationArr2 = this.I2;
            Animation animation2 = animationArr2[0];
            if (animation2 != null) {
                return animation2;
            }
            try {
                try {
                    Animation animation3 = (Animation) this.G2.get(1L, TimeUnit.MILLISECONDS);
                    animationArr2[0] = animation3;
                    return animation3;
                } catch (Throwable unused) {
                    Animation[] animationArr3 = this.I2;
                    Animation animation4 = (Animation) ((m0) this.L2).call();
                    animationArr3[0] = animation4;
                    return animation4;
                }
            } catch (Throwable unused2) {
                this.G2.cancel(false);
                Animation[] animationArr32 = this.I2;
                Animation animation42 = (Animation) ((m0) this.L2).call();
                animationArr32[0] = animation42;
                return animation42;
            }
        }
    }

    private Animation getAlphaOutAnim() {
        Animation[] animationArr = this.J2;
        Animation animation = animationArr[0];
        if (animation != null) {
            return animation;
        }
        synchronized (animationArr) {
            Animation[] animationArr2 = this.J2;
            Animation animation2 = animationArr2[0];
            if (animation2 != null) {
                return animation2;
            }
            try {
                try {
                    Animation animation3 = (Animation) this.H2.get(1L, TimeUnit.MILLISECONDS);
                    animationArr2[0] = animation3;
                    return animation3;
                } catch (Throwable unused) {
                    Animation[] animationArr3 = this.J2;
                    Animation animation4 = (Animation) ((n0) this.M2).call();
                    animationArr3[0] = animation4;
                    return animation4;
                }
            } catch (Throwable unused2) {
                this.H2.cancel(false);
                Animation[] animationArr32 = this.J2;
                Animation animation42 = (Animation) ((n0) this.M2).call();
                animationArr32[0] = animation42;
                return animation42;
            }
        }
    }

    private int getDefaultLangType() {
        String strF = com.tencent.mm.sdk.platformtools.k2.f(getContext());
        if (strF.equals("zh_CN") || strF.equals("zh_HK") || strF.equals("zh_TW")) {
            return 1;
        }
        return strF.equals("en") ? 4 : 0;
    }

    private String getEditingLength() {
        d55.g gVar = this.f179719m;
        if (gVar == null || gVar.getText() == null) {
            return "edtLen: null";
        }
        return " edtLen:" + this.f179719m.getText().toString().length();
    }

    private PaintDrawable getGradientBg() {
        y2 y2Var = new y2(this);
        PaintDrawable paintDrawable = new PaintDrawable();
        paintDrawable.setShape(new RectShape());
        paintDrawable.setDither(true);
        paintDrawable.getPaint().setAntiAlias(true);
        paintDrawable.setShaderFactory(y2Var);
        return paintDrawable;
    }

    private long getImeSupportFileAbility() {
        return 7L;
    }

    private long getImeSupportIdentityAbility() {
        return 7L;
    }

    public int getInsetsBottom() {
        WindowManager windowManager;
        Insets insetsIgnoringVisibility;
        if (!eo.h.c(30) || (windowManager = (WindowManager) ((Activity) getContext()).getSystemService("window")) == null || (insetsIgnoringVisibility = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout())) == null) {
            return 0;
        }
        return insetsIgnoringVisibility.bottom;
    }

    private int getTransLangTypeByTalker() {
        boolean z16 = false;
        SharedPreferences sharedPreferences = getContext().getSharedPreferences("voice2txt_sp", 0);
        int defaultLangType = sharedPreferences.getInt(this.f179676d, 0);
        LanguageChoiceLayout languageChoiceLayout = this.L3;
        if (languageChoiceLayout == null) {
            int defaultLangType2 = getDefaultLangType();
            if (defaultLangType2 != 0) {
                sharedPreferences.edit().putInt(this.f179676d, defaultLangType2).apply();
            }
            return defaultLangType2;
        }
        Iterator it = ((ArrayList) languageChoiceLayout.f165434i.f279004d).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((ja4.b) it.next()).f279001b == defaultLangType) {
                z16 = true;
                break;
            }
        }
        if (!z16 && (defaultLangType = getDefaultLangType()) != 0) {
            sharedPreferences.edit().putInt(this.f179676d, defaultLangType).apply();
        }
        return defaultLangType;
    }

    private long getWxKeyboarAbility() {
        return ((mx2.i) bv4.n0.c(mx2.i.class)).of() ? 133143986239L : 64424509503L;
    }

    public static boolean h(ChatFooter chatFooter, String str, boolean z16) {
        Object obj;
        if (chatFooter.q0()) {
            return false;
        }
        j4 j4Var = chatFooter.D2;
        if (j4Var == null || com.tencent.mm.sdk.platformtools.x8.K0(j4Var.c())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "ifInterceptGroupSolitatireMsg username == null", null);
            return false;
        }
        try {
            String strC = chatFooter.D2.c();
            if (!((dx2.e) ((r53.g3) bv4.n0.c(r53.g3.class))).da(strC) || !z16) {
                return false;
            }
            chatFooter.P.a();
            try {
                str = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).aa(str);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "ifInterceptGroupSolitatireMsg() emojiSoftBank2Unicode %s %s", e16.getClass().getSimpleName(), e16.getMessage());
            }
            Pair pairJ = ((cx2.e) bv4.n0.c(cx2.e.class)).aa().j(str, 1, strC);
            if (((Integer) pairJ.first).intValue() <= 0 || (obj = pairJ.second) == null) {
                return false;
            }
            hx2.a aVar = (hx2.a) obj;
            String strS = nt0.w1.s();
            rj.j jVar = gx2.g.f256781a;
            gx2.g.f(strC, strS, aVar, kc.e(), true);
            hx2.a aVarA = gx2.g.A(aVar, ((cx2.e) bv4.n0.c(cx2.e.class)).fa().R0(strC, aVar.field_key, true), nt0.w1.s(), 1);
            if (aVarA == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "ifInterceptGroupSolitatireMsg storageGroupSolitatire == null", null);
                return false;
            }
            gx2.g.h(aVarA, strC);
            hx2.a aVarJ = gx2.g.J(aVar, chatFooter.P.f274920r, aVarA);
            if (aVarJ.P) {
                gx2.g.z(aVarJ);
            }
            aVarJ.field_lastActiveTime = kc.e();
            gx2.g.K(aVarJ, true, true);
            ((cx2.e) bv4.n0.c(cx2.e.class)).ga(str, strC, aVar, aVarJ, aVarA, aVarA.field_active == 0);
            v4 v4Var = chatFooter.Q;
            if (v4Var != null) {
                v4Var.h(str);
            }
            ix2.f1 f1Var = chatFooter.P;
            f1Var.f274912j = "";
            f1Var.f274920r = null;
            f1Var.f274914l = null;
            chatFooter.C0();
            return true;
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "ifInterceptGroupSolitatireMsg() Exception:%s %s", e17.getClass().getSimpleName(), e17.getMessage());
            return false;
        }
    }

    public static void i(ChatFooter chatFooter, String str) {
        chatFooter.getClass();
        ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new m1(chatFooter, str, chatFooter.f179710k2, kc.e()), "WebSearchReportLogic.TagSearchReport");
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        chatFooter.f179710k2 = es2.n.k(73);
    }

    public static boolean j(ChatFooter chatFooter) {
        j4 j4Var = chatFooter.D2;
        return j4Var == null || j4Var.a() == null || !(((hx4.r) chatFooter.D2.a().f315255c.a(hx4.r.class)).t() || ((hx4.b0) chatFooter.D2.a().f315255c.a(hx4.b0.class)).E() || ((hx4.v) chatFooter.D2.a().f315255c.a(hx4.v.class)).s() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) chatFooter.D2.a().f315255c.a(hx4.g.class))).w0());
    }

    public static boolean k(ChatFooter chatFooter, Editable editable) {
        chatFooter.getClass();
        return editable != null && editable.length() > 0 && editable.toString().trim().length() > 0;
    }

    public static boolean l(ChatFooter chatFooter, boolean z16) {
        if (!z16) {
            return chatFooter.f179719m.getTag(R.id.bpj) != null;
        }
        chatFooter.setDelaySendAnim(false);
        return false;
    }

    public static void n(ChatFooter chatFooter) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "triggerModeChange, lastMode: %s, nowMode: %s.", chatFooter.f179709j5, chatFooter.f179705i5);
        m4 m4Var = chatFooter.f179709j5;
        if (m4Var != chatFooter.f179705i5) {
            int iOrdinal = m4Var.ordinal();
            com.tencent.mm.plugin.transvoice.model.g gVar = chatFooter.f179744q3;
            if (iOrdinal == 0) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = chatFooter.f179699h4.animate();
                float f16 = chatFooter.f179695g5;
                viewPropertyAnimatorAnimate.translationY(f16).alpha(0.0f).setDuration(100L).withStartAction(new d0(chatFooter)).withEndAction(new c0(chatFooter)).start();
                chatFooter.f179704i4.animate().translationY(f16).alpha(0.0f).setDuration(100L).start();
                chatFooter.f179708j4.animate().translationY(f16).setDuration(100L).start();
                chatFooter.f179712k4.animate().translationY(f16).setDuration(100L).start();
                gVar.A += System.currentTimeMillis() - chatFooter.f179750r3;
                chatFooter.f179750r3 = System.currentTimeMillis();
            } else if (iOrdinal == 1) {
                chatFooter.j0();
                gVar.C += System.currentTimeMillis() - chatFooter.f179750r3;
                chatFooter.f179750r3 = System.currentTimeMillis();
            } else if (iOrdinal == 2) {
                chatFooter.k0();
                gVar.B += System.currentTimeMillis() - chatFooter.f179750r3;
                chatFooter.f179750r3 = System.currentTimeMillis();
            }
            int iOrdinal2 = chatFooter.f179705i5.ordinal();
            if (iOrdinal2 == 0) {
                chatFooter.p();
                return;
            }
            vv4.k kVar = vv4.k.MINI;
            if (iOrdinal2 == 1) {
                View view = chatFooter.f179674c4;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "activeNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "activeNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                chatFooter.f179684e4.setTextColor(chatFooter.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
                chatFooter.f179684e4.setTextSize(is4.a.f(chatFooter.getContext(), R.dimen.r));
                chatFooter.f179694g4.setVisibility(0);
                chatFooter.Y0();
                chatFooter.E3.h(kVar);
                chatFooter.M3.setVisibility(8);
                chatFooter.G3.setVisibility(8);
                chatFooter.D3.setVisibility(8);
                chatFooter.F3.setImageDrawable(gk.e(chatFooter.getContext(), R.raw.icons_filled_voice2txt_cursor, chatFooter.getContext().getResources().getColor(R.color.ac)));
                chatFooter.F3.animate().translationX(-((nk.b(chatFooter.getContext()).x / 2.0f) - lk.a(chatFooter.getContext(), 75))).setDuration(150L).start();
                chatFooter.C3.setActivated(false);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) chatFooter.N3.getLayoutParams();
                layoutParams.removeRule(21);
                layoutParams.removeRule(12);
                layoutParams.addRule(13);
                chatFooter.N3.requestLayout();
                chatFooter.v();
                chatFooter.w();
                return;
            }
            if (iOrdinal2 != 2) {
                return;
            }
            int i16 = chatFooter.f179782w5;
            gVar.f165414l = i16;
            chatFooter.a1(i16, true, chatFooter.f179731o3, false);
            chatFooter.f179670b4.setVisibility(0);
            chatFooter.f179679d4.setTextColor(chatFooter.getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            chatFooter.f179679d4.setTextSize(is4.a.f(chatFooter.getContext(), R.dimen.r));
            chatFooter.f179689f4.setVisibility(0);
            chatFooter.M3.setVisibility(8);
            chatFooter.D3.setVisibility(0);
            chatFooter.F3.setImageDrawable(gk.e(chatFooter.getContext(), R.raw.icons_filled_voice2txt_cursor, chatFooter.getContext().getResources().getColor(R.color.a4)));
            chatFooter.F3.animate().translationX((nk.b(chatFooter.getContext()).x / 2.0f) - lk.a(chatFooter.getContext(), 88)).setDuration(150L).start();
            chatFooter.C3.setActivated(true);
            if (chatFooter.Q4 < 10) {
                chatFooter.S0();
            } else {
                chatFooter.E3.setVisibility(0);
                chatFooter.G3.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) chatFooter.N3.getLayoutParams();
                layoutParams2.addRule(21);
                layoutParams2.addRule(12);
                layoutParams2.removeRule(13);
                chatFooter.N3.requestLayout();
                ((RelativeLayout.LayoutParams) chatFooter.E3.getLayoutParams()).bottomMargin = lk.a(chatFooter.getContext(), 8);
                chatFooter.E3.requestLayout();
                chatFooter.E3.h(kVar);
            }
            chatFooter.v();
            chatFooter.w();
            chatFooter.D3.requestFocus();
            chatFooter.D3.setCursorVisible(true);
        }
    }

    public static void o(ChatFooter chatFooter) {
        tw4.d5 d5Var = chatFooter.f179799z3;
        if (d5Var == null || !d5Var.isShowing()) {
            return;
        }
        if (chatFooter.V1) {
            chatFooter.F1.hideSoftInputFromWindow(chatFooter.D3.getWindowToken(), 0);
        }
        chatFooter.f179799z3.dismiss();
    }

    public void setDelaySendAnim(boolean z16) {
        this.f179719m.setTag(R.id.bpj, z16 ? Boolean.TRUE : null);
    }

    private void setNewVoice2TxtCountDown(int i16) {
        if (i16 > 60 || i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatFooter", "skip by invalid quantity:%s", Integer.valueOf(i16));
            return;
        }
        int iOrdinal = this.f179705i5.ordinal();
        if (iOrdinal == 0) {
            this.P4 = Math.min(this.I4 + ((int) (this.J4 * (60 - i16))), this.H4);
            ValueAnimator duration = ValueAnimator.ofInt(this.C3.getWidth(), this.P4).setDuration(200L);
            duration.addUpdateListener(new d4(this));
            duration.start();
            if (i16 < 10) {
                R0();
            }
        } else if (iOrdinal == 2 && i16 < 10) {
            S0();
        }
        this.Q4 = i16;
    }

    public void A() {
        d55.g gVar = this.f179719m;
        if (gVar != null) {
            gVar.setText("");
            y(false);
            F0();
            ChatFooterPanel chatFooterPanel = this.f179686f;
            if (chatFooterPanel != null) {
                chatFooterPanel.setToSendText("");
            }
        }
    }

    public final void A0() {
        if (!this.H1) {
            View view = this.f179792y1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.B1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.C1;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.D1;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.T2.setVisibility(8);
            return;
        }
        View view5 = this.f179792y1;
        ArrayList arrayList5 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = this.B1;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view7 = this.C1;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(8);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.D1;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.T2.setVisibility(0);
        View view9 = this.W2;
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add(0);
        Collections.reverse(arrayList9);
        ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
        ie0.a.f(view9, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view10 = this.X2;
        ArrayList arrayList10 = new ArrayList();
        arrayList10.add(0);
        Collections.reverse(arrayList10);
        ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(view10, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.Z2.setVisibility(8);
        View view11 = this.f179665a3;
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(0);
        Collections.reverse(arrayList11);
        ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
        ie0.a.f(view11, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f179669b3.setVisibility(8);
        View view12 = this.f179678d3;
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(8);
        Collections.reverse(arrayList12);
        ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
        ie0.a.f(view12, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view13 = this.f179683e3;
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(8);
        Collections.reverse(arrayList13);
        ie0.a.d(view13, arrayList13.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view13.setVisibility(((Integer) arrayList13.get(0)).intValue());
        ie0.a.f(view13, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view14 = this.f179698h3;
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(8);
        Collections.reverse(arrayList14);
        ie0.a.d(view14, arrayList14.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view14.setVisibility(((Integer) arrayList14.get(0)).intValue());
        ie0.a.f(view14, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "reset4Voice2txt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f179762t3 = t4.MODE_INVALID;
    }

    public final void B(int i16, boolean z16, int i17) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "configPanel: %s, %s, %s, %s, %s", Integer.valueOf(i16), Boolean.valueOf(z16), Boolean.valueOf(this.V1), Boolean.valueOf(this.W1), Boolean.valueOf(this.M1));
        boolean z17 = this.W1 || !this.M1;
        boolean z18 = i16 == 1 && !this.V1;
        boolean z19 = i16 != 1 && this.V1;
        if (z17 || !(z18 || z19)) {
            c1(i16, z16, i17);
        } else {
            this.P1 = i16;
        }
        if (z18) {
            this.f179664a2 = 0;
            post(new h3(this));
        }
        if (z19) {
            h0();
        }
        if (z17) {
            this.V1 = i16 == 1;
        }
    }

    public void B0() {
        AppPanel appPanel = this.f179696h;
        if (appPanel == null) {
            return;
        }
        appPanel.s();
    }

    public boolean C(com.tencent.mm.storage.i8 i8Var, wn4.e eVar) throws Resources.NotFoundException {
        v4 v4Var = this.Q;
        if (v4Var != null) {
            v4Var.l();
        }
        this.D.setTag(new com.tencent.mm.storage.z8(i8Var, eVar));
        T0(true, false);
        if (this.G1 == 1) {
            X0();
            w0(true);
            z("");
        }
        return true;
    }

    public void C0() {
        if (!com.tencent.mm.sdk.platformtools.x8.J0(this.G.getText())) {
            this.G.setText("");
        }
        this.H.setImageBitmap(null);
        this.I.setImageDrawable(null);
        if (this.D.getTag() != null) {
            this.D.setTag(null);
        }
        this.H.setVisibility(8);
        this.I.setVisibility(8);
        setMsgQuoteRlVisibility(8);
    }

    public void D() {
        if (this.f179686f != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "jacks chat footer destroy smiley panel", null);
            this.f179686f.l();
            this.f179686f.a();
            this.f179686f.animate().cancel();
            this.f179686f = null;
        }
        t9 t9Var = this.f179691g;
        if (t9Var != null) {
            t9Var.f();
            this.f179691g = null;
            this.K1 = false;
        }
        v4 v4Var = this.Q;
        if (v4Var != null) {
            v4Var.release();
        }
        r7 r7Var = this.N;
        if (r7Var != null) {
            ((c9) r7Var).f179936h = null;
            ((c9) r7Var).f179935g = null;
            ((c9) r7Var).d();
        }
        if (this.f179778w1 != null) {
            BlurView blurView = this.V2;
            if (blurView != null) {
                blurView.getBlurController().destroy();
            }
            BlurView blurView2 = this.f179716l3;
            if (blurView2 != null) {
                blurView2.getBlurController().destroy();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "jacks destroy chat footer.", null);
        this.f179719m.destroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x0364, code lost:
    
        r1.f268983x = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D0() {
        /*
            Method dump skipped, instructions count: 1146
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.ChatFooter.D0():void");
    }

    public void E() {
        AppPanel appPanel = this.f179696h;
        appPanel.M = true;
        appPanel.A.f179853w.f180351a = false;
        appPanel.g();
    }

    public void E0(q4 q4Var) {
        post(new a3(this, q4Var));
    }

    public void F() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179831a.f180351a = false;
        appPanel.g();
    }

    public final void F0() {
        AndroidChatInputStruct androidChatInputStruct = this.f179761t2;
        if (androidChatInputStruct != null) {
            androidChatInputStruct.f52390h = 0L;
            androidChatInputStruct.f52388f = 0L;
            androidChatInputStruct.f52389g = 0L;
            androidChatInputStruct.f52391i = 0L;
            androidChatInputStruct.f52386d = 0L;
            androidChatInputStruct.f52387e = 0L;
        }
    }

    public void G() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179848r.f180351a = false;
        appPanel.g();
    }

    public void G0() {
        if (!com.tencent.mm.sdk.platformtools.x8.J0(this.f179719m.getText())) {
            this.f179719m.setText("");
            ChatFooterPanel chatFooterPanel = this.f179686f;
            if (chatFooterPanel != null) {
                chatFooterPanel.setToSendText("");
            }
        }
        w0(false);
        F0();
    }

    public void H() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179835e.f180351a = false;
        appPanel.g();
    }

    public void H0(boolean z16, long j16, String str, int i16) {
        if (this.D.getTag() == null || !(this.D.getTag() instanceof com.tencent.mm.storage.z8)) {
            return;
        }
        com.tencent.mm.storage.i8 i8Var = ((com.tencent.mm.storage.z8) this.D.getTag()).f184827a;
        if (com.tencent.mm.sdk.platformtools.x8.B0(j16, i8Var.getMsgId()) && com.tencent.mm.sdk.platformtools.x8.D0(str, i8Var.V0())) {
            com.tencent.mm.sdk.platformtools.x3.h(new h4(this, z16, i16));
        }
    }

    public void I() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179854x.f180351a = false;
        appPanel.g();
    }

    public void I0(int i16, boolean z16, int i17, int i18) {
        b0();
        ChattingScrollLayout chattingScrollLayout = this.Q1;
        if (chattingScrollLayout != null) {
            if (this.f179668b2 && this.O1 == 1) {
                chattingScrollLayout.a(0, false, i17, i18);
                return;
            } else {
                chattingScrollLayout.a(i16, z16, i17, i18);
                return;
            }
        }
        int i19 = this.O1;
        if (i19 == 0 || i19 == 1) {
            this.f179765u.setVisibility(8);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "scrollParent: scrollParent is not ChattingScrollLayout", null);
    }

    public void J(boolean z16) {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179851u.f180351a = !z16;
        appPanel.g();
        boolean z17 = appPanel.A.f179851u.f180351a;
    }

    public void J0(String str, long j16, wn4.e eVar) {
        if (j16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "invalid quote msg id:%s", Long.valueOf(j16));
            this.D.setTag(null);
            return;
        }
        com.tencent.mm.storage.i8 i8VarS1 = sn0.g0.S1(str, j16);
        if (i8VarS1 == null || i8VarS1.getMsgId() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "try find quote msg by localid %s failed,not show quote", Long.valueOf(j16));
            this.D.setTag(null);
        } else {
            if ((i8VarS1.F & 4) != 4 && i8VarS1.getType() != 10000) {
                this.D.setTag(new com.tencent.mm.storage.z8(i8VarS1, eVar));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "msg(%s) is revoked!", i8VarS1.getType() + "," + (i8VarS1.F & 4));
            tw4.e1.r(getContext(), getContext().getString(R.string.gzd), "");
        }
    }

    public void K() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.C.f180351a = false;
        appPanel.g();
        boolean z16 = appPanel.A.D.f180351a;
    }

    public void K0(String str, int i16, boolean z16) {
        boolean z17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "setLastText() text:%s", com.tencent.mm.sdk.platformtools.x8.G1(str));
        ix2.f1 f1Var = this.P;
        if (f1Var != null) {
            z17 = f1Var.f274911i;
            f1Var.f274911i = false;
        } else {
            z17 = false;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "setLastText() isBackFromGroupSolitatire", null);
            return;
        }
        if (z16 && (str == null || str.length() == 0 || this.f179719m == null)) {
            this.f179719m.setText("");
            F0();
            return;
        }
        this.U = true;
        this.f179719m.setText(str);
        this.U = false;
        if (i16 >= 0 && i16 <= this.f179719m.getText().length()) {
            this.f179719m.setSelection(i16);
        } else {
            d55.g gVar = this.f179719m;
            gVar.setSelection(gVar.getText().length());
        }
    }

    public void L() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.A.f180351a = false;
        appPanel.g();
    }

    public void L0(int i16, boolean z16) throws Resources.NotFoundException {
        x0(i16);
        j4 j4Var = this.D2;
        if (j4Var != null && j4Var.a() != null) {
            if (i16 == 1) {
                ((kk) ((hx4.c2) this.D2.a().f315255c.a(hx4.c2.class))).w0();
            } else if (i16 != 2) {
                setVisibility(0);
            } else {
                ((kk) ((hx4.c2) this.D2.a().f315255c.a(hx4.c2.class))).u0();
            }
        }
        if (i16 != 1) {
            if (i16 != 2) {
                setVisibility(0);
                return;
            } else {
                f0(true);
                y(false);
                return;
            }
        }
        if (!z16) {
            y(this.f179719m.length() > 0);
            return;
        }
        w0(true);
        X0();
        y(this.f179719m.length() > 0);
    }

    public void M() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179840j.f180351a = false;
        appPanel.g();
    }

    public void M0() {
        this.f179744q3.b(1);
        this.f179734p.setEnabled(false);
        this.f179734p.setBackgroundResource(R.drawable.awl);
        boolean z16 = this.f179774v3;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f179763t4;
        if (z16) {
            this.f179799z3.update();
            q3Var.sendEmptyMessageDelayed(0, 500L);
            return;
        }
        if (this.f179778w1 != null) {
            View view = this.D1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f179785x1.setVisibility(8);
            View view2 = this.C1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setRcdTooShort", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f179778w1.update();
            this.f179738p3.dismiss();
        }
        q3Var.sendEmptyMessageDelayed(0, 500L);
    }

    public void N() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179834d.f180351a = false;
        appPanel.g();
    }

    public void N0(String str, Boolean bool, CharSequence charSequence, Boolean bool2) {
        if (!bool2.booleanValue() || this.f179736p1 == null) {
            if (bool.booleanValue()) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(this.f179714l1, str);
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f179714l1, str);
            }
            this.f179714l1.setVisibility(0);
        } else {
            if (bool.booleanValue()) {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(this.f179736p1, str);
            } else {
                ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(this.f179736p1, str);
            }
            this.f179736p1.setVisibility(0);
        }
        setHint(charSequence);
    }

    public void O() {
        if (this.f179696h.A.F.f180351a) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ChatFooter", "hy: disable send gift! talker: %s", this.f179676d);
        }
        AppPanel appPanel = this.f179696h;
        appPanel.A.F.f180351a = false;
        appPanel.g();
    }

    public void O0(String str, String str2) {
        this.N2 = str;
        this.O2 = str2;
        if (this.f179719m != null) {
            this.f179719m.getInputExtras(true).putInt("wechat_scene", com.tencent.mm.storage.d3.E4(str2) ? 2 : 1);
            this.f179719m.getInputExtras(true).putBoolean("if_support_new_wxkb", true);
            this.f179719m.getInputExtras(true).putLong("if_support_file_ability", getImeSupportFileAbility());
            this.f179719m.getInputExtras(true).putLong("if_support_identity_ability", getImeSupportIdentityAbility());
            this.f179719m.getInputExtras(true).putLong("wechat_support_ability", getWxKeyboarAbility());
        }
    }

    public void P() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179846p.f180351a = false;
        appPanel.g();
    }

    public void P0() {
        if (this.f179774v3) {
            SoundWaveView soundWaveView = this.E3;
            if (soundWaveView != null) {
                soundWaveView.setVisibility(0);
            }
            View view = this.f179717l4;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoiceRcdHintReady", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoiceRcdHintReady", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        View view2 = this.C1;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoiceRcdHintReady", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoiceRcdHintReady", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup = this.f179785x1;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
    }

    public void Q(int i16) {
        AppPanel appPanel = this.f179696h;
        appPanel.I = true;
        appPanel.f179640J = i16;
        appPanel.A.f179850t.f180351a = false;
        appPanel.g();
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "local disableServiceLuckyMoney, scene %s, stack\uff1a%s", numValueOf, com.tencent.mm.sdk.platformtools.c4.b(true));
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q0(boolean r14) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.ChatFooter.Q0(boolean):void");
    }

    public void R(int i16) {
        AppPanel appPanel = this.f179696h;
        appPanel.K = true;
        appPanel.L = i16;
        appPanel.A.f179839i.f180351a = false;
        appPanel.g();
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "local disableServiceRemittance \uff0cscene\uff1a%s\uff0c stack\uff1a%s", numValueOf, com.tencent.mm.sdk.platformtools.c4.b(true));
    }

    public final void R0() {
        this.E3.setVisibility(8);
        this.G3.setVisibility(0);
        this.G3.setTextColor(getContext().getResources().getColor(R.color.f3));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.N3.getLayoutParams();
        layoutParams.addRule(13);
        layoutParams.removeRule(21);
        layoutParams.removeRule(12);
        this.G3.setText(String.format(getContext().getResources().getString(R.string.h8s), Integer.valueOf(this.Q4)));
        this.N3.requestLayout();
    }

    public void S() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179849s.f180351a = false;
        appPanel.g();
    }

    public final void S0() {
        this.E3.setVisibility(8);
        this.G3.setVisibility(0);
        this.G3.setTextColor(getContext().getResources().getColor(R.color.t_));
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.N3.getLayoutParams();
        layoutParams.removeRule(13);
        layoutParams.addRule(21);
        layoutParams.addRule(12);
        this.G3.setText(String.format(getContext().getResources().getString(R.string.h8s), Integer.valueOf(this.Q4)));
        this.N3.requestLayout();
    }

    public void T() {
        WeImageButton weImageButton = this.f179790y;
        if (weImageButton != null) {
            weImageButton.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T0(boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.ChatFooter.T0(boolean, boolean):void");
    }

    public void U(boolean z16) {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179841k.f180351a = !z16;
        appPanel.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0b11  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U0(int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.ChatFooter.U0(int):void");
    }

    public void V() {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179832b.f180351a = false;
        appPanel.g();
    }

    public void V0() throws Resources.NotFoundException {
        this.G1 = 1;
        W0(true);
        y(this.f179719m.length() > 0);
        this.f179734p.setVisibility(8);
        i1(R.drawable.o3);
        t9 t9Var = this.f179691g;
        if (t9Var != null) {
            t9Var.setVisibility(8);
            this.K1 = false;
            this.f179691g.n();
        }
        B(2, true, -1);
    }

    public void W() {
        W0(true);
        this.f179741q.setVisibility(8);
        this.f179734p.setVisibility(8);
    }

    public final void W0(boolean z16) {
        if (z16) {
            this.C.setVisibility(0);
            this.f179796z.setVisibility(0);
            T0(true, false);
        } else {
            this.C.setVisibility(8);
            this.f179796z.setVisibility(8);
            this.f179702i2.l(0);
            T0(true, false);
        }
    }

    public void X(boolean z16) {
        AppPanel appPanel = this.f179696h;
        appPanel.A.f179844n.f180351a = !z16;
        appPanel.g();
    }

    public void X0() throws Resources.NotFoundException {
        MMFragment mMFragment = this.B2;
        if (mMFragment != null && mMFragment.isSupportNavigationSwipeBack() && this.B2.getSwipeBackLayout() != null) {
            this.B2.getSwipeBackLayout().setOnceDisEnableGesture(true);
        }
        if (r0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "isScrolling!! pass this event!", null);
        } else {
            B(1, true, -1);
        }
    }

    public void Y(boolean z16, boolean z17) {
        this.f179696h.i(z16);
        this.f179696h.j(z17);
    }

    public final void Y0() {
        this.E3.setVisibility(0);
        this.G3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.N3.getLayoutParams();
        layoutParams.removeRule(21);
        layoutParams.removeRule(12);
        layoutParams.addRule(13);
        this.N3.requestLayout();
        ((RelativeLayout.LayoutParams) this.E3.getLayoutParams()).bottomMargin = 0;
        this.E3.requestLayout();
    }

    public void Z() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "jacks chatting footer enable enter button send", null);
        this.I1 = true;
        this.f179719m.setImeOptions(4);
        d55.g gVar = this.f179719m;
        gVar.setInputType(gVar.getInputType() & (-65));
    }

    public final void Z0(boolean z16) throws Resources.NotFoundException {
        ChattingScrollLayout chattingScrollLayout;
        WeImageButton weImageButton = this.f179790y;
        if (weImageButton == null) {
            return;
        }
        boolean z17 = this.S4;
        if (z17 && z16) {
            return;
        }
        if (z17 || z16) {
            this.S4 = z16;
            if (z16) {
                weImageButton.setImageResource(R.drawable.o2);
                this.f179790y.setContentDescription(getContext().getResources().getString(R.string.aze));
            } else {
                weImageButton.setImageResource(R.raw.icons_outlined_emoji);
                this.f179790y.setContentDescription(getContext().getResources().getString(R.string.azc));
            }
            this.f179790y.setIconColor(getContext().getResources().getColor(R.color.FG_0));
            n7 n7Var = this.f179702i2;
            if (n7Var.n()) {
                n7Var.h().post(new f7(n7Var));
            }
            if (z16 || this.f179701i == null || (chattingScrollLayout = this.Q1) == null) {
                if (z16) {
                    y0(getKeyBordHeightPX());
                }
            } else {
                o3 o3Var = new o3(this);
                LinkedList linkedList = (LinkedList) chattingScrollLayout.f179823r;
                if (linkedList.contains(o3Var)) {
                    return;
                }
                linkedList.add(o3Var);
            }
        }
    }

    @Override // ai4.a
    public void a(String str, int i16) {
        if (i16 == 2) {
            String str2 = "#" + str + " ";
            d55.g gVar = this.f179719m;
            if (gVar == null) {
                return;
            }
            gVar.append(str2);
            d55.g gVar2 = this.f179719m;
            gVar2.setSelection(gVar2.getText().length());
            this.f179719m.j();
            return;
        }
        String str3 = str + " ";
        d55.g gVar3 = this.f179719m;
        if (gVar3 == null) {
            return;
        }
        gVar3.append(str3);
        d55.g gVar4 = this.f179719m;
        gVar4.setSelection(gVar4.getText().length());
        this.f179719m.j();
    }

    public void a0() {
        WeImageButton weImageButton = (WeImageButton) this.f179681e.findViewById(R.id.bqr);
        this.f179790y = weImageButton;
        weImageButton.setVisibility(0);
        if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_EMOJI_CAPTURE_OUTER_EMOJI_BUTTON_RED_DOT_BOOLEAN, true)) {
            View viewFindViewById = this.f179681e.findViewById(R.id.bqs);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initSmileyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initSmileyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = this.f179681e.findViewById(R.id.bqs);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initSmileyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initSmileyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById3 = this.f179681e.findViewById(R.id.bqs);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initSmileyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initSmileyBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f179790y.setOnClickListener(new s1(this));
        r7 r7Var = this.N;
        if (r7Var != null) {
            ((c9) r7Var).f179934f = this.f179790y;
        }
        ix2.f1 f1Var = this.P;
        if (f1Var != null) {
            f1Var.f274908f = this.f179681e;
        }
    }

    public void a1(int i16, boolean z16, gw0.z zVar, boolean z17) {
        this.D3.setImportantForAccessibility(2);
        if (z17) {
            if (this.f179740p5) {
                com.tencent.mm.plugin.transvoice.model.e eVar = this.f179746q5;
                if (eVar != null) {
                    eVar.b(false, true);
                }
                this.f179770u5.removeMessages(5000);
                this.f179764t5.d();
            }
        } else if (this.f179740p5) {
            return;
        }
        this.f179740p5 = true;
        com.tencent.mm.plugin.transvoice.model.e eVar2 = new com.tencent.mm.plugin.transvoice.model.e(zVar, i16, 6, this.D2.c(), new k0(this));
        this.f179746q5 = eVar2;
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        eVar2.f165399r = z16;
        this.f179746q5.d();
        this.f179764t5.c(500L, 500L);
    }

    @Override // ai4.a
    public void b(be3 be3Var) {
    }

    public final void b0() {
        if (this.Q1 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ChattingScrollLayout) {
                ChattingScrollLayout chattingScrollLayout = (ChattingScrollLayout) parent;
                this.Q1 = chattingScrollLayout;
                this.R1 = true;
                if (this.E2) {
                    chattingScrollLayout.setAlwaysScroll(true);
                }
            }
        }
    }

    public void b1(boolean z16) {
        AppPanel appPanel = this.f179696h;
        if (z16) {
            if (appPanel.B == 0) {
                appPanel.B = 1;
            }
        } else {
            boolean z17 = appPanel.B == 2;
            appPanel.B = 0;
            if (z17) {
                appPanel.g();
            }
        }
    }

    public HashMap c0(String str, String str2) {
        HashMap map;
        int iIndexOf;
        int iIndexOf2;
        System.currentTimeMillis();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str2);
        i4 i4Var = this.T;
        if (zK0) {
            if (i4Var.f180053e.containsKey(str)) {
                i4Var.f180053e.remove(str);
            }
            return null;
        }
        if (i4Var.f180053e.containsKey(str) && ((LinkedList) i4Var.f180053e.get(str)).size() > 0) {
            LinkedList linkedList = (LinkedList) i4Var.f180053e.get(str);
            LinkedList<String> linkedList2 = new LinkedList();
            int i16 = 0;
            int i17 = 0;
            while (true) {
                boolean z16 = true;
                if (i17 >= str2.length() || (iIndexOf = str2.indexOf("@", i17)) == -1 || (iIndexOf2 = str2.indexOf(8197, iIndexOf)) == -1 || iIndexOf2 - iIndexOf > 40) {
                    break;
                }
                String strSubstring = str2.substring(iIndexOf + 1, iIndexOf2);
                Iterator it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    }
                    if (((HashMap) it.next()).containsKey(strSubstring)) {
                        linkedList2.add(strSubstring);
                        break;
                    }
                }
                i17 = z16 ? iIndexOf2 + 1 : i17 + 1;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "after split @ :%s", linkedList2);
            if (linkedList2.size() <= 0) {
                ((LinkedList) i4Var.f180053e.get(str)).clear();
                return null;
            }
            if (linkedList != null && linkedList.size() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "[getAtSomebodyUsernames] size:%s", Integer.valueOf(linkedList.size()));
                LinkedList linkedList3 = new LinkedList();
                for (String str3 : linkedList2) {
                    if (linkedList.size() <= i16 || (map = (HashMap) linkedList.get(i16)) == null || !map.containsKey(str3)) {
                        Iterator it5 = linkedList.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                HashMap map2 = (HashMap) it5.next();
                                if (map2.containsKey(str3)) {
                                    linkedList3.add((String) map2.get(str3));
                                    break;
                                }
                            }
                        }
                    } else {
                        linkedList3.add((String) map.get(str3));
                    }
                    i16++;
                }
                HashMap map3 = new HashMap(1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "[getAtSomebodyUsernames]  atList size:%s", Integer.valueOf(linkedList3.size()));
                map3.put("atuserlist", "<![CDATA[" + com.tencent.mm.sdk.platformtools.x8.c1(linkedList3, ",") + "]]>");
                linkedList.clear();
                System.currentTimeMillis();
                return map3;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatFooter", "atMap is null or size 0", null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:403:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x03e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c1(int r26, boolean r27, int r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.chat.ChatFooter.c1(int, boolean, int):void");
    }

    public int d0(String str, int i16) {
        i4 i4Var = this.T;
        if (i4Var.f180053e.containsKey(str) && ((LinkedList) i4Var.f180053e.get(str)).size() > 0) {
            i16 |= 1;
        }
        if (this.W) {
            i16 |= this.f179784x0 ? 4 : 8;
        }
        if (this.f179735p0) {
            return i16 | (this.f179784x0 ? 16 : 32);
        }
        return i16;
    }

    public final void d1(boolean z16, Runnable runnable, int i16) {
        if (z16) {
            if (this.f179696h == null) {
                l0();
            }
            this.f179696h.animate().cancel();
            if (this.f179696h.getVisibility() != 0 || this.f179696h.getAlpha() != 1.0f) {
                setAppPanelVisible(0);
                this.f179696h.setAlpha(0.0f);
                this.f179696h.animate().setDuration(200L).alpha(1.0f).withEndAction(runnable).setListener(new e3(this)).start();
                this.f179696h.setUncertainEnterLocation(i16);
                this.f179696h.p();
            } else if (runnable != null) {
                runnable.run();
            }
        } else {
            this.f179696h.animate().cancel();
            if (this.f179696h.getVisibility() != 4 && this.f179696h.getVisibility() != 8 && this.f179696h.getAlpha() != 0.0f) {
                this.f179696h.animate().setDuration(200L).alpha(0.0f).withEndAction(new f3(this, runnable));
            } else if (runnable != null) {
                runnable.run();
            }
        }
        this.f179719m.n();
    }

    public void e0() {
        this.J1 = true;
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.c();
        }
    }

    public final void e1(boolean z16, Runnable runnable) {
        if (!z16) {
            ChatFooterPanel chatFooterPanel = this.f179686f;
            if (chatFooterPanel != null && chatFooterPanel.getVisibility() != 4 && this.f179686f.getVisibility() != 8 && this.f179686f.getAlpha() != 0.0f) {
                this.f179686f.animate().cancel();
                this.f179686f.animate().setDuration(200L).alpha(0.0f).withEndAction(new g3(this, runnable)).start();
                return;
            } else {
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        if (this.f179686f == null) {
            m0();
        }
        this.f179686f.animate().cancel();
        if (this.f179686f.getVisibility() == 0 && this.f179686f.getAlpha() == 1.0f) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            this.f179686f.setVisibility(0);
            this.f179686f.setAlpha(0.0f);
            this.f179686f.animate().setDuration(200L).alpha(1.0f).withEndAction(runnable).start();
            this.f179686f.setToSendText(this.f179719m.getText().toString());
        }
    }

    public void f0(boolean z16) throws Resources.NotFoundException {
        B(0, z16, -1);
    }

    public void f1() {
        this.f179798z2 = getChatEnableEnterButtonSend();
        this.A2 = getConfigEnableEnterButtonSend();
        d55.g gVar = this.f179719m;
        if (gVar != null) {
            gVar.setEnableSendBtn(this.f179798z2);
        }
    }

    public void g0() {
        ix2.f1 f1Var = this.P;
        if (f1Var != null) {
            f1Var.a();
        }
    }

    public final void g1() {
        if (!this.N1) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "updateKeyboardProvider: not resumed %s", new com.tencent.mm.sdk.platformtools.c4());
            return;
        }
        if (this.W1 || !this.M1) {
            com.tencent.mm.ui.tools.z3 z3Var = this.S1;
            if (z3Var != null) {
                z3Var.d();
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "[-] updateKeyboardProvider: try to call keyboardHeightProvider.close() when it was null.", null);
            }
            ((Activity) getContext()).getWindow().setSoftInputMode(18);
            return;
        }
        ((Activity) getContext()).getWindow().setSoftInputMode(this.T1);
        com.tencent.mm.ui.tools.z3 z3Var2 = this.S1;
        if (z3Var2 != null) {
            z3Var2.e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "[-] updateKeyboardProvider: try to call keyboardHeightProvider.start() when it was null.", null);
        }
    }

    public Activity getActivity() {
        return this.F2;
    }

    public boolean getActivitySmileyBtn() {
        return this.S4;
    }

    public ArrayList<x> getAppPanelUnCertainEnterArrayList() {
        return this.f179696h.getAppPanelUnCertainEnterArrayList();
    }

    public String getAtSomebody() {
        return this.T.f180050b;
    }

    public List<String> getAtSomebodyList() {
        return this.T.f180051c;
    }

    public int getBarGroupHeight() {
        if (this.E1 == null) {
            this.E1 = findViewById(R.id.bl9);
        }
        View view = this.E1;
        return view != null ? view.getHeight() : getResources().getDimensionPixelSize(R.dimen.dj);
    }

    public u5 getCallback() {
        return this.f179739p4;
    }

    public char getCharAtCursor() {
        int selectionStart = getSelectionStart();
        if (selectionStart <= 0) {
            return 'x';
        }
        return getLastText().charAt(selectionStart - 1);
    }

    public boolean getChatEnableEnterButtonSend() {
        n7 n7Var = this.f179702i2;
        return !(n7Var != null && n7Var.n()) && getConfigEnableEnterButtonSend();
    }

    public ChatFooterPanel getChatFooterPanel() {
        return this.f179686f;
    }

    public j4 getChattingContext() {
        return this.D2;
    }

    public boolean getConfigEnableEnterButtonSend() {
        return ((Boolean) nt0.n8.b().q().l(66832, Boolean.FALSE)).booleanValue();
    }

    public int getCurrentScrollHeight() {
        return this.U1;
    }

    public boolean getFullScreenEditEnable() {
        return this.E2;
    }

    public ga getIOnToDoBarCallback() {
        return this.f179730o2;
    }

    public hx4.b2 getIOnTranslateResCallback() {
        return this.f179749r2;
    }

    public int getInsertPos() {
        return this.T.f180052d;
    }

    public boolean getIsMultiWindow() {
        if (eo.e0.e() || qt4.e.a() || eo.e0.f()) {
            return this.X1 || ((Activity) getContext()).isInMultiWindowMode();
        }
        if (oj.t0()) {
            return false;
        }
        return ((Activity) getContext()).isInMultiWindowMode();
    }

    public boolean getIsVoiceInputPanleShow() {
        return this.K1;
    }

    public int getKeyBordHeightPX() {
        return com.tencent.mm.sdk.platformtools.d2.g(getContext());
    }

    public String getLastContent() {
        return this.T.f180049a;
    }

    public wn4.e getLastPartialQuoteText() {
        if (this.D.getTag() == null || !(this.D.getTag() instanceof com.tencent.mm.storage.z8)) {
            return null;
        }
        return ((com.tencent.mm.storage.z8) this.D.getTag()).f184828b;
    }

    public long getLastQuoteMsgId() {
        if (this.D.getTag() == null || !(this.D.getTag() instanceof com.tencent.mm.storage.z8)) {
            return 0L;
        }
        return ((com.tencent.mm.storage.z8) this.D.getTag()).f184827a.getMsgId();
    }

    public String getLastQuoteMsgTalker() {
        return (this.D.getTag() == null || !(this.D.getTag() instanceof com.tencent.mm.storage.z8)) ? "" : ((com.tencent.mm.storage.z8) this.D.getTag()).f184827a.V0();
    }

    public String getLastText() {
        d55.g gVar = this.f179719m;
        return gVar == null ? "" : gVar.getText().toString();
    }

    public int getMode() {
        return this.G1;
    }

    public View getPanel() {
        return this.f179765u;
    }

    public int getPanelType() {
        return this.O1;
    }

    public wn4.e getPartialQuoteText() {
        LinearLayout linearLayout = this.D;
        if (linearLayout == null || linearLayout.getTag() == null || !(this.D.getTag() instanceof com.tencent.mm.storage.z8) || !this.D.isShown()) {
            return null;
        }
        return ((com.tencent.mm.storage.z8) this.D.getTag()).f184828b;
    }

    public com.tencent.mm.storage.i8 getQuoteMsgInfo() {
        LinearLayout linearLayout = this.D;
        if (linearLayout == null || linearLayout.getTag() == null || !(this.D.getTag() instanceof com.tencent.mm.storage.z8) || !this.D.isShown()) {
            return null;
        }
        return ((com.tencent.mm.storage.z8) this.D.getTag()).f184827a;
    }

    public wn4.b getQuoteSendExtCommonInfo() {
        Map mapC;
        LinearLayout linearLayout = this.D;
        String str = null;
        if (linearLayout == null || linearLayout.getTag() == null || !(this.D.getTag() instanceof com.tencent.mm.storage.z8) || !this.D.isShown()) {
            return null;
        }
        com.tencent.mm.storage.i8 i8Var = ((com.tencent.mm.storage.z8) this.D.getTag()).f184827a;
        wn4.e eVar = ((com.tencent.mm.storage.z8) this.D.getTag()).f184828b;
        ((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).getClass();
        wn4.b bVar = new wn4.b();
        wn4.g gVar = new wn4.g();
        gVar.u(i8Var.P0());
        String strS = nt0.s9.s(i8Var.G);
        if (strS == null) {
            strS = "";
        }
        gVar.t(strS);
        gVar.p(i8Var.getCreateTime() / 1000);
        String str2 = i8Var.G;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && (mapC = da.c(str2, "msgsource", null)) != null) {
            str = (String) mapC.get(".msgsource.signature");
        }
        gVar.s(str != null ? str : "");
        gVar.r(eVar);
        bVar.m(gVar);
        return bVar;
    }

    public int getSelectionStart() {
        return this.f179719m.getSelectionStart();
    }

    public h8 getSeqAutoCompleteHelper() {
        if (this.f179706j2 == null) {
            this.f179706j2 = new h8(this);
        }
        return this.f179706j2;
    }

    public int getSmieyType() {
        return 0;
    }

    public LinearLayout getSmileyPanel() {
        return this.f179686f;
    }

    public d55.g getToSendEt() {
        return this.f179719m;
    }

    public View getV2TBtnLayout() {
        return this.E;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.t7
    public int getYFromBottom() {
        int height;
        int iA;
        if (this.O1 == 0) {
            height = getHeight();
            iA = this.f179677d2;
        } else {
            height = (getHeight() - this.f179677d2) + com.tencent.mm.sdk.platformtools.d2.i(getContext(), getKeyBordHeightPX(), this.W1);
            ia iaVar = this.f179725n2;
            if (iaVar == null) {
                return height;
            }
            iA = ((com.tencent.mm.ui.chatting.component.e9) iaVar).a();
        }
        return height - iA;
    }

    public boolean h0() {
        if (oj.y()) {
            boolean zS0 = com.tencent.mm.sdk.platformtools.x8.s0(this);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "hideVKB status\uff1a%s, view:%s, stack:%s", Boolean.valueOf(zS0), this, new com.tencent.mm.sdk.platformtools.c4());
            return zS0;
        }
        int keyBordHeightPX = getKeyBordHeightPX();
        int bottom = getBottom();
        if (keyBordHeightPX / 2 <= bottom) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "hideVKB: %s, %s", Integer.valueOf(keyBordHeightPX), Integer.valueOf(bottom));
            return com.tencent.mm.sdk.platformtools.x8.s0(this);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "hideVKB failed!!!, %s, %s", Integer.valueOf(keyBordHeightPX), Integer.valueOf(bottom));
        return false;
    }

    public final void h1() {
        if (oj.A()) {
            this.f179774v3 = false;
            return;
        }
        if (com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getConfiguration().orientation == 2) {
            this.f179774v3 = false;
            return;
        }
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (!strF.equals("zh_CN") && !strF.equals("zh_HK") && !strF.equals("zh_TW") && !strF.equals("en")) {
            this.f179774v3 = false;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            this.f179774v3 = true;
        }
    }

    public final void i0() {
        if (this.K1) {
            this.K1 = false;
            if (this.f179691g != null) {
                int keyBordHeightPX = getKeyBordHeightPX() + this.f179753s.getHeight() + this.f179759t.getHeight();
                this.f179691g.animate().cancel();
                this.f179691g.animate().translationY(keyBordHeightPX).withEndAction(new e2(this)).start();
            }
        }
    }

    public final void i1(int i16) {
        WeImageButton weImageButton = this.f179741q;
        if (weImageButton == null) {
            return;
        }
        boolean z16 = i16 == R.drawable.o3;
        if (weImageButton != null) {
            if (z16) {
                weImageButton.setContentDescription(getContext().getString(R.string.axn));
            } else {
                weImageButton.setContentDescription(getContext().getString(R.string.axm));
            }
        }
        this.f179741q.setImageResource(i16);
        this.f179741q.setIconColor(getContext().getResources().getColor(R.color.FG_0));
        this.f179741q.setPadding(0, 0, 0, 0);
    }

    public final void j0() {
        View view = this.f179674c4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "inactiveNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "inactiveNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f179684e4.setTextColor(getResources().getColor(R.color.adh));
        this.f179684e4.setTextSize(is4.a.f(getContext(), R.dimen.iy));
        this.f179694g4.setVisibility(8);
    }

    public void j1() {
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_custom_emoji_panel_disable_slidable, false) ? false : (p0() || !this.M1 || this.W1) ? false : true;
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setSmileyPanelExpandable(z16);
        }
    }

    public final void k0() {
        this.f179670b4.setVisibility(8);
        this.f179679d4.setTextColor(getResources().getColor(R.color.adh));
        this.f179679d4.setTextSize(is4.a.f(getContext(), R.dimen.iy));
        this.f179689f4.setVisibility(8);
    }

    public void k1() {
        this.f179719m.setMaxHeight((this.f179796z.getMaxHeight() - this.f179796z.getPaddingBottom()) - this.f179796z.getPaddingTop());
    }

    public final void l0() {
        AppPanel appPanel = (AppPanel) findViewById(R.id.bhm);
        this.f179696h = appPanel;
        appPanel.setOnSwitchPanelListener(this.f179751r4);
        this.f179696h.setChattingContext(this.f179757s4);
        this.f179696h.setPortHeighPx(com.tencent.mm.sdk.platformtools.d2.g(getContext()));
        j4 j4Var = this.D2;
        String strC = j4Var == null ? this.f179676d : j4Var.c();
        if (strC == null) {
            this.f179696h.l(1);
        } else if (nt0.b2.B(strC) || com.tencent.mm.storage.d3.K3(strC)) {
            this.f179696h.l(0);
        } else if (nt0.b2.E(strC)) {
            this.f179696h.l(4);
        } else if (com.tencent.mm.storage.d3.E4(strC)) {
            this.f179696h.l(2);
        } else {
            this.f179696h.l(1);
        }
        this.f179771v = (TextView) findViewById(R.id.bhn);
    }

    public void l1(int i16) {
        tw4.d5 d5Var;
        tw4.d5 d5Var2;
        if (this.f179774v3) {
            SoundWaveView soundWaveView = this.E3;
            if (soundWaveView == null || soundWaveView.getVisibility() != 0) {
                return;
            }
            this.E3.i(i16);
            return;
        }
        boolean z16 = this.H1;
        int[] iArr = f179662z5;
        int[] iArr2 = A5;
        if (z16) {
            int i17 = 0;
            while (true) {
                if (i17 >= 8) {
                    break;
                }
                if (i16 < iArr[i17] || i16 >= iArr[i17 + 1]) {
                    i17++;
                } else {
                    ImageView imageView = this.Y2;
                    if (imageView != null) {
                        imageView.setBackgroundDrawable(is4.a.i(getContext(), iArr2[i17]));
                    }
                }
            }
            if (i16 != -1 || (d5Var2 = this.f179778w1) == null) {
                return;
            }
            d5Var2.dismiss();
            View view = this.C1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f179785x1.setVisibility(8);
            View view2 = this.D1;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int i18 = 0;
        while (true) {
            if (i18 >= 8) {
                break;
            }
            if (i16 < iArr[i18] || i16 >= iArr[i18 + 1]) {
                i18++;
            } else {
                ImageView imageView2 = this.f179797z1;
                if (imageView2 != null) {
                    imageView2.setBackgroundDrawable(is4.a.i(getContext(), iArr2[i18]));
                }
            }
        }
        if (i16 != -1 || (d5Var = this.f179778w1) == null) {
            return;
        }
        d5Var.dismiss();
        View view3 = this.C1;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f179785x1.setVisibility(8);
        View view4 = this.D1;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "updateVoiceRcdHint", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void m0() {
        if (t5.a() == null || getContext() == null) {
            if (getContext() != null) {
                this.f179686f = new e5(getContext());
                return;
            }
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "[initSmiley] context always is null! %s", new com.tencent.mm.sdk.platformtools.c4());
            this.f179686f = new e5(com.tencent.mm.sdk.platformtools.a3.f181960a);
            return;
        }
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.a();
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) t5.a()).aa(getContext());
        this.f179686f = chatFooterPanelAa;
        chatFooterPanelAa.setShowSearch(true);
        ChatFooterPanel chatFooterPanel2 = this.f179686f;
        int i16 = ChatFooterPanel.f179466e;
        chatFooterPanel2.setEntranceScene(1);
        this.f179686f.setSearchSource(1);
        this.f179686f.setVisibility(8);
        this.f179686f.setFooterType(this.B);
        ChatFooterBottom chatFooterBottom = this.f179765u;
        if (chatFooterBottom != null) {
            chatFooterBottom.addView(this.f179686f, -1, -1);
        }
        this.f179686f.setOnTextOperationListener(this.f179745q4);
        this.f179686f.setSendButtonEnable(this.f179719m.getText().length() > 0);
        j4 j4Var = this.D2;
        if (j4Var != null) {
            this.f179686f.setTalkerName(j4Var.c());
        }
        this.f179686f.i();
        if (this.J1) {
            e0();
        }
        setSmileyPanelCallback(this.f179739p4);
        this.f179686f.setSmileyPanelExpandable(true);
        com.tencent.mm.pluginsdk.ui.n1 panelSlideIndicator = this.f179686f.getPanelSlideIndicator();
        this.f179701i = panelSlideIndicator;
        ((s65.f0) panelSlideIndicator).f352417e = new y1(this);
    }

    public final void n0() {
        View view = this.f179683e3;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initTransVoiceNormalBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initTransVoiceNormalBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f179698h3;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initTransVoiceNormalBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "initTransVoiceNormalBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f179683e3.setScaleX(0.5f);
        this.f179683e3.setScaleY(0.5f);
        this.f179698h3.setScaleX(0.5f);
        this.f179698h3.setScaleY(0.5f);
        this.f179683e3.setTranslationX(this.f179680d5);
        View view3 = this.f179683e3;
        int i16 = this.f179685e5;
        view3.setTranslationY(-i16);
        this.f179698h3.setTranslationX(-r2);
        this.f179698h3.setTranslationY(-i16);
        this.f179688f3.setIconColor(getResources().getColor(R.color.f_));
        this.f179693g3.setTextColor(getResources().getColor(R.color.a_4));
        this.f179683e3.setBackgroundDrawable(getResources().getDrawable(R.drawable.b9c));
        this.f179703i3.setIconColor(getResources().getColor(R.color.f_));
        this.f179707j3.setTextColor(getResources().getColor(R.color.a_4));
        this.f179698h3.setBackgroundDrawable(getResources().getDrawable(R.drawable.b9c));
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) throws Resources.NotFoundException {
        j4 j4Var;
        com.tencent.mm.storage.i8 i8Var;
        boolean z17;
        tw4.d5 d5Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onKeyboardHeightChanged: %s, %s, %s, %s", Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(this.T1), Boolean.valueOf(this.f179774v3));
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.g(i16, z16);
        }
        if (!this.Y1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatFooter", "enableKeyboardListener == false, skip rest logic.", null);
            return;
        }
        for (u4 u4Var : this.f179766u1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "notify onKeyboardHeightChange(%s) for %s", Integer.valueOf(i16), u4Var);
            u4Var.a(i16);
        }
        j4 j4Var2 = this.D2;
        if (j4Var2 != null && j4Var2.a() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "notify onKeyboardHeightChange(%s) for ITranslateWhileWriteComponent", Integer.valueOf(i16));
            kk kkVar = (kk) ((hx4.c2) this.D2.a().f315255c.a(hx4.c2.class));
            kkVar.f187688v = i16;
            if (i16 == 0) {
                while (true) {
                    LinkedList linkedList = kkVar.f187689w;
                    if (!(!linkedList.isEmpty())) {
                        break;
                    } else {
                        ((Runnable) linkedList.removeLast()).run();
                    }
                }
            }
        }
        this.f179719m.l(i16 > 0);
        if (this.Z1 || ((ut4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(getContext(), 4, ut4.class)).f411950d == 1) {
            if (i16 > 0) {
                this.V1 = true;
                return;
            }
            this.V1 = false;
            if (this.O1 == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "keyboard not open", null);
                c1(0, true, -1);
                return;
            }
            return;
        }
        if (r05.d.A()) {
            if (i16 <= 0) {
                this.V1 = false;
                return;
            } else {
                this.V1 = true;
                return;
            }
        }
        j4 j4Var3 = this.D2;
        if (j4Var3 != null && j4Var3.a() != null) {
            kk kkVar2 = (kk) ((hx4.c2) this.D2.a().f315255c.a(hx4.c2.class));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TranslateWhileWriteComponent", "needInteruptChatFooterDown:" + kkVar2.f187690x + ' ', null);
            if (kkVar2.f187690x) {
                if (i16 <= 0) {
                    this.V1 = false;
                    return;
                } else {
                    this.V1 = true;
                    return;
                }
            }
        }
        if (this.f179774v3 && (d5Var = this.f179799z3) != null && d5Var.isShowing()) {
            if (i16 <= 0 || com.tencent.mm.ui.o9.c(getContext())) {
                this.V1 = false;
                this.B3.setBackground(getGradientBg());
                this.D3.setCursorVisible(false);
                this.O3.animate().translationY(0.0f).setDuration(200L).start();
                this.C3.animate().translationY(0.0f).setDuration(200L).start();
                this.F3.animate().translationY(0.0f).setDuration(200L).start();
                this.J3.animate().translationY(0.0f).setDuration(200L).start();
                if (this.C3.getHeight() < this.N4) {
                    ValueAnimator duration = ValueAnimator.ofInt(this.C3.getHeight(), this.N4).setDuration(200L);
                    duration.addUpdateListener(new m3(this));
                    duration.start();
                    return;
                }
                return;
            }
            this.V1 = true;
            this.B3.setBackgroundColor(getContext().getResources().getColor(R.color.ajn));
            this.D3.setCursorVisible(true);
            nk.b(getContext());
            this.O3.getBottom();
            int i17 = nk.b(getContext()).y;
            this.O3.getLocationOnScreen(new int[2]);
            this.O3.animate().translationY(-((i16 - (i17 - (r5[1] + this.O3.getHeight()))) + nk.c(getContext()))).setDuration(200L).start();
            int height = (i17 - (i16 + this.O3.getHeight())) - nk.c(getContext());
            int height2 = this.C3.getHeight() + this.F3.getHeight() + lk.a(getContext(), 48);
            int iA = height - lk.a(getContext(), 52);
            this.M4 = iA;
            int i18 = this.E4;
            if (iA < i18) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "invalid maxHeightWhenKeyboard, value:%s", Integer.valueOf(iA));
                this.M4 = i18;
            }
            this.N4 = this.C3.getHeight();
            int[] iArr = new int[2];
            this.F3.getLocationOnScreen(iArr);
            int height3 = iArr[1] + this.F3.getHeight();
            if (height3 > height) {
                int iA2 = (height3 - height) + lk.a(getContext(), 16);
                if (height2 > height) {
                    int i19 = height2 - height;
                    int i26 = this.C3.getLayoutParams().height;
                    ValueAnimator duration2 = ValueAnimator.ofInt(i26, (i26 - i19) - lk.a(getContext(), 40)).setDuration(200L);
                    duration2.addUpdateListener(new n3(this));
                    duration2.start();
                }
                float f16 = -iA2;
                this.C3.animate().translationY(f16).setDuration(200L).start();
                this.F3.animate().translationY(f16).setDuration(200L).start();
                this.J3.animate().translationY(f16).setDuration(200L).start();
                return;
            }
            return;
        }
        if (!this.W1 && this.M1) {
            boolean z18 = this.f179668b2 != z16;
            this.f179668b2 = z16;
            if (i16 > 0) {
                if (this.f179672c2 != i16) {
                    this.f179672c2 = i16;
                    eo.w.m(getContext(), i16);
                    y0(i16);
                    z17 = true;
                } else {
                    z17 = false;
                }
                if (!this.V1) {
                    c1(1, true, -1);
                    this.P1 = -1;
                } else if (z17 || z18) {
                    int i27 = this.f179672c2;
                    this.U1 = i27;
                    ia iaVar = this.f179725n2;
                    I0(i27, true, 1, iaVar == null ? 0 : ((com.tencent.mm.ui.chatting.component.e9) iaVar).a());
                }
                this.V1 = true;
            } else {
                if (this.V1) {
                    int i28 = this.P1;
                    if (i28 != -1) {
                        c1(i28, true, -1);
                        this.P1 = -1;
                    } else {
                        c1(0, true, -1);
                    }
                }
                if (this.O1 == 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "keyboard not open", null);
                    c1(0, true, -1);
                }
                this.V1 = false;
            }
        }
        if (this.Q != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "notify onFooterUp(%s) for %s", Boolean.valueOf(this.V1), this.Q);
            this.Q.k(this.V1);
        }
        if (!this.V1 || (j4Var = this.D2) == null || j4Var.a() == null || this.D2.a().f315255c.a(hx4.p.class) == null) {
            return;
        }
        com.tencent.mm.ui.chatting.component.o2 o2Var = (com.tencent.mm.ui.chatting.component.o2) ((hx4.p) this.D2.a().f315255c.a(hx4.p.class));
        o2Var.i0();
        if (com.tencent.mm.sdk.platformtools.x8.K0(o2Var.f187872f) || o2Var.f187874h || com.tencent.mm.sdk.platformtools.x8.K0(o2Var.f187872f)) {
            i8Var = null;
        } else {
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", e16, "generateReferMsgInfo", new Object[0]);
            }
            if (((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).aa(o2Var.f187873g)) {
                i8Var = new com.tencent.mm.storage.i8();
                i8Var.f183488e2 = o2Var.f187873g;
                i8Var.f183489f2 = 1;
                i8Var.v1(System.nanoTime());
                rn0.q qVar = new rn0.q();
                qVar.f347423f = o2Var.f187878o;
                qVar.P1 = o2Var.f187879p;
                qVar.f347439j = o2Var.f187877n;
                qVar.f347499y = o2Var.f187880q;
                qVar.Z = o2Var.f187881r;
                qVar.f347435i = 5;
                i8Var.g1(rn0.q.t(qVar, null, null));
                i8Var.C1(1);
                i8Var.G1(o2Var.f186947d.v());
                i8Var.h1(nt0.g9.o(o2Var.f186947d.v()));
                i8Var.p1(1);
                i8Var.setType(49);
                String strAa = ((dv0.k1) ((r53.w3) bv4.n0.c(r53.w3.class))).aa(i8Var);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
                    i8Var.r3(strAa);
                }
                String str = o2Var.f187880q;
                d30.z zVar = (d30.z) bv4.n0.c(d30.z.class);
                com.tencent.mm.ui.chatting.component.n2 n2Var = new com.tencent.mm.ui.chatting.component.n2(o2Var, str, i8Var);
                ((c30.i) zVar).getClass();
                com.tencent.mm.modelimage.c2.da().a(str, false, n2Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "generateReferMsgInfo auto Generate referInfo,  referInfoKey=%s  pageUrl=%s, title=%s, desc=%s, cover=%s, msgSource=%s", o2Var.f187873g, o2Var.f187877n, o2Var.f187878o, o2Var.f187879p, o2Var.f187880q, strAa);
                o2Var.f187874h = true;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "generateReferMsgInfo do not autoGenerate referInfo, mArticleIdentity=%s", o2Var.f187873g);
                i8Var = null;
            }
        }
        if (i8Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "key board show, add biz article fake referMsgInfo", null);
            C(i8Var, null);
        }
    }

    public boolean o0() {
        return this.O1 != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "[+] onAttachedToWindow called.", null);
        super.onAttachedToWindow();
        IListener iListener = this.f179720m2;
        if (iListener != null) {
            iListener.alive();
        }
        g1();
        b0();
        y0(getKeyBordHeightPX());
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        if (eo.h.c(24)) {
            this.W1 = getIsMultiWindow();
        }
        h1();
        this.M1 = configuration.orientation == 1;
        j1();
        B(0, false, -1);
        g1();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onConfigurationChanged: %s, %s, %s", configuration, Boolean.valueOf(this.M1), Boolean.valueOf(this.W1));
        y0(getKeyBordHeightPX());
        ge3.u uVar = ge3.u.f237807s;
        if (uVar != null) {
            uVar.dismiss();
        }
        if (r05.d.A()) {
            r05.d.f341331q = oj.C();
            try {
                r05.d dVar = r05.d.f341330p;
                if (dVar != null) {
                    dVar.dismiss();
                }
            } catch (Exception unused) {
            }
            r05.d.f341330p = null;
        }
        n7 n7Var = this.f179702i2;
        if (n7Var.n()) {
            n7Var.a();
        }
        n7Var.l(n7Var.f180121c.getLineCount());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.ui.tools.z3 z3Var = this.S1;
        if (z3Var != null) {
            z3Var.d();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "[-] onDetachedFromWindow: try to call keyboardHeightProvider.close() when it was null.", null);
        }
        this.Q1 = null;
        this.R1 = false;
        IListener iListener = this.f179720m2;
        if (iListener != null) {
            iListener.dead();
        }
    }

    @Override // ai4.a
    public void onDismiss() throws Resources.NotFoundException {
        this.f179719m.j();
        this.Z1 = false;
        X0();
        f179661y5 = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        ChattingScrollLayout chattingScrollLayout;
        super.onSizeChanged(i16, i17, i18, i19);
        b0();
        com.tencent.mm.pluginsdk.ui.n1 n1Var = this.f179701i;
        if (n1Var == null || ((s65.f0) n1Var).f352428p != 0 || (chattingScrollLayout = this.Q1) == null || this.C == null) {
            return;
        }
        ((s65.f0) n1Var).b(chattingScrollLayout.getHeight(), this.f179677d2, this.C.getMeasuredHeight());
    }

    public final void p() {
        this.f179699h4.animate().translationY(0.0f).alpha(1.0f).setDuration(100L).withEndAction(new b0(this)).start();
        this.f179704i4.animate().translationY(0.0f).alpha(1.0f).setDuration(100L).start();
        this.f179708j4.animate().translationY(0.0f).setDuration(100L).start();
        this.f179712k4.animate().translationY(0.0f).setDuration(100L).start();
        if (this.Q4 < 10) {
            R0();
        } else {
            Y0();
            this.E3.h(vv4.k.NORMAL);
        }
        this.M3.setVisibility(8);
        this.D3.setVisibility(8);
        this.F3.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_voice2txt_cursor, getContext().getResources().getColor(R.color.a4)));
        this.F3.animate().translationX(0.0f).setDuration(150L).start();
        this.C3.setActivated(true);
        v();
        w();
        this.D3.requestFocus();
        this.D3.setCursorVisible(true);
    }

    public boolean p0() {
        return this.f179702i2.n();
    }

    public void q(String str, String str2, String str3) {
        LinkedList linkedList;
        i4 i4Var = this.T;
        if (i4Var.f180053e.containsKey(str)) {
            linkedList = (LinkedList) i4Var.f180053e.get(str);
        } else {
            LinkedList linkedList2 = new LinkedList();
            i4Var.f180053e.put(str, linkedList2);
            linkedList = linkedList2;
        }
        HashMap map = new HashMap(1);
        map.put(str3, str2);
        linkedList.add(map);
    }

    public boolean q0() {
        return this.D.getTag() != null && (this.D.getTag() instanceof com.tencent.mm.storage.z8) && this.C.isShown() && this.D.isShown();
    }

    public void r() {
        Button button = this.f179724n;
        if (button == null || button.getVisibility() == 8) {
            return;
        }
        if (this.f179671b5 == 0) {
            this.f179671b5 = this.f179724n.getWidth();
            this.f179675c5 = this.f179777w.getWidth();
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(this.f179671b5, this.f179675c5);
        valueAnimator.addUpdateListener(new v3(this));
        valueAnimator.addListener(new x3(this));
        valueAnimator.setDuration(150L);
        valueAnimator.start();
    }

    public boolean r0() {
        View viewFindViewById;
        DisplayCutout displayCutout;
        MMFragment mMFragment = this.B2;
        if (mMFragment == null || mMFragment.getView() == null || (viewFindViewById = this.B2.getView().findViewById(R.id.jlt)) == null) {
            return false;
        }
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        return rect.left > ((!eo.h.c(28) || (displayCutout = viewFindViewById.getRootWindowInsets().getDisplayCutout()) == null) ? 0 : displayCutout.getSafeInsetLeft());
    }

    public void s() {
        Button button = this.f179724n;
        if (button == null) {
            return;
        }
        if (this.f179671b5 == 0) {
            this.f179671b5 = button.getWidth();
            this.f179675c5 = this.f179777w.getWidth();
        }
        if (this.f179671b5 == 0) {
            try {
                this.f179724n.startAnimation(getAlphaInAnim());
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatFooter", th6, "[-] Fail to get alphaInAnim.", new Object[0]);
            }
            this.f179724n.setVisibility(0);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(this.f179675c5, this.f179671b5);
        valueAnimator.addUpdateListener(new y3(this));
        valueAnimator.setDuration(150L);
        valueAnimator.addListener(new a4(this));
        valueAnimator.start();
    }

    public boolean s0() {
        j4 j4Var = this.D2;
        if (j4Var == null || j4Var.a() == null) {
            return true;
        }
        return (((hx4.r) this.D2.a().f315255c.a(hx4.r.class)).t() || ((hx4.b0) this.D2.a().f315255c.a(hx4.b0.class)).E() || ((hx4.v) this.D2.a().f315255c.a(hx4.v.class)).s() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.D2.a().f315255c.a(hx4.g.class))).w0()) ? false : true;
    }

    public void setActivity(Activity activity) {
        this.F2 = activity;
    }

    public void setAppPanelListener(u uVar) {
        this.f179696h.setAppPanelListener(uVar);
    }

    public void setAppPanelTip(CharSequence charSequence) {
        TextView textView = this.f179771v;
        if (textView == null || this.f179696h == null) {
            return;
        }
        textView.setText(charSequence);
        if (com.tencent.mm.sdk.platformtools.x8.J0(charSequence)) {
            return;
        }
        setAppPanelTipVisible(this.f179696h.getVisibility() == 0);
    }

    public void setAppPanelTipVisible(boolean z16) {
        TextView textView = this.f179771v;
        if (textView == null) {
            return;
        }
        if (TextUtils.isEmpty(textView.getText())) {
            this.f179771v.setVisibility(8);
            return;
        }
        if (z16) {
            int height = (this.f179765u.getHeight() - getKeyBordHeightPX()) + is4.a.b(this.f179771v.getContext(), 32);
            ViewGroup.LayoutParams layoutParams = this.f179771v.getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = height;
                this.f179771v.setLayoutParams(marginLayoutParams);
            }
        }
        this.f179771v.setVisibility(z16 ? 0 : 8);
    }

    public void setAppPanelUnCertainEnterArrayList(ArrayList<x> arrayList) {
        this.f179696h.setAppPanelUnCertainEnterArrayList(arrayList);
    }

    public void setAppPanelVisible(int i16) {
        com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.ChatFooter", "setAppPanelVisible = %s", Integer.valueOf(i16));
        AppPanel appPanel = this.f179696h;
        if (appPanel != null) {
            appPanel.setVisibility(i16);
        }
        setAppPanelTipVisible(i16 == 0);
    }

    public void setAtSomebody(String str) {
        this.T.f180050b = str;
    }

    public void setBottomPanelVisibility(int i16) throws Resources.NotFoundException {
        if (i16 == 0) {
            this.f179765u.setVisibility(i16);
        } else {
            f0(true);
        }
        j4 j4Var = this.D2;
        if (j4Var == null || j4Var.a() == null || this.D2.a().f315255c.a(ym.i.class) == null) {
            return;
        }
        Iterator it = ((com.tencent.mm.ui.chatting.component.k3) ((ym.i) this.D2.a().f315255c.a(ym.i.class))).f187638d.iterator();
        while (it.hasNext()) {
            ((ym.h) it.next()).A(i16);
        }
    }

    public void setChangeIdentityLayoutEnable(String str) {
        ViewGroup viewGroup = this.f179742q1;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            this.f179742q1.setOnClickListener(new u3(this, str));
        }
    }

    public void setDefaultSmileyByDetail(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        if (this.f179686f == null) {
            m0();
        }
        this.f179686f.setDefaultEmojiByDetail(str);
    }

    public void setEditTextOnDragListener(View.OnDragListener onDragListener) {
        this.f179719m.setOnDragListener(onDragListener);
    }

    public void setExitType(int i16) {
        com.tencent.mm.plugin.transvoice.model.g gVar = com.tencent.mm.plugin.transvoice.model.g.f165402J;
        com.tencent.mm.plugin.transvoice.model.g.f165402J.b(i16);
    }

    public void setFooterEventListener(v4 v4Var) {
        this.Q = v4Var;
    }

    public void setFooterStatus(boolean z16) {
    }

    public void setFooterType(int i16) {
        this.B = i16;
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setFooterType(i16);
        }
    }

    public void setHint(CharSequence charSequence) {
        d55.g gVar = this.f179719m;
        if (gVar != null) {
            gVar.setHint(charSequence);
        }
    }

    public void setIOnTodoViewCallback(ia iaVar) {
        this.f179725n2 = iaVar;
    }

    public void setIOnTranslateViewController(pj pjVar) {
        this.f179743q2 = pjVar;
    }

    public void setIgnoreScroll(Boolean bool) {
        this.f179697h2 = bool.booleanValue();
    }

    public void setInputBarVisibility(int i16) {
        View view = this.f179753s;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setInputBarVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setInputBarVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setInsertPos(int i16) {
        this.T.f180052d = i16;
    }

    public void setIsMultiWindow(boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "setIsMultiWindow: %s", Boolean.valueOf(z16));
        boolean z17 = this.W1 != z16;
        this.W1 = z16;
        g1();
        if (z17) {
            y0(getKeyBordHeightPX());
            B(0, false, -1);
        }
    }

    public void setKeyboardShow(Boolean bool) {
        this.V1 = bool.booleanValue();
    }

    public void setLastContent(String str) {
        this.T.f180049a = str;
    }

    public void setLastText(String str) {
        K0(str, -1, true);
    }

    public void setLbsMode(boolean z16) {
        this.V = z16;
    }

    public void setMode(int i16) throws Resources.NotFoundException {
        L0(i16, true);
    }

    public void setMsgQuoteRlVisibility(int i16) {
        this.D.setVisibility(i16);
        z0(Boolean.TRUE);
    }

    public void setNeedShowVKBWhenResume(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "setNeedShowVKBWhenResume [%b]", Boolean.valueOf(z16));
        this.f179768u3 = z16;
    }

    public void setOnEditFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f179719m.setOnFocusChangeListener(onFocusChangeListener);
    }

    public void setOnFooterPanelSwitchListener(o4 o4Var) {
        this.S = o4Var;
    }

    public void setOnFooterSwitchListener(p4 p4Var) {
        this.R = p4Var;
        if (p4Var == null) {
            return;
        }
        View viewFindViewById = findViewById(R.id.bpf);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setOnFooterSwitchListener", "(Lcom/tencent/mm/pluginsdk/ui/chat/ChatFooter$OnFooterSwitchListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setOnFooterSwitchListener", "(Lcom/tencent/mm/pluginsdk/ui/chat/ChatFooter$OnFooterSwitchListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new c3(this));
    }

    public void setRecordNormalWording(String str) {
        TextView textView;
        if (str == null || (textView = this.A1) == null) {
            return;
        }
        textView.setText(str);
    }

    public void setSetTolastCustomPage(boolean z16) {
    }

    public void setSmileyPanelCallback(u5 u5Var) {
        this.f179739p4 = u5Var;
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setCallback(u5Var);
        }
    }

    public void setSmileyPanelCallback2(i8 i8Var) {
        ((c9) this.N).f179935g = i8Var;
    }

    public void setSupportPasteImg(boolean z16) {
        this.f179754s1 = z16;
    }

    public void setSwitchButtonMode(int i16) {
        if (i16 == this.R4) {
            return;
        }
        this.R4 = i16;
        ImageView imageView = (ImageView) findViewById(R.id.ntc);
        ImageView imageView2 = (ImageView) findViewById(R.id.kj7);
        if (this.R4 == 1) {
            imageView.setVisibility(8);
            imageView2.setVisibility(0);
        } else {
            imageView.setVisibility(0);
            imageView2.setVisibility(8);
        }
    }

    public void setTipsShowCallback(k4 k4Var) {
        this.f179767u2 = k4Var;
    }

    public void setToSendTextColor(boolean z16) {
        if (!eo.h.c(11)) {
            if (z16) {
                this.f179719m.setTextColor(getResources().getColor(R.color.yi));
                return;
            } else {
                this.f179719m.setTextColor(getResources().getColor(R.color.t_));
                w0(false);
                return;
            }
        }
        if (eo.h.c(11)) {
            Message message = new Message();
            message.what = 1002;
            message.obj = Boolean.valueOf(z16);
            this.f179779w2.sendMessage(message);
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f16) {
        super.setTranslationY(f16);
        this.f179719m.f();
        n7 n7Var = this.f179702i2;
        if (n7Var.n()) {
            n7Var.u();
        }
    }

    public void setUserName(String str) {
        this.f179676d = str;
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setTalkerName(str);
        }
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = Boolean.valueOf(this.f179696h != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "setusername: %s, %s", objArr);
        if (this.f179696h != null) {
            if (nt0.b2.B(this.f179676d) || com.tencent.mm.storage.d3.K3(this.f179676d)) {
                this.f179696h.setServiceShowFlag(0);
                return;
            }
            if (nt0.b2.E(this.f179676d)) {
                this.f179696h.setServiceShowFlag(4);
            } else if (com.tencent.mm.storage.d3.E4(this.f179676d)) {
                this.f179696h.setServiceShowFlag(2);
            } else {
                this.f179696h.setServiceShowFlag(1);
            }
        }
    }

    public void setVoice2txtCountDown(int i16) {
        if (-1 == i16) {
            View view = this.X2;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoice2txtCountDown", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoice2txtCountDown", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.Z2.setVisibility(8);
            return;
        }
        if (i16 < 0 || i16 >= 10) {
            return;
        }
        if (8 == this.Z2.getVisibility()) {
            View view2 = this.X2;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoice2txtCountDown", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "setVoice2txtCountDown", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.Z2.setVisibility(0);
        }
        ImageView imageView = this.Z2;
        if (imageView != null) {
            imageView.setImageResource(this.D4[i16]);
        }
    }

    public void setVoiceInputShowCallback(l4 l4Var) {
        this.f179773v2 = l4Var;
    }

    public void setVoiceReactArea(int i16) {
        if (this.f179774v3) {
            setNewVoice2TxtCountDown(i16);
            return;
        }
        if (i16 < 10) {
            if (this.H1) {
                setVoice2txtCountDown(i16);
            } else if (-1 == i16) {
                setRecordNormalWording(getResources().getString(R.string.az_));
            } else {
                setRecordNormalWording(getResources().getQuantityString(R.plurals.c, i16, Integer.valueOf(i16)));
            }
        }
    }

    public void setWordCountLimit(int i16) {
        this.f179729o = (TextView) this.f179681e.findViewById(R.id.bs5);
        this.f179719m.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i16)});
    }

    public void t(View view) throws Resources.NotFoundException {
        String strD;
        v4 v4Var = this.Q;
        if (v4Var != null) {
            v4Var.b(view);
        }
        Integer numValueOf = Integer.valueOf(this.f179696h.getVisibility());
        ChatFooterBottom chatFooterBottom = this.f179765u;
        int i16 = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "click attach btn: %s, %s", numValueOf, Boolean.valueOf(chatFooterBottom.f179811d || chatFooterBottom.getVisibility() != 0));
        if (this.O1 == 3) {
            if (this.G1 == 1) {
                X0();
                return;
            } else {
                f0(true);
                return;
            }
        }
        B(3, true, (view == null || view.getTag() == null) ? -1 : ((Integer) view.getTag()).intValue());
        t9 t9Var = this.f179691g;
        if (t9Var != null && t9Var.getVisibility() == 0 && this.K1) {
            this.f179691g.setVisibility(8);
            this.K1 = false;
            this.f179691g.n();
        }
        com.tencent.mm.pluginsdk.model.app.o5 o5VarC = com.tencent.mm.pluginsdk.model.app.o5.c();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        o5VarC.getClass();
        if (rg0.j1.a() && context != null) {
            try {
                strD = ho.m.a().d("ShowAPPSuggestion");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SuggestionAppListLogic", "exception in getSuggestionAppList, %s", e16.getMessage());
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(strD) || Integer.valueOf(strD).intValue() != 1) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SuggestionAppListLogic", "cfgShowAppSuggestion %s, return", strD);
            } else if (o5VarC.f178761a) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SuggestionAppListLogic", "SuggestionApp is Loading", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SuggestionAppListLogic", "getSuggestionAppList", null);
                o5VarC.f178761a = true;
                if (System.currentTimeMillis() - o5VarC.f178765e < 43200000) {
                    o5VarC.f178761a = false;
                } else {
                    rg0.j1.i();
                    o5VarC.f178765e = rg0.j1.u().d().s(352275, 0L);
                    if (System.currentTimeMillis() - o5VarC.f178765e < 43200000) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SuggestionAppListLogic", "not now sp", null);
                        o5VarC.f178761a = false;
                    } else {
                        if (o5VarC.f178763c == null) {
                            o5VarC.f178763c = com.tencent.mm.sdk.platformtools.k2.n(context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), context);
                        }
                        com.tencent.mm.pluginsdk.model.app.u3 u3Var = new com.tencent.mm.pluginsdk.model.app.u3(3, 0, 20, o5VarC.f178763c, new LinkedList());
                        qd3.p.fa().getClass();
                        rg0.j1.n().f345592b.g(new com.tencent.mm.pluginsdk.model.app.q3(4, u3Var));
                    }
                }
            }
        }
        com.tencent.mm.pluginsdk.model.app.o5.c().d(com.tencent.mm.sdk.platformtools.a3.f181960a);
        ((ux.s0) ((ox.s1) bv4.n0.c(ox.s1.class))).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        wx.g gVar = wx.g.f417809a;
        String strValueOf = String.valueOf(jCurrentTimeMillis);
        gVar.getClass();
        kotlin.jvm.internal.o.g(strValueOf, "<set-?>");
        wx.g.f417812d.c(gVar, wx.g.f417810b[1], strValueOf);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftReportService", "gen chat_session_id: " + gVar.a(), null);
        gVar.a();
        if (com.tencent.mm.storage.d3.A4(this.O2)) {
            String str = this.O2;
            if (nt0.b2.R(str)) {
                i16 = 2;
            } else if (nt0.b2.T(str)) {
                i16 = 1;
            }
            ChatRoomToolPanelOperateLogStruct chatRoomToolPanelOperateLogStruct = new ChatRoomToolPanelOperateLogStruct();
            chatRoomToolPanelOperateLogStruct.f52934d = chatRoomToolPanelOperateLogStruct.b("roomusrname", str, true);
            chatRoomToolPanelOperateLogStruct.f52935e = 1L;
            chatRoomToolPanelOperateLogStruct.f52938h = i16;
            chatRoomToolPanelOperateLogStruct.k();
        }
    }

    public boolean t0() {
        j4 j4Var = this.D2;
        if (j4Var == null || j4Var.a() == null) {
            return true;
        }
        return (((hx4.r) this.D2.a().f315255c.a(hx4.r.class)).t() || ((hx4.b0) this.D2.a().f315255c.a(hx4.b0.class)).E() || ((hx4.v) this.D2.a().f315255c.a(hx4.v.class)).s() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.D2.a().f315255c.a(hx4.g.class))).w0()) ? false : true;
    }

    public void u(j4 j4Var) {
        this.D2 = j4Var;
        ix2.f1 f1Var = new ix2.f1(getContext(), this.D2.e(), new n1(this));
        this.P = f1Var;
        f1Var.f274923u = this.f179755s2;
        hx4.w wVar = (hx4.w) this.D2.a().f315255c.a(hx4.w.class);
        ((com.tencent.mm.ui.chatting.adapter.k) wVar).f186782q1 = this.R2;
        this.f179719m.getSizeAnimController().b(wVar);
        j4 j4Var2 = this.D2;
        if (j4Var2 == null || j4Var2.a() == null) {
            return;
        }
        ((kk) ((hx4.c2) this.D2.a().f315255c.a(hx4.c2.class))).m0().f274858k = wVar;
    }

    public void u0() throws Resources.NotFoundException {
        t9 t9Var;
        tw4.d5 d5Var;
        EditText editText;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onPause", null);
        this.N1 = false;
        if (this.T1 == 48 && this.O1 == 1 && !this.f179697h2) {
            this.V1 = false;
            c1(0, true, -1);
        }
        h0();
        if (this.f179774v3 && this.V1 && (d5Var = this.f179799z3) != null && d5Var.isShowing() && (editText = this.D3) != null) {
            editText.clearFocus();
        }
        com.tencent.mm.ui.tools.z3 z3Var = this.S1;
        if (z3Var != null) {
            z3Var.d();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "[-] onPause: try to call keyboardHeightProvider.close() when it was null.", null);
        }
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.h();
        }
        if (this.K1 && (t9Var = this.f179691g) != null) {
            t9Var.j();
        }
        v4 v4Var = this.Q;
        if (v4Var != null) {
            v4Var.onPause();
        }
        r7 r7Var = this.N;
        if (r7Var != null) {
            ((c9) r7Var).d();
        }
        tw4.d5 d5Var2 = this.f179778w1;
        if (d5Var2 != null && d5Var2.isShowing()) {
            this.f179778w1.dismiss();
        }
        g0();
        this.f179719m.onPause();
        this.f179789x5.dead();
        a60.h hVar = (a60.h) ((y50.i0) bv4.n0.c(y50.i0.class));
        StringBuilder sb6 = new StringBuilder("onExitChat, job:");
        sb6.append(hVar.f1375p);
        sb6.append(" isActive:");
        kotlinx.coroutines.q2 q2Var = hVar.f1375p;
        sb6.append(q2Var != null ? Boolean.valueOf(((kotlinx.coroutines.a) q2Var).a()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(hVar.f1366d, sb6.toString(), null);
        kotlinx.coroutines.q2 q2Var2 = hVar.f1375p;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        g4.o1.n(this.f179719m.view(), o15.d.f315955b, null);
    }

    public final void v() {
        int i16;
        int i17;
        int width = this.C3.getWidth();
        int height = this.C3.getHeight();
        int iOrdinal = this.f179705i5.ordinal();
        if (iOrdinal == 0) {
            i16 = this.P4;
            i17 = this.O4;
        } else if (iOrdinal == 1) {
            i17 = this.O4;
            i16 = this.G4;
        } else if (iOrdinal != 2) {
            i17 = 0;
            i16 = 0;
        } else {
            i17 = this.K4;
            i16 = this.F4;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "beginWidth:%s, endWidth:%s, beginHeight:%s, endHeight:%s", Integer.valueOf(width), Integer.valueOf(i16), Integer.valueOf(height), Integer.valueOf(i17));
        ValueAnimator duration = ValueAnimator.ofInt(width, i16).setDuration(200L);
        duration.addUpdateListener(new e4(this));
        ValueAnimator duration2 = ValueAnimator.ofInt(height, i17).setDuration(200L);
        duration2.addUpdateListener(new f4(this));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, duration2);
        animatorSet.start();
    }

    public void v0(Context context, Activity activity) throws Resources.NotFoundException {
        j4 j4Var;
        y4 y4Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onResume: %s, %s", Boolean.valueOf(com.tencent.mm.sdk.platformtools.d2.j(context)), Integer.valueOf(getContext().getResources().getConfiguration().orientation));
        this.N1 = true;
        this.C2 = activity;
        if (this.T1 == 48 && this.O1 == 1 && !this.f179697h2) {
            this.V1 = false;
            c1(0, false, -1);
        }
        this.M1 = getContext().getResources().getConfiguration().orientation == 1 || com.tencent.mm.sdk.platformtools.d2.j(context);
        if (eo.h.c(24)) {
            this.W1 = getIsMultiWindow();
        }
        j1();
        g1();
        f1();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "registerMediaReceive!!", null);
        o15.d dVar = new o15.d();
        dVar.f315956a = new c1(this, context);
        g4.o1.n(this.f179719m.view(), o15.d.f315955b, dVar);
        if (com.tencent.mm.pluginsdk.model.app.o5.c().f178767g) {
            com.tencent.mm.pluginsdk.model.app.o5.c().d(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        ChatFooterPanel chatFooterPanel = this.f179686f;
        if (chatFooterPanel != null) {
            chatFooterPanel.setShowSend(this.f179798z2);
            ChatFooterBottom chatFooterBottom = this.f179765u;
            if (!(chatFooterBottom.f179811d || chatFooterBottom.getVisibility() != 0)) {
                this.f179686f.i();
            }
            if (com.tencent.mm.storage.d3.G3(this.f179676d)) {
                this.f179686f.setShowSmiley(true);
                boolean z16 = (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).Ia(this.f179676d) & 2048) > 0;
                this.f179686f.setShowSearch(z16);
                this.f179686f.o(z16, z16);
                this.f179686f.setShowStore(z16);
                this.f179686f.p(z16, z16);
                this.f179686f.setShowGame(false);
            } else {
                this.f179686f.setShowSearch(true);
            }
        }
        boolean z17 = this.f179798z2;
        if (!z17 && this.I1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "jacks chatting footer disable enter button send", null);
            this.I1 = false;
            this.f179719m.setImeOptions(0);
            d55.g gVar = this.f179719m;
            gVar.setInputType(gVar.getInputType() | 64);
        } else if (z17 && !this.I1) {
            Z();
        }
        y0(getKeyBordHeightPX());
        AppPanel appPanel = this.f179696h;
        if (appPanel != null) {
            appPanel.f179648n = context;
        }
        this.M.f179881k = false;
        if (!this.K1) {
            View viewFindViewById = this.f179681e.findViewById(R.id.bqn);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "sendAreaVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "sendAreaVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        a0();
        v4 v4Var = this.Q;
        if (v4Var != null) {
            v4Var.onResume();
        }
        post(new w3(this));
        ChattingScrollLayout chattingScrollLayout = this.Q1;
        if (chattingScrollLayout != null && (j4Var = this.D2) != null && (y4Var = (y4) j4Var.a().f315255c.a(hx4.h0.class)) != null) {
            LinkedList linkedList = (LinkedList) chattingScrollLayout.f179823r;
            if (!linkedList.contains(y4Var)) {
                linkedList.add(y4Var);
            }
        }
        this.f179789x5.alive();
    }

    public final void w() {
        float translationX = this.C3.getTranslationX();
        int iOrdinal = this.f179705i5.ordinal();
        float f16 = 0.0f;
        if (iOrdinal != 0 && iOrdinal == 1) {
            f16 = -((nk.b(getContext()).x / 2) - lk.a(getContext(), 76));
        }
        ValueAnimator duration = ValueAnimator.ofFloat(translationX, f16).setDuration(200L);
        duration.addUpdateListener(new g4(this));
        duration.start();
    }

    public void w0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "pureForcusEdtChange: %s, %s", Boolean.valueOf(z16), this.f179719m);
        d55.g gVar = this.f179719m;
        if (gVar == null) {
            return;
        }
        if (z16) {
            gVar.j();
        } else {
            gVar.clearFocus();
        }
    }

    public final void x(boolean z16) {
        ValueAnimator duration = ValueAnimator.ofInt(this.C3.getHeight(), this.K4 + (z16 ? lk.a(getContext(), 20) : 0)).setDuration(200L);
        duration.addUpdateListener(new c4(this));
        duration.start();
    }

    public void x0(int i16) {
        k4 k4Var;
        this.G1 = i16;
        if (i16 == 1) {
            this.f179734p.setVisibility(8);
            W0(true);
            i1(R.drawable.o3);
        } else {
            if (i16 != 2) {
                return;
            }
            this.f179734p.setVisibility(0);
            W0(false);
            g0();
            i1(R.drawable.o2);
            if (!nt0.w1.I().booleanValue() || (k4Var = this.f179767u2) == null) {
                return;
            }
            ((li) k4Var).f187750a.i0(Boolean.TRUE, Boolean.FALSE);
        }
    }

    public final void y(boolean z16) {
        ImageButton imageButton;
        this.K2 = z16;
        Button button = this.f179724n;
        if (button == null || (imageButton = this.f179777w) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "canSend:%B, return sendBtn == null || mAttachButton == null", Boolean.valueOf(z16));
            return;
        }
        if (this.f179798z2 || this.A2) {
            if (imageButton.getVisibility() == 0 || com.tencent.mm.storage.d3.G3(this.f179676d)) {
                return;
            }
            this.f179777w.setVisibility(0);
            return;
        }
        if (button.getVisibility() == 0 && z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "canSend true ! sendBtn is visible" + getEditingLength(), null);
            return;
        }
        if (this.f179777w.getVisibility() == 0 && !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "canSend false ! AttachButton is visible", null);
            return;
        }
        if (z16) {
            s();
            try {
                this.f179777w.startAnimation(getAlphaOutAnim());
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatFooter", th6, "[-] Fail to get alphaOutAnim.", new Object[0]);
            }
            this.f179777w.setVisibility(8);
            Q0(false);
        } else {
            try {
                this.f179777w.startAnimation(getAlphaInAnim());
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatFooter", th7, "[-] Fail to get alphaInAnim.", new Object[0]);
            }
            if (!this.V && !this.L1) {
                this.f179777w.setVisibility(0);
                Q0(true);
            }
            r();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "jacks canSend:" + z16 + getEditingLength(), null);
        this.f179724n.getParent().requestLayout();
    }

    public final void y0(int i16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "[refreshBottomHeight] keyborPx:%d", Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.d2.f182024c = false;
        int iH = (com.tencent.mm.storage.d3.d4(this.f179676d) || com.tencent.mm.storage.d3.e4(this.f179676d)) ? com.tencent.mm.sdk.platformtools.d2.h(getContext(), i16, 43) : com.tencent.mm.sdk.platformtools.d2.i(getContext(), i16, this.W1);
        int iA = y9.a(getContext());
        if (!this.M1 || this.W1) {
            this.f179682e2 = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        } else {
            this.f179682e2 = iH;
        }
        int iMax = Math.max(iA, this.f179682e2);
        this.f179687f2 = iMax;
        if (iMax != this.f179677d2) {
            this.f179677d2 = iMax;
        }
        if (this.f179701i != null) {
            b0();
            ChattingScrollLayout chattingScrollLayout = this.Q1;
            if (chattingScrollLayout != null) {
                ((s65.f0) this.f179701i).b(chattingScrollLayout.getHeight(), iMax, this.C.getMeasuredHeight());
                if (((s65.f0) this.f179701i).c()) {
                    this.f179677d2 += ((s65.f0) this.f179701i).f352428p;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "refreshBottomHeight: %s, %s, %s, %s, %s", Boolean.valueOf(this.M1), Boolean.valueOf(this.W1), Integer.valueOf(this.f179682e2), Integer.valueOf(this.f179677d2), Boolean.valueOf(com.tencent.mm.sdk.platformtools.d2.j(getContext())));
        ViewGroup.LayoutParams layoutParams = this.f179765u.getLayoutParams();
        if (layoutParams != null) {
            int i17 = layoutParams.height;
            int i18 = this.f179677d2;
            if (i17 != i18) {
                layoutParams.height = i18;
                this.f179765u.setLayoutParams(layoutParams);
                this.f179765u.requestLayout();
            }
        }
        if (this.R1) {
            int i19 = -this.f179677d2;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i19) {
                marginLayoutParams.bottomMargin = i19;
                setLayoutParams(marginLayoutParams);
            }
        }
        AppPanel appPanel = this.f179696h;
        if (appPanel != null) {
            appPanel.setPortHeighPx(this.f179682e2);
            AppPanel appPanel2 = this.f179696h;
            appPanel2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppPanel", "[forceRefreshSize]", null);
            appPanel2.q();
        }
        if (this.f179691g != null) {
            int height = this.f179682e2 + this.f179753s.getHeight() + this.f179759t.getHeight();
            ViewGroup.LayoutParams layoutParams2 = this.f179691g.getLayoutParams();
            if (layoutParams2 == null || layoutParams2.height == height) {
                return;
            }
            layoutParams2.height = height;
            this.f179691g.setLayoutParams(layoutParams2);
        }
    }

    public void z(String str) {
        j4 j4Var;
        ix2.f1 f1Var = this.P;
        if (f1Var == null || this.f179724n == null || (j4Var = this.D2) == null) {
            return;
        }
        String strC = j4Var.c();
        Button button = this.f179724n;
        f1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.groupsolitaire.SuggestSolitatireTips", "checkIfShow supportAnalyze:%s supportShow:%s", Boolean.valueOf(((dx2.e) ((r53.g3) bv4.n0.c(r53.g3.class))).aa(strC)), Boolean.valueOf(((dx2.e) ((r53.g3) bv4.n0.c(r53.g3.class))).da(strC)));
        f1Var.f274925w = button;
        f1Var.f274924v = str;
        if (((dx2.e) ((r53.g3) bv4.n0.c(r53.g3.class))).aa(strC)) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !str.equals(f1Var.f274912j)) {
                ((rd5.t0) rd5.t0.f344539d).A("GroupSolitaireCheck");
                str = str.replaceAll(String.valueOf('\u200b'), "");
                try {
                    str = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).aa(str);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.groupsolitaire.SuggestSolitatireTips", "checkIfShow() emojiSoftBank2Unicode %s %s", e16.getClass().getSimpleName(), e16.getMessage());
                }
                ix2.b1 b1Var = f1Var.f274921s;
                b1Var.f274893g = str;
                b1Var.f274894h = f1Var.f274913k;
                ((rd5.t0) rd5.t0.f344539d).k(f1Var.f274921s, 500L, "GroupSolitaireCheck");
                if (com.tencent.mm.sdk.platformtools.x8.K0(f1Var.f274912j)) {
                    ix2.c1 c1Var = f1Var.f274922t;
                    c1Var.f274893g = str;
                    c1Var.f274894h = f1Var.f274913k;
                    ((rd5.t0) rd5.t0.f344539d).k(f1Var.f274922t, 500L, "GroupSolitaireCopyCheck");
                }
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                f1Var.a();
            }
            f1Var.f274912j = str;
            f1Var.f274913k = strC;
        }
    }

    public void z0(Boolean bool) {
        if (this.D.getVisibility() != 8) {
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$$f
                @Override // java.lang.Runnable
                public final void run() {
                    ChatFooter chatFooter = this.f179807d;
                    View view = chatFooter.F;
                    if (view == null) {
                        return;
                    }
                    float x16 = view.getX();
                    int measuredWidth = chatFooter.F.getMeasuredWidth();
                    int dimensionPixelSize = chatFooter.getResources().getDimensionPixelSize(R.dimen.dv) + ((int) x16);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) chatFooter.D.getLayoutParams();
                    marginLayoutParams.width = measuredWidth - (chatFooter.getResources().getDimensionPixelSize(R.dimen.dv) * 2);
                    marginLayoutParams.leftMargin = dimensionPixelSize;
                    chatFooter.D.setLayoutParams(marginLayoutParams);
                    int i16 = marginLayoutParams.width;
                    boolean z16 = chatFooter.H.getVisibility() != 8;
                    int i17 = chatFooter.T4;
                    int i18 = (i16 - i17) - ((chatFooter.U4 + i17) + i17);
                    if (z16) {
                        i18 = (i18 - chatFooter.W4) - chatFooter.V4;
                    }
                    chatFooter.G.setMaxWidth(i18);
                }
            };
            if (!bool.booleanValue()) {
                runnable.run();
                return;
            }
            View view = this.F;
            if (view != null) {
                view.post(runnable);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatFooter", "inputContainerWrapper null, skip", null);
            }
        }
    }

    public ChatFooter(final Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        ImageButton imageButton;
        super(context, attributeSet);
        this.f179681e = null;
        this.f179719m = null;
        this.f179724n = null;
        this.f179729o = null;
        this.R = null;
        this.S = null;
        this.T = new i4(null);
        this.U = false;
        this.V = false;
        this.W = false;
        this.f179735p0 = false;
        this.f179784x0 = false;
        this.f179791y0 = null;
        this.f179754s1 = true;
        this.f179760t1 = false;
        this.f179766u1 = new LinkedList();
        this.f179772v1 = (o50.e) bv4.n0.c(o50.e.class);
        this.I1 = false;
        this.J1 = false;
        this.K1 = false;
        this.L1 = false;
        this.M1 = true;
        this.N1 = false;
        this.O1 = 0;
        this.P1 = -1;
        this.U1 = 0;
        this.V1 = false;
        this.W1 = false;
        this.X1 = false;
        this.Y1 = true;
        this.Z1 = false;
        this.f179664a2 = 0;
        this.f179668b2 = false;
        this.f179697h2 = false;
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        this.f179710k2 = es2.n.k(73);
        ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
        this.f179715l2 = es2.n.k(73);
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f179720m2 = new IListener<OPPOFloatWindowModeChangedEvent>(b0Var) { // from class: com.tencent.mm.pluginsdk.ui.chat.ChatFooter.1
            public AnonymousClass1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -553854139;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OPPOFloatWindowModeChangedEvent oPPOFloatWindowModeChangedEvent = (OPPOFloatWindowModeChangedEvent) iEvent;
                ChatFooter chatFooter = ChatFooter.this;
                boolean z16 = chatFooter.X1;
                boolean z17 = oPPOFloatWindowModeChangedEvent.f51901g.f212326a;
                if (z16 == z17) {
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "MultiWindowModeChanged: %b", Boolean.valueOf(z17));
                chatFooter.X1 = oPPOFloatWindowModeChangedEvent.f51901g.f212326a;
                return false;
            }
        };
        this.f179725n2 = null;
        this.f179730o2 = new i1(this);
        this.f179737p2 = null;
        this.f179743q2 = null;
        this.f179749r2 = new u1(this);
        this.f179755s2 = new g2(this);
        this.f179761t2 = new AndroidChatInputStruct();
        q2 q2Var = new q2(this);
        this.f179779w2 = new b3(this);
        this.f179786x2 = "";
        this.f179793y2 = new l3(this);
        this.f179798z2 = false;
        this.A2 = false;
        this.E2 = false;
        this.I2 = new Animation[]{null};
        this.J2 = new Animation[]{null};
        this.K2 = false;
        m0 m0Var = new m0(this);
        this.L2 = m0Var;
        n0 n0Var = new n0(this);
        this.M2 = n0Var;
        this.P2 = false;
        this.Q2 = false;
        this.R2 = new q1(this);
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_is_remove_send_msg_compact_code_and, 1) == 1;
        this.S2 = z16;
        this.f179744q3 = com.tencent.mm.plugin.transvoice.model.g.f165402J;
        this.f179750r3 = 0L;
        this.f179756s3 = s4.MODE_INVALID;
        this.f179762t3 = t4.MODE_INVALID;
        this.f179768u3 = false;
        this.f179774v3 = true;
        this.f179780w3 = false;
        this.f179787x3 = false;
        this.f179794y3 = 0.5f;
        this.f179727n4 = true;
        this.f179732o4 = false;
        this.f179745q4 = new z1(this);
        this.f179751r4 = new a2(this);
        this.f179757s4 = new b2(this);
        this.f179763t4 = new f2(this);
        this.f179775v4 = 0;
        this.f179781w4 = 1;
        this.f179788x4 = new h2(this);
        ValueAnimator duration = ValueAnimator.ofInt(250, 1200).setDuration(200L);
        this.f179795y4 = duration;
        ValueAnimator duration2 = ValueAnimator.ofInt(40, 1200).setDuration(200L);
        this.f179800z4 = duration2;
        ValueAnimator duration3 = ValueAnimator.ofInt(72, 0).setDuration(200L);
        this.A4 = duration3;
        ValueAnimator duration4 = ValueAnimator.ofInt(22, 0).setDuration(200L);
        this.B4 = duration4;
        ValueAnimator duration5 = ValueAnimator.ofInt(8, 0).setDuration(200L);
        this.C4 = duration5;
        z2 z2Var = new z2(this);
        this.D4 = new int[]{R.raw.count_down_0, R.raw.count_down_1, R.raw.count_down_2, R.raw.count_down_3, R.raw.count_down_4, R.raw.count_down_5, R.raw.count_down_6, R.raw.count_down_7, R.raw.count_down_8, R.raw.count_down_9};
        this.E4 = lk.a(getContext(), 94);
        boolean z17 = z16;
        this.F4 = nk.b(getContext()).x - lk.a(getContext(), 32);
        this.G4 = lk.a(getContext(), 92);
        this.H4 = Math.min(lk.a(getContext(), km.f31538e), nk.b(getContext()).x - lk.a(getContext(), 32));
        this.I4 = lk.a(getContext(), 176);
        this.J4 = lk.a(getContext(), 160) / 50.0f;
        this.K4 = lk.a(getContext(), 94);
        this.L4 = 0;
        this.M4 = 0;
        this.N4 = 0;
        this.O4 = 0;
        this.P4 = lk.a(getContext(), 176);
        this.Q4 = 60;
        this.R4 = 0;
        this.S4 = false;
        this.T4 = getResources().getDimensionPixelSize(R.dimen.c9);
        this.U4 = getResources().getDimensionPixelSize(R.dimen.cn);
        this.V4 = getResources().getDimensionPixelSize(R.dimen.cb);
        this.W4 = getResources().getDimensionPixelSize(R.dimen.d7);
        this.X4 = new q3(this);
        this.Y4 = false;
        this.Z4 = 0;
        this.f179667a5 = false;
        this.f179671b5 = lk.e(getContext(), R.dimen.ae);
        this.f179675c5 = lk.e(getContext(), R.dimen.d7);
        this.f179680d5 = lk.a(getContext(), 25);
        this.f179685e5 = lk.a(getContext(), 55);
        lk.a(getContext(), 50);
        this.f179690f5 = new b4(this);
        this.f179695g5 = lk.a(getContext(), 12);
        this.f179700h5 = lk.a(getContext(), 72);
        lk.a(getContext(), 25);
        m4 m4Var = m4.MODE_VOICE;
        this.f179705i5 = m4Var;
        this.f179709j5 = m4Var;
        this.f179713k5 = new HashMap();
        this.f179718l5 = new HashMap();
        this.f179723m5 = new HashMap();
        this.f179740p5 = false;
        this.f179752r5 = new jw0.d();
        this.f179758s5 = new ArrayList();
        this.f179776v5 = false;
        this.f179782w5 = 1;
        this.f179789x5 = new AnonymousClass108(b0Var2);
        System.currentTimeMillis();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261575e);
            this.E2 = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.F1 = (InputMethodManager) context.getSystemService("input_method");
        this.f179681e = View.inflate(context, R.layout.t8, this);
        d55.g gVar = (d55.g) findViewById(R.id.bkk);
        this.f179719m = gVar;
        t05.c cVar = t05.c.f360109a;
        View view = gVar.view();
        kotlin.jvm.internal.o.g(view, "view");
        cVar.b(view, 1);
        this.f179719m.b(((com.tencent.mm.plugin.websearch.t0) bv4.n0.c(com.tencent.mm.plugin.websearch.t0.class)).Ka());
        this.f179719m.setImeSendImageCallback(new o0(this));
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3((Activity) getContext());
        this.S1 = z3Var;
        z3Var.f197543b = this;
        if (oj.w()) {
            this.f179719m.setImeOptions(268435456);
        }
        d55.h hVarG = d55.h.g(this.f179719m);
        int iO = rg0.j1.a() ? com.tencent.mm.sdk.platformtools.x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("InputLimitSessionTextMsg"), 8192) : 8192;
        hVarG.f1004f = 0;
        hVarG.f1003e = iO * 2;
        hVarG.d(new p0(this));
        this.f179719m.getInputExtras(true).putBoolean("IS_CHAT_EDITOR", true);
        this.f179719m.a(((com.tencent.mm.plugin.websearch.t0) ((mh4.t0) bv4.n0.c(mh4.t0.class))).Ia(), com.tencent.mm.sdk.platformtools.k2.f(context), new e1(this, context), new g1(this));
        this.f179719m.setKeyCodeEnterListener(new h1(this));
        this.f179719m.addTextChangedListener(new j1(this));
        ai4.l lVar = f179661y5;
        if (lVar != null) {
            lVar.dismiss();
            f179661y5 = null;
        }
        this.f179719m.getSizeAnimController().a(true);
        this.f179719m.addOnLayoutChangeListener(new k1(this));
        h8 seqAutoCompleteHelper = getSeqAutoCompleteHelper();
        d55.g edt = this.f179719m;
        seqAutoCompleteHelper.getClass();
        kotlin.jvm.internal.o.g(edt, "edt");
        edt.setOnKeyListener(new g8(seqAutoCompleteHelper, edt));
        this.f179719m.setOnFocusChangeListener(new q0(this));
        if (Build.VERSION.SDK_INT == 28) {
            this.f179719m.setBreakStrategy(1);
        }
        this.C = (RelativeLayout) this.f179681e.findViewById(R.id.o44);
        this.f179796z = (MaxHeightScrollView) this.f179681e.findViewById(R.id.o4q);
        k1();
        this.f179765u = (ChatFooterBottom) findViewById(R.id.bkc);
        this.f179747r = (ViewGroup) findViewById(R.id.bfp);
        this.f179753s = findViewById(R.id.bl9);
        this.f179759t = findViewById(R.id.blr);
        this.f179777w = (ImageButton) this.f179681e.findViewById(R.id.bjz);
        this.f179783x = (ImageView) this.f179681e.findViewById(R.id.bk0);
        this.f179724n = (Button) this.f179681e.findViewById(R.id.bql);
        this.D = (LinearLayout) this.f179681e.findViewById(R.id.jtw);
        this.E = this.f179681e.findViewById(R.id.skr);
        this.F = this.f179681e.findViewById(R.id.t_g);
        this.G = (TextView) this.f179681e.findViewById(R.id.jtu);
        this.f179663J = (FrameLayout) this.f179681e.findViewById(R.id.jts);
        this.H = (ImageView) this.f179681e.findViewById(R.id.jtt);
        this.I = (ImageView) this.f179681e.findViewById(R.id.jtx);
        this.K = (FrameLayout) this.f179681e.findViewById(R.id.jtv);
        this.L = this.f179681e.findViewById(R.id.tqf);
        this.f179714l1 = (ImageView) this.f179681e.findViewById(R.id.l5t);
        this.f179736p1 = (ImageView) this.f179681e.findViewById(R.id.s0y);
        this.f179742q1 = (ViewGroup) this.f179681e.findViewById(R.id.s0z);
        this.f179748r1 = (ViewGroup) this.f179681e.findViewById(R.id.c7y);
        this.f179724n.setTextSize(0, is4.a.f(context, R.dimen.iy) * is4.a.m(context));
        this.f179734p = (Button) this.f179681e.findViewById(R.id.p6x);
        this.f179741q = (WeImageButton) findViewById(R.id.bpe);
        this.K2 = false;
        if (this.G2 == null) {
            rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
            t0Var.getClass();
            this.G2 = t0Var.l(m0Var, 0L);
        }
        if (this.H2 == null) {
            rd5.t0 t0Var2 = (rd5.t0) rd5.t0.f344539d;
            t0Var2.getClass();
            this.H2 = t0Var2.l(n0Var, 0L);
        }
        if (this.f179724n == null || (imageButton = this.f179777w) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "initButtonStatus, return sendBtn == null || mAttachButton == null", null);
        } else if (this.f179798z2 || this.A2) {
            if (imageButton.getVisibility() != 0) {
                this.f179777w.setVisibility(0);
            }
        } else if (imageButton.getVisibility() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "initButtonStatus ! AttachButton is visible", null);
        } else {
            if (!this.V && !this.L1) {
                this.f179777w.setVisibility(0);
                Q0(true);
            }
            this.f179724n.setVisibility(8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "tomys initButtonStatus", null);
            this.f179724n.getParent().requestLayout();
        }
        f1();
        a8 a8Var = new a8(getContext(), getRootView(), this, new r0(this, context));
        this.M = a8Var;
        a8Var.f179882l = this;
        com.tencent.mm.feature.emoji.api.x6 x6Var = (com.tencent.mm.feature.emoji.api.x6) bv4.n0.c(com.tencent.mm.feature.emoji.api.x6.class);
        Context context2 = getContext();
        View rootView = getRootView();
        View view2 = this.f179719m.view();
        ((qa) x6Var).getClass();
        c9 c9Var = new c9(context2, rootView, this, view2);
        this.N = c9Var;
        c9Var.f179936h = q2Var;
        c9Var.f179952x = o7.kChat;
        c9Var.f179947s = new q7() { // from class: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$$a
            @Override // com.tencent.mm.pluginsdk.ui.chat.q7
            public final void a(String str) {
                final ChatFooter chatFooter = this.f179801a;
                ChatFooterPanel chatFooterPanel = chatFooter.f179686f;
                int i17 = ChatFooterPanel.f179466e;
                chatFooterPanel.q(context, 5, new Runnable() { // from class: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$$g
                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        ai4.l lVar2 = ChatFooter.f179661y5;
                        ChatFooter chatFooter2 = chatFooter;
                        chatFooter2.getClass();
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatFooter", "search panel dismissed", null);
                        chatFooter2.V1 = false;
                        chatFooter2.w0(true);
                        chatFooter2.X0();
                        chatFooter2.A();
                    }
                });
            }
        };
        this.f179719m.getImeOptions();
        this.f179719m.c(new s0(this));
        this.f179719m.d(new t0(this));
        this.f179719m.setOnTouchListener(new u0(this));
        this.f179719m.setOnLongClickListener(new v0(this));
        this.f179724n.setOnClickListener(new w0(this));
        h1();
        this.f179794y3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ma(iw1.d0.clicfg_voice2txt_operation_area_adjust, 0.5f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "isNewTrans2Txt:%s, transOperationAreaFactor:%s", Boolean.valueOf(this.f179774v3), Float.valueOf(this.f179794y3));
        this.f179726n3 = new com.tencent.mm.plugin.transvoice.model.a();
        this.f179780w3 = qy1.d.g().c(new RepairerConfigVoice2TxtLLM()) == 1;
        this.f179787x3 = qy1.d.g().c(new RepairerConfigVoiceInputSwipeUp()) == 1;
        int i17 = qg.a(context).f196354a;
        this.f179734p.setOnTouchListener(new v1(this, context));
        duration.addUpdateListener(z2Var);
        duration2.addUpdateListener(z2Var);
        duration3.addUpdateListener(z2Var);
        duration4.addUpdateListener(z2Var);
        duration5.addUpdateListener(z2Var);
        int i18 = i17 / 2;
        ia4.l0 l0Var = new ia4.l0(context);
        this.f179721m3 = l0Var;
        l0Var.f268986y0 = new x1(this);
        this.f179741q.setOnClickListener(new t1(this));
        l0();
        this.f179777w.setVisibility(0);
        this.f179777w.setContentDescription(getContext().getString(R.string.axe));
        this.f179777w.setOnClickListener(new r1(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "[init] removeCompactCode:%s", Boolean.valueOf(z17));
        this.f179753s.setOnTouchListener(new x0(this));
        int i19 = ((Activity) context).getWindow().getAttributes().softInputMode & 240;
        this.T1 = i19;
        if (i19 != 16 && i19 != 48) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1062, 8);
            if (this.T1 != 16) {
                this.T1 = 48;
            }
        }
        this.f179682e2 = com.tencent.mm.sdk.platformtools.d2.g(context);
        y0(getKeyBordHeightPX());
        if (eo.h.c(24)) {
            this.W1 = getIsMultiWindow();
        }
        m0();
        this.K.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ai4.l lVar2 = ChatFooter.f179661y5;
                ChatFooter chatFooter = this.f179803d;
                chatFooter.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view3);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chatFooter, array);
                chatFooter.T0(false, true);
                ie0.a.h(chatFooter, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        this.L.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.pluginsdk.ui.chat.ChatFooter$$c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) throws Throwable {
                ai4.l lVar2 = ChatFooter.f179661y5;
                ChatFooter chatFooter = this.f179804d;
                chatFooter.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.add(view3);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", chatFooter, array);
                if (!((j73.e) chatFooter.f179772v1).Ba()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "not allow click quote yet", null);
                    ie0.a.h(chatFooter, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                try {
                    if (chatFooter.D.getTag() != null && (chatFooter.D.getTag() instanceof com.tencent.mm.storage.z8)) {
                        com.tencent.mm.storage.i8 i8Var = ((com.tencent.mm.storage.z8) chatFooter.D.getTag()).f184827a;
                        long msgId = i8Var.getMsgId();
                        String strV0 = i8Var.V0();
                        MsgQuoteItem msgQuoteItemB = zz4.g.b((com.tencent.mm.storage.z8) chatFooter.D.getTag());
                        boolean z18 = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "foot quote on click msgId:%s,current isKeyboardShow:%b,panelType is %s", Long.valueOf(msgId), Boolean.valueOf(chatFooter.V1), Integer.valueOf(chatFooter.O1));
                        if (!chatFooter.V1 && chatFooter.O1 != 1) {
                            z18 = false;
                        }
                        chatFooter.setNeedShowVKBWhenResume(z18);
                        wd.c(chatFooter.D2.a(), null, chatFooter.H.getVisibility() == 0 ? chatFooter.H : view3, msgId, strV0, msgQuoteItemB, new vd(), new ss(null, nt0.w1.s()));
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "foot quote click Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
                }
                ie0.a.h(chatFooter, "com/tencent/mm/pluginsdk/ui/chat/ChatFooter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
        if (this.E2) {
            this.f179702i2 = new d5(this, this.f179719m);
        } else {
            this.f179702i2 = new n7(this, this.f179719m);
        }
        j1();
        System.currentTimeMillis();
    }
}
