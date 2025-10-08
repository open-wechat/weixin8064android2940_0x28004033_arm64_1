package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.InputFilter;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.x6;
import com.tencent.mm.feature.emoji.qa;
import com.tencent.mm.plugin.game.autogen.chatroom.Channel;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.pluginsdk.ui.chat.c9;
import com.tencent.mm.pluginsdk.ui.chat.e5;
import com.tencent.mm.pluginsdk.ui.chat.p7;
import com.tencent.mm.pluginsdk.ui.chat.r7;
import com.tencent.mm.pluginsdk.ui.chat.t5;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMClearEditText;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class GameChatCommentFooter extends InputPanelLinearLayout implements r75.a0 {
    public static final /* synthetic */ int N = 0;
    public boolean A;
    public boolean B;
    public q2 C;
    public final Map D;
    public String E;
    public String F;
    public final p2 G;
    public boolean H;
    public Channel I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f130531J;
    public com.tencent.mm.ui.widget.dialog.o3 K;
    public boolean L;
    public final p7 M;

    /* renamed from: f, reason: collision with root package name */
    public final MMActivity f130532f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f130533g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f130534h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f130535i;

    /* renamed from: m, reason: collision with root package name */
    public MMEditText f130536m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f130537n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f130538o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f130539p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f130540q;

    /* renamed from: r, reason: collision with root package name */
    public ChatFooterPanel f130541r;

    /* renamed from: s, reason: collision with root package name */
    public r7 f130542s;

    /* renamed from: t, reason: collision with root package name */
    public int f130543t;

    /* renamed from: u, reason: collision with root package name */
    public int f130544u;

    /* renamed from: v, reason: collision with root package name */
    public int f130545v;

    /* renamed from: w, reason: collision with root package name */
    public int f130546w;

    /* renamed from: x, reason: collision with root package name */
    public int f130547x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f130548y;

    /* renamed from: z, reason: collision with root package name */
    public int f130549z;

    public GameChatCommentFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f130540q = false;
        this.f130543t = -1;
        this.f130544u = -1;
        this.f130545v = -1;
        this.f130546w = 0;
        this.f130547x = 0;
        this.f130548y = false;
        this.f130549z = 0;
        this.A = false;
        this.B = false;
        this.D = new HashMap();
        this.E = "";
        this.F = "";
        this.G = new p2(this);
        this.H = false;
        this.f130531J = false;
        this.L = false;
        this.M = new o2(this);
        this.f130532f = (MMActivity) context;
    }

    public static void c(final GameChatCommentFooter gameChatCommentFooter, String str) {
        final GameChatCommentFooter gameChatCommentFooter2;
        if (gameChatCommentFooter.L) {
            return;
        }
        if ((gameChatCommentFooter.E + "@").equals(str)) {
            gameChatCommentFooter.j(8, 1);
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(gameChatCommentFooter.getContext(), 0, 0, true, true);
            gameChatCommentFooter.K = o3Var;
            o3Var.l(new com.tencent.mm.ui.widget.dialog.m3() { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatCommentFooter$$b
                @Override // com.tencent.mm.ui.widget.dialog.m3
                public final void dismiss() {
                    int i16 = GameChatCommentFooter.N;
                    final GameChatCommentFooter gameChatCommentFooter3 = this.f130551a;
                    gameChatCommentFooter3.getClass();
                    gameChatCommentFooter3.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatCommentFooter$$c
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i17 = GameChatCommentFooter.N;
                            gameChatCommentFooter3.j(0, 1);
                        }
                    }, 200L);
                }
            });
            com.tencent.mm.ui.widget.dialog.o3 mentionSomeoneDialog = gameChatCommentFooter.K;
            Context context = gameChatCommentFooter.getContext();
            g2 g2Var = new g2(gameChatCommentFooter);
            kotlin.jvm.internal.o.g(mentionSomeoneDialog, "mentionSomeoneDialog");
            kotlin.jvm.internal.o.g(context, "context");
            MMActivity fragmentActivity = gameChatCommentFooter.f130532f;
            kotlin.jvm.internal.o.g(fragmentActivity, "fragmentActivity");
            androidx.lifecycle.c1 c1VarA = androidx.lifecycle.k1.a(fragmentActivity, null).a(pu2.x.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            pu2.x xVar = (pu2.x) c1VarA;
            long longExtra = fragmentActivity.getIntent().getLongExtra("game_report_ssid", 0L);
            long longExtra2 = fragmentActivity.getIntent().getLongExtra("game_report_sourceid", 0L);
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.f45201bg4, (ViewGroup) null, false);
            int i16 = R.id.dhv;
            MMClearEditText mMClearEditText = (MMClearEditText) q5.b.a(viewInflate, R.id.dhv);
            if (mMClearEditText != null) {
                i16 = R.id.g7q;
                FrameLayout frameLayout = (FrameLayout) q5.b.a(viewInflate, R.id.g7q);
                if (frameLayout != null) {
                    ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.hkv);
                    if (imageView != null) {
                        int i17 = R.id.f41925hx4;
                        LinearLayout linearLayout = (LinearLayout) q5.b.a(viewInflate, R.id.f41925hx4);
                        if (linearLayout != null) {
                            i17 = R.id.iip;
                            LinearLayout linearLayout2 = (LinearLayout) q5.b.a(viewInflate, R.id.iip);
                            if (linearLayout2 != null) {
                                i17 = R.id.f42987m90;
                                RecyclerView recyclerView = (RecyclerView) q5.b.a(viewInflate, R.id.f42987m90);
                                if (recyclerView != null) {
                                    LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                                    gu2.d dVar = new gu2.d(linearLayout3, mMClearEditText, frameLayout, imageView, linearLayout, linearLayout2, recyclerView);
                                    imageView.setOnClickListener(new com.tencent.mm.plugin.game.chatroom.ui.l(mentionSomeoneDialog));
                                    frameLayout.setOnClickListener(new com.tencent.mm.plugin.game.chatroom.ui.m(dVar, longExtra, longExtra2));
                                    com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
                                    fVar.e(700L, 1L, longExtra, longExtra2, null);
                                    String str2 = xVar.f330782f;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    com.tencent.mm.plugin.game.chatroom.ui.t tVar = new com.tencent.mm.plugin.game.chatroom.ui.t(str2, longExtra, longExtra2);
                                    mMClearEditText.addTextChangedListener(new com.tencent.mm.plugin.game.chatroom.ui.n(xVar, tVar));
                                    tVar.f130460h = g2Var;
                                    recyclerView.setLayoutManager(new LinearLayoutManager(context));
                                    recyclerView.setAdapter(tVar);
                                    kotlinx.coroutines.l.d(androidx.lifecycle.d1.a(xVar), (th5.l) xVar.f330787n.getValue(), null, new pu2.s(xVar, null), 2, null);
                                    xVar.f330780d.observe(fragmentActivity, new com.tencent.mm.plugin.game.chatroom.ui.o(tVar));
                                    xVar.f330781e.observe(fragmentActivity, new com.tencent.mm.plugin.game.chatroom.ui.p(tVar));
                                    mentionSomeoneDialog.k(linearLayout3, 0, 0);
                                    ViewGroup.LayoutParams layoutParams = linearLayout3.getLayoutParams();
                                    layoutParams.height = (qg.a(context).f196355b * 3) / 4;
                                    linearLayout3.setLayoutParams(layoutParams);
                                    gameChatCommentFooter2 = gameChatCommentFooter;
                                    gameChatCommentFooter2.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.game.chatroom.view.GameChatCommentFooter$$a
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f130550d.K.A();
                                        }
                                    }, 100L);
                                    fVar.e(0L, 1L, gameChatCommentFooter.getSsid(), gameChatCommentFooter.getSourceId(), null);
                                }
                            }
                        }
                        i16 = i17;
                    } else {
                        i16 = R.id.hkv;
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
        }
        gameChatCommentFooter2 = gameChatCommentFooter;
        gameChatCommentFooter2.E = str;
    }

    private String getLastText() {
        MMEditText mMEditText = this.f130536m;
        return mMEditText == null ? "" : mMEditText.getText().toString();
    }

    private int getSelectionStart() {
        return this.f130536m.getSelectionStart();
    }

    private long getSourceId() {
        return this.f130532f.getIntent().getLongExtra("game_report_sourceid", 0L);
    }

    private long getSsid() {
        return this.f130532f.getIntent().getLongExtra("game_report_ssid", 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setFooterVisibilityImpl(int r6) {
        /*
            r5 = this;
            super.setVisibility(r6)
            if (r6 != 0) goto L9c
            android.view.ViewGroup r6 = r5.f130533g
            if (r6 == 0) goto L9c
            com.tencent.mm.plugin.game.chatroom.view.p2 r0 = r5.G
            boolean r1 = r0.f130851a
            r2 = 8
            r3 = 0
            if (r1 == 0) goto L14
            r1 = r3
            goto L15
        L14:
            r1 = r2
        L15:
            r6.setVisibility(r1)
            android.view.ViewGroup r6 = r5.f130533g
            com.tencent.mm.plugin.game.autogen.chatroom.Channel r1 = r0.f130853c
            r6.setTag(r1)
            android.widget.TextView r6 = r5.f130534h
            com.tencent.mm.plugin.game.autogen.chatroom.Channel r1 = r0.f130853c
            if (r1 == 0) goto L39
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "\u8bdd\u9898\uff1a"
            r1.<init>(r4)
            com.tencent.mm.plugin.game.autogen.chatroom.Channel r4 = r0.f130853c
            java.lang.String r4 = r4.name
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            goto L3b
        L39:
            java.lang.String r1 = ""
        L3b:
            r6.setText(r1)
            boolean r6 = r0.f130852b
            if (r6 == 0) goto L44
            r6 = r3
            goto L45
        L44:
            r6 = r2
        L45:
            com.tencent.mm.plugin.game.autogen.chatroom.Channel r1 = r5.I
            r4 = 1
            if (r1 == 0) goto L54
            int r1 = r1.channel_id
            if (r1 != 0) goto L50
            r1 = r4
            goto L51
        L50:
            r1 = r3
        L51:
            if (r1 != 0) goto L54
            goto L55
        L54:
            r2 = r6
        L55:
            android.widget.ImageView r6 = r5.f130535i
            r6.setVisibility(r2)
            boolean r6 = r0.f130851a
            if (r6 == 0) goto L7b
            com.tencent.mm.plugin.game.autogen.chatroom.Channel r6 = r5.I
            if (r6 == 0) goto L7b
            int r6 = r6.channel_id
            if (r6 != 0) goto L68
            r6 = r4
            goto L69
        L68:
            r6 = r3
        L69:
            if (r6 != 0) goto L7b
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r6 = r5.f130541r
            r6.p(r3, r3)
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r6 = r5.f130541r
            r6.setShowStore(r3)
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r6 = r5.f130541r
            r6.setShowSearch(r3)
            goto L8e
        L7b:
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r6 = r5.f130541r
            r6.setShowStore(r4)
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r6 = r5.f130541r
            r6.setShowSearch(r4)
            boolean r6 = r5.H
            if (r6 == 0) goto L8e
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r6 = r5.f130541r
            r6.p(r4, r3)
        L8e:
            com.tencent.mm.pluginsdk.ui.ChatFooterPanel r6 = r5.f130541r
            r6.i()
            if (r2 != 0) goto L9c
            r0.f130851a = r3
            r6 = 0
            r0.f130853c = r6
            r0.f130852b = r3
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.GameChatCommentFooter.setFooterVisibilityImpl(int):void");
    }

    private void setLastText(String str) {
        MMEditText mMEditText = this.f130536m;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = getContext();
        float textSize = this.f130536m.getTextSize();
        ((w90.e) xVar).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        MMEditText mMEditText2 = this.f130536m;
        mMEditText2.setSelection(mMEditText2.getText().length());
    }

    @Override // com.tencent.mm.ui.widget.InputPanelLinearLayout, y45.v
    public void C2(boolean z16, int i16) {
        ViewGroup.LayoutParams layoutParams;
        super.C2(z16, i16);
        com.tencent.mm.sdk.platformtools.m2.j("GameChatRoom.GameChatCommentFooter", "onInputPanelChange, isKeyboardShow:%b, keyboardHeight:%d", Boolean.valueOf(z16), Integer.valueOf(i16));
        this.f130536m.l(z16);
        if (this.f130546w != i16 && i16 != 0) {
            this.f130546w = i16;
            i();
            eo.w.m(getContext(), i16);
            ChatFooterPanel chatFooterPanel = this.f130541r;
            if (chatFooterPanel != null && (layoutParams = chatFooterPanel.getLayoutParams()) != null) {
                layoutParams.height = this.f130547x;
            }
        }
        if (z16 && this.f130541r.getVisibility() == 8) {
            ViewGroup.LayoutParams layoutParams2 = this.f130541r.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = this.f130546w;
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            c2 c2Var = new c2(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(c2Var, 50L, false);
        } else if (this.f130541r.getVisibility() != 8 && !this.f130531J) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setIntValues(z16 ? this.f130547x : this.f130546w, z16 ? this.f130546w : this.f130547x);
            valueAnimator.addUpdateListener(new e2(this));
            valueAnimator.setDuration(200L);
            valueAnimator.addListener(new f2(this));
            valueAnimator.start();
        }
        if (!this.f130548y || z16) {
            return;
        }
        setVisibility(8);
    }

    public final void d(String str, String str2, boolean z16) {
        String str3;
        if (z16) {
            str3 = "@" + str2 + '\u2005';
        } else {
            str3 = str2 + '\u2005';
        }
        Map map = this.D;
        List arrayList = (List) ((HashMap) map).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(str2);
        ((HashMap) map).put(str, arrayList);
        e(str3, null);
    }

    public void e(String str, Channel channel) {
        if (channel != null) {
            p2 p2Var = this.G;
            p2Var.f130851a = true;
            p2Var.f130853c = channel;
            p2Var.f130852b = true;
        }
        if (com.tencent.mm.ui.tools.q3.e(this.f130536m.getText().toString() + str, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2) <= 1000) {
            this.f130536m.m(str);
        }
    }

    public boolean f(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 67) {
            if (keyEvent.getAction() == 0) {
                if (getCharAtCursor() == '\u2005') {
                    this.B = true;
                } else {
                    this.B = false;
                }
            }
            if (keyEvent.getAction() == 1 && this.B) {
                this.B = false;
                int selectionStart = getSelectionStart();
                String lastText = getLastText();
                String strSubstring = lastText.substring(0, selectionStart);
                int iLastIndexOf = strSubstring.lastIndexOf(64);
                if (iLastIndexOf < strSubstring.length() && iLastIndexOf >= 0) {
                    setLastText(strSubstring.substring(0, iLastIndexOf) + lastText.substring(selectionStart));
                    this.f130536m.setSelection(iLastIndexOf);
                }
            }
        }
        return false;
    }

    public final void g() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(this.f130547x, 0);
        valueAnimator.addUpdateListener(new r1(this));
        valueAnimator.setDuration(200L);
        valueAnimator.addListener(new s1(this));
        valueAnimator.start();
    }

    public char getCharAtCursor() {
        int selectionStart = getSelectionStart();
        if (selectionStart <= 0) {
            return 'x';
        }
        return getLastText().charAt(selectionStart - 1);
    }

    public final void h(boolean z16) {
        this.f130541r.h();
        if (com.tencent.mm.sdk.platformtools.d2.j(getContext())) {
            getInputPanelHelper().f(new i2(this, z16));
        } else if (z16) {
            g();
        }
    }

    public final void i() {
        this.f130547x = Math.max(getResources().getDimensionPixelSize(R.dimen.f36617fq), this.f130546w);
        com.tencent.mm.sdk.platformtools.m2.m("GameChatRoom.GameChatCommentFooter", "keyboardHeight:%d, smileyPanelHeight:%d", Integer.valueOf(this.f130546w), Integer.valueOf(this.f130547x));
    }

    public void j(int i16, int i17) {
        this.f130543t = i17;
        boolean z16 = i16 == 0;
        this.f130540q = false;
        if (i17 == 0 && z16) {
            this.f130540q = true;
        } else if (i17 == 1 && !z16) {
            this.f130540q = true;
        }
        if (this.f130541r != null) {
            com.tencent.mm.sdk.platformtools.m2.o("GameChatRoom.GameChatCommentFooter", "showState " + z16, new Object[0]);
            if (z16) {
                this.f130538o.performClick();
                this.f130540q = false;
            } else {
                h(this.f130540q);
                this.f130548y = false;
                this.f130532f.hideVKB();
                requestLayout();
            }
        }
        postDelayed(new d2(this, i16, z16), 100L);
    }

    public final void k() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, this.f130547x);
        valueAnimator.addUpdateListener(new p1(this));
        valueAnimator.setDuration(200L);
        valueAnimator.addListener(new q1(this));
        valueAnimator.start();
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        MMActivity mMActivity = this.f130532f;
        ViewGroup viewGroup = (ViewGroup) View.inflate(mMActivity, R.layout.bel, this);
        this.f130533g = (ViewGroup) findViewById(R.id.glw);
        this.f130534h = (TextView) findViewById(R.id.glx);
        ImageView imageView = (ImageView) findViewById(R.id.glv);
        this.f130535i = imageView;
        imageView.setOnClickListener(new j2(this));
        this.f130536m = (MMEditText) findViewById(R.id.f41610gm1);
        this.f130537n = (TextView) findViewById(R.id.glz);
        this.f130538o = (ImageView) findViewById(R.id.gly);
        TextView textView = (TextView) viewGroup.findViewById(R.id.got);
        this.f130539p = textView;
        textView.setOnClickListener(new k2(this));
        int desiredWidth = ((int) Layout.getDesiredWidth(this.f130539p.getText(), this.f130539p.getPaint())) + this.f130539p.getPaddingStart() + this.f130539p.getPaddingEnd();
        this.f130549z = desiredWidth;
        if (desiredWidth < lk.e(mMActivity, R.dimen.f36539dj)) {
            this.f130549z = lk.e(mMActivity, R.dimen.f36539dj);
        }
        this.f130536m.setFilters(new InputFilter[]{new t1(this, 1000, com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2)});
        this.f130536m.addTextChangedListener(new y1(this));
        this.f130536m.setOnTouchListener(new z1(this));
        this.f130538o.setOnClickListener(new l2(this));
        if (t5.a() == null) {
            this.f130541r = new e5(mMActivity);
            return;
        }
        ChatFooterPanel chatFooterPanelAa = ((gz.b0) t5.a()).aa(getContext());
        this.f130541r = chatFooterPanelAa;
        chatFooterPanelAa.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.m7g);
        this.f130546w = com.tencent.mm.sdk.platformtools.d2.g(getContext());
        i();
        linearLayout.addView(this.f130541r, -1, this.f130547x);
        this.f130541r.setShowGame(false);
        this.f130541r.o(false, false);
        this.f130541r.p(false, false);
        this.f130541r.setShowSmiley(true);
        this.f130541r.setShowSearch(true);
        this.f130541r.setEntranceScene(102);
        this.f130541r.setSearchSource(3);
        this.f130541r.setTalkerName(this.F);
        this.f130541r.setToSendText(this.f130536m.getText().toString());
        this.f130541r.i();
        this.f130541r.setOnTextOperationListener(new m2(this));
        x6 x6Var = (x6) bv4.n0.c(x6.class);
        Context context = getContext();
        View rootView = getRootView();
        MMEditText mMEditText = this.f130536m;
        mMEditText.getClass();
        ((qa) x6Var).getClass();
        c9 c9Var = new c9(context, rootView, this, mMEditText);
        this.f130542s = c9Var;
        c9Var.f179936h = this.M;
        c9Var.f179934f = this.f130538o;
        n2 n2Var = new n2(this);
        this.f130541r.setCallback(n2Var);
        ((c9) this.f130542s).f179935g = n2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        int i26 = this.f130544u;
        if (i26 < i19) {
            i26 = i19;
        }
        this.f130544u = i26;
        this.f130545v = i19;
    }

    public void setCanAtAll(boolean z16) {
    }

    public void setChannelInfo(Channel channel) {
        this.I = channel;
    }

    public void setFooterActionListener(q2 q2Var) {
        this.C = q2Var;
    }

    public void setHostUserName(String str) {
        this.F = str;
        ChatFooterPanel chatFooterPanel = this.f130541r;
        if (chatFooterPanel != null) {
            chatFooterPanel.setTalkerName(str);
        }
    }

    public void setIsRealTimeRoom(boolean z16) {
        this.L = z16;
    }

    public void setRobotUserName(String str) {
    }

    public void setShowCustom(boolean z16) {
        this.H = z16;
        ChatFooterPanel chatFooterPanel = this.f130541r;
        if (chatFooterPanel != null) {
            chatFooterPanel.p(z16, false);
            this.f130541r.setShowGame(false);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        j(i16, 1);
    }
}
