package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.Layout;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoiceInputResultEvent;
import com.tencent.mm.autogen.mmdata.rpt.StreamVoiceInputStruct;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import com.tencent.mm.plugin.report.kvdata.log_13905;
import com.tencent.mm.pluginsdk.ui.VoiceInputLayout;
import com.tencent.mm.pluginsdk.ui.VoiceInputLayoutImpl;
import com.tencent.mm.pluginsdk.ui.VoiceInputScrollView;
import com.tencent.mm.pluginsdk.ui.VoiceInputUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import dl.m00;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public class t9 extends LinearLayout {
    public final int A;
    public boolean B;
    public boolean C;
    public long D;
    public long E;
    public boolean F;
    public boolean G;
    public boolean H;
    public String I;

    /* renamed from: J */
    public Toast f180235J;
    public final List K;
    public com.tencent.mm.pluginsdk.ui.s3 L;
    public IListener M;
    public TelephonyManager N;
    public jw0.d P;
    public String Q;
    public int R;
    public final ArrayList S;
    public final ArrayList T;
    public String U;
    public boolean V;
    public final com.tencent.mm.pluginsdk.ui.x3 W;

    /* renamed from: d */
    public VoiceInputLayout f180236d;

    /* renamed from: e */
    public ImageButton f180237e;

    /* renamed from: f */
    public Button f180238f;

    /* renamed from: g */
    public Button f180239g;

    /* renamed from: h */
    public TextView f180240h;

    /* renamed from: i */
    public r9 f180241i;

    /* renamed from: l1 */
    public boolean f180242l1;

    /* renamed from: m */
    public MMEditText f180243m;

    /* renamed from: n */
    public MMEditText f180244n;

    /* renamed from: o */
    public VoiceInputScrollView f180245o;

    /* renamed from: p */
    public com.tencent.mm.ui.widget.dialog.g0 f180246p;

    /* renamed from: p0 */
    public s9 f180247p0;

    /* renamed from: q */
    public TextView f180248q;

    /* renamed from: r */
    public w9 f180249r;

    /* renamed from: s */
    public final Context f180250s;

    /* renamed from: t */
    public long f180251t;

    /* renamed from: u */
    public final boolean f180252u;

    /* renamed from: v */
    public float f180253v;

    /* renamed from: w */
    public boolean f180254w;

    /* renamed from: x */
    public boolean f180255x;

    /* renamed from: x0 */
    public final com.tencent.mm.pluginsdk.ui.y3 f180256x0;

    /* renamed from: y */
    public boolean f180257y;

    /* renamed from: y0 */
    public int f180258y0;

    /* renamed from: z */
    public boolean f180259z;

    public t9(Context context, boolean z16, MMEditText mMEditText) {
        MMEditText mMEditText2;
        super(context);
        this.f180244n = null;
        this.f180251t = 0L;
        this.f180252u = false;
        this.f180253v = 0.0f;
        this.f180254w = false;
        this.f180255x = false;
        this.f180257y = false;
        this.f180259z = false;
        this.A = 300;
        this.B = false;
        this.C = false;
        this.D = 0L;
        this.E = 0L;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = "";
        this.K = new ArrayList();
        this.Q = "";
        this.R = 0;
        ArrayList arrayList = new ArrayList();
        this.S = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.T = arrayList2;
        this.U = "";
        this.V = false;
        this.W = new e9(this);
        this.f180256x0 = new f9(this);
        this.f180258y0 = is4.a.b(getContext(), gd.d.CTRL_INDEX);
        this.f180242l1 = true;
        this.f180250s = context;
        this.f180252u = z16;
        this.f180244n = mMEditText;
        View.inflate(getContext(), R.layout.d4c, this);
        this.f180237e = (ImageButton) findViewById(R.id.p5p);
        this.f180238f = (Button) findViewById(R.id.p5o);
        this.f180240h = (TextView) findViewById(R.id.p5s);
        this.f180239g = (Button) findViewById(R.id.p5u);
        this.f180248q = (TextView) findViewById(R.id.ni0);
        if (z16) {
            this.f180237e.setVisibility(4);
        } else {
            this.f180237e.setVisibility(0);
        }
        this.f180239g.setVisibility(4);
        this.f180238f.setVisibility(8);
        if (!z16 || (mMEditText2 = this.f180244n) == null) {
            MMEditText mMEditText3 = (MMEditText) findViewById(R.id.p5w);
            this.f180243m = mMEditText3;
            mMEditText3.setHintTextColor(getResources().getColor(R.color.a09));
            this.f180243m.setClickable(true);
            this.f180243m.setOnClickListener(new g9(this));
            this.f180243m.setOnLongClickListener(new h9(this));
            this.f180243m.setOnTouchListener(new i9(this));
            this.f180249r = new w9(getContext(), this, new j9(this), 3);
        } else {
            this.f180243m = mMEditText2;
        }
        this.f180245o = (VoiceInputScrollView) findViewById(R.id.p5t);
        this.f180237e.setOnClickListener(new k9(this));
        this.f180239g.setOnClickListener(new l9(this));
        this.f180238f.setOnClickListener(new m9(this));
        this.f180240h.setOnClickListener(new p9(this));
        if ((this.f180243m.getText() != null && this.f180243m.getText().length() > 0) || (this.f180243m.getHint() != null && this.f180243m.getHint().length() > 0)) {
            this.f180240h.setVisibility(8);
        }
        this.f180243m.addTextChangedListener(new q9(this));
        this.f180245o.setOnTouchListener(new d9(this));
        this.L = new com.tencent.mm.pluginsdk.ui.s3(context);
        String str = "MicroMsg.VoiceInputPanel" + String.valueOf(System.nanoTime());
        this.Q = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "mToUser %s", str);
        h();
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("VoiceInputLanguageSupportType", 1);
        if (com.tencent.mm.sdk.platformtools.k2.j()) {
            arrayList.add(getContext().getString(R.string.k99));
            arrayList2.add(1);
            if ((iB & 2) != 0) {
                arrayList.add(getContext().getString(R.string.k98));
                arrayList2.add(2);
            }
            if ((iB & 4) != 0) {
                arrayList.add(getContext().getString(R.string.k9_));
                arrayList2.add(4);
            }
            if ((iB & 8) != 0) {
                arrayList.add(getContext().getString(R.string.k9a));
                arrayList2.add(8);
            }
        } else if (com.tencent.mm.sdk.platformtools.k2.d().equals("en")) {
            arrayList.add(getContext().getString(R.string.k9_));
            arrayList2.add(4);
            arrayList.add(getContext().getString(R.string.k99));
            arrayList2.add(1);
            if ((iB & 2) != 0) {
                arrayList.add(getContext().getString(R.string.k98));
                arrayList2.add(2);
            }
        }
        this.R = 0;
        this.f180240h.setText((CharSequence) arrayList.get(0));
        this.f180236d.setLangType(((Integer) arrayList2.get(this.R)).intValue());
        if (arrayList2.size() < 2) {
            this.f180240h.setVisibility(8);
        }
    }

    public static void a(t9 t9Var, int i16) {
        Toast toast = t9Var.f180235J;
        if (toast != null) {
            toast.cancel();
        }
        Context context = t9Var.f180250s;
        Toast toastMakeText = co.a.makeText(context, context.getResources().getString(i16), 0);
        t9Var.f180235J = toastMakeText;
        toastMakeText.setGravity(17, 0, 0);
        t9Var.f180235J.show();
    }

    public static boolean b(t9 t9Var, View view, MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException {
        MMEditText mMEditText;
        SharedPreferences sharedPreferencesD;
        t9Var.getClass();
        if (motionEvent.getAction() == 0) {
            if (t9Var.f180245o.getScrollY() <= 0) {
                t9Var.f180255x = true;
                t9Var.f180253v = motionEvent.getRawY();
            }
            t9Var.f180259z = true;
        } else {
            if (motionEvent.getAction() != 2) {
                if (motionEvent.getAction() == 1) {
                    float rawY = (t9Var.f180254w && t9Var.f180255x) ? motionEvent.getRawY() - t9Var.f180253v : 0.0f;
                    t9Var.f180259z = false;
                    t9Var.f180254w = false;
                    t9Var.f180255x = false;
                    t9Var.f180253v = 0.0f;
                    if (rawY > t9Var.A) {
                        MMEditText mMEditText2 = t9Var.f180243m;
                        if (mMEditText2 != null && mMEditText2.getText() != null && t9Var.f180243m.getText().length() > 0 && (sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d()) != null) {
                            sharedPreferencesD.edit().putString("voiceinput_downdistance_content", t9Var.f180243m.getText().toString()).apply();
                        }
                        t9Var.e();
                    } else if (t9Var.f180257y) {
                        t9Var.f180257y = false;
                    } else if ((view instanceof MMEditText) && (mMEditText = t9Var.f180243m) != null && mMEditText.getText() != null && t9Var.f180243m.getText().length() > 0) {
                        MMEditText mMEditText3 = (MMEditText) view;
                        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(mMEditText3.getText());
                        motionEvent.getAction();
                        int x16 = (int) motionEvent.getX();
                        int y16 = (int) motionEvent.getY();
                        int totalPaddingLeft = x16 - mMEditText3.getTotalPaddingLeft();
                        int totalPaddingTop = y16 - mMEditText3.getTotalPaddingTop();
                        int scrollX = totalPaddingLeft + mMEditText3.getScrollX();
                        int scrollY = totalPaddingTop + mMEditText3.getScrollY();
                        Layout layout = mMEditText3.getLayout();
                        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
                        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannableNewSpannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                        if (clickableSpanArr.length != 0) {
                            clickableSpanArr[0].onClick(view);
                        } else {
                            t9Var.p(mMEditText3.getOffsetForPosition(motionEvent.getX(), motionEvent.getY()));
                        }
                    }
                    if (view instanceof MMEditText) {
                        return true;
                    }
                }
                return false;
            }
            t9Var.f180254w = true;
        }
        if (view instanceof MMEditText) {
            return true;
        }
        return false;
    }

    public static void c(t9 t9Var) {
        MMEditText mMEditText = t9Var.f180243m;
        if (mMEditText == null || mMEditText.getText() == null) {
            return;
        }
        String string = t9Var.f180243m.getText().toString();
        if (string.length() > 0) {
            if (!t9Var.f180252u || t9Var.f180243m.getSelectionStart() >= string.length()) {
                t9Var.I = string.substring(string.length() - 1, string.length());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "delPunctuation msg = %s ,msg.length() = %s, punctuation = %s", com.tencent.mm.sdk.platformtools.x8.G1(string), Integer.valueOf(string.length()), t9Var.I);
                if (t9Var.I.equalsIgnoreCase("\u3002") || t9Var.I.equalsIgnoreCase(".")) {
                    t9Var.f180243m.setText(string.substring(0, string.length() - 1));
                }
            }
        }
    }

    public static void d(t9 t9Var, int i16) throws IllegalAccessException, IllegalArgumentException {
        MMEditText mMEditText = t9Var.f180243m;
        if (mMEditText == null || mMEditText.getText() == null) {
            com.tencent.mm.ui.widget.dialog.g0 g0Var = t9Var.f180246p;
            if (g0Var == null || !g0Var.isShowing()) {
                t9Var.f180246p = tw4.e1.i(t9Var.getContext(), R.string.b1m, R.string.yv);
                return;
            }
            return;
        }
        String string = t9Var.f180243m.getText().toString();
        if (string.trim().length() == 0 && string.length() == 0) {
            com.tencent.mm.ui.widget.dialog.g0 g0Var2 = t9Var.f180246p;
            if (g0Var2 == null || !g0Var2.isShowing()) {
                t9Var.f180246p = tw4.e1.i(t9Var.getContext(), R.string.b1m, R.string.yv);
                return;
            }
            return;
        }
        if (t9Var.f180241i != null) {
            boolean z16 = t9Var.f180252u;
            if (!z16) {
                VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
                voiceInputBehavior.send = 1;
                if (t9Var.G) {
                    voiceInputBehavior.send = 2;
                }
                if (i16 != 1) {
                    if (i16 == 4) {
                        voiceInputBehavior.send = 4;
                    }
                    t9Var.i(voiceInputBehavior);
                }
                if (i16 == 1 || i16 == 2 || i16 == 4) {
                    List list = t9Var.K;
                    ArrayList arrayList = (ArrayList) list;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "cgiReport size = %s", Integer.valueOf(arrayList.size()));
                    if (t9Var.P == null) {
                        t9Var.P = new jw0.d();
                    }
                    com.tencent.mm.storage.c cVarG0 = com.tencent.mm.model.newabtest.a0.da().G0("100235");
                    int iO = cVarG0.isValid() ? com.tencent.mm.sdk.platformtools.x8.O((String) cVarG0.y0().get("MMVoipVadOn"), 0) : 0;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "cgiReport: abTestFlag = [%s]", Integer.valueOf(iO));
                    jw0.d dVar = t9Var.P;
                    String strValueOf = String.valueOf(iO);
                    dVar.getClass();
                    rg0.j1.e().j(new jw0.b(dVar, new ArrayList(list), string, strValueOf));
                    arrayList.clear();
                }
            }
            if (i16 == 2) {
                t9Var.l(z16 ? 5 : 6);
            } else if (i16 == 1) {
                t9Var.l(5);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "sendMsg onSendMsg", null);
            t9Var.f180241i.b(string);
        }
    }

    public void e() throws IllegalAccessException, IllegalArgumentException {
        if (this.f180241i != null) {
            this.F = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "closePanel onClearBtnDown", null);
            VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
            MMEditText mMEditText = this.f180243m;
            if (mMEditText == null || mMEditText.getText() == null || this.f180243m.getText().length() <= 0) {
                if (this.F) {
                    voiceInputBehavior.cancel = 2;
                } else {
                    voiceInputBehavior.cancel = 15;
                }
            } else if (this.F) {
                voiceInputBehavior.cancel = 14;
            } else {
                voiceInputBehavior.cancel = 16;
            }
            long j16 = this.f180251t;
            if (j16 != 0) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                voiceInputBehavior.voiceInputTime = SystemClock.elapsedRealtime() - j16;
                this.f180251t = 0L;
            }
            i(voiceInputBehavior);
            this.f180241i.a();
        }
    }

    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "destroy", null);
        n();
        IListener iListener = this.M;
        if (iListener != null) {
            iListener.dead();
            this.M = null;
        }
        VoiceInputLayout voiceInputLayout = this.f180236d;
        if (voiceInputLayout != null) {
            voiceInputLayout.setVoiceDetectListener(null);
            this.f180236d = null;
        }
        if (this.P != null) {
            this.P = null;
        }
        if (this.N != null && this.f180247p0 != null) {
            ((com.tencent.mm.sdk.platformtools.p5) bv4.n0.c(com.tencent.mm.sdk.platformtools.p5.class)).ga(this.f180247p0);
            this.f180247p0.f180223a = null;
            this.f180247p0 = null;
        }
        this.N = null;
        this.f180244n = null;
        if (!this.Q.startsWith("MicroMsg.VoiceInputPanel")) {
            this.L.b(this.Q, ((Integer) this.T.get(this.R)).intValue());
        }
        VoiceInputLayoutImpl voiceInputLayoutImpl = (VoiceInputLayoutImpl) findViewById(R.id.p5x);
        if (voiceInputLayoutImpl != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "voiceInputLayout do stop!", null);
            voiceInputLayoutImpl.c();
            com.tencent.mm.sdk.platformtools.q3 q3Var = voiceInputLayoutImpl.f179570o;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var2 = voiceInputLayoutImpl.f179571p;
            if (q3Var2 != null) {
                q3Var2.removeCallbacksAndMessages(null);
            }
            com.tencent.mm.sdk.platformtools.e4 e4Var = voiceInputLayoutImpl.f179572q;
            if (e4Var != null) {
                e4Var.d();
            }
        }
    }

    public final void g(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "idkReport type = %s", Integer.valueOf(i16));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(455L, i16, 1L, false);
    }

    public void h() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        this.f180251t = SystemClock.elapsedRealtime();
        if (this.M == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", " initVoiceResultListener", null);
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            IListener<VoiceInputResultEvent> iListener = new IListener<VoiceInputResultEvent>(b0Var) { // from class: com.tencent.mm.pluginsdk.ui.chat.VoiceInputPanel$12
                {
                    this.__eventId = -191167627;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) throws IllegalAccessException, IllegalArgumentException {
                    m00 m00Var;
                    VoiceInputResultEvent voiceInputResultEvent = (VoiceInputResultEvent) iEvent;
                    if (!(voiceInputResultEvent instanceof VoiceInputResultEvent)) {
                        return false;
                    }
                    if (voiceInputResultEvent == null || (m00Var = voiceInputResultEvent.f52275g) == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoiceInputPanel", "VoiceInputResultEvent event data is null", null);
                        return false;
                    }
                    t9 t9Var = this.f179829d;
                    if (t9Var.f180252u) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceInputResultEvent fromFullScreen true", null);
                        return false;
                    }
                    if (!m00Var.f213559d.equalsIgnoreCase(t9Var.Q)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoiceInputPanel", "VoiceInputResultEvent userCode not equals!", null);
                        t9Var.f();
                        return false;
                    }
                    t9Var.setToUser(t9Var.Q);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceInputResultEvent action = %s, textChange: %b", Integer.valueOf(m00Var.f213556a), Integer.valueOf(m00Var.f213557b));
                    int i16 = m00Var.f213556a;
                    if (i16 == 2) {
                        if (m00Var.f213557b == 1) {
                            t9Var.G = true;
                        } else {
                            t9Var.G = false;
                        }
                        String str = m00Var.f213558c;
                        t9Var.L.c(t9Var.f180243m);
                        t9Var.L.e(t9Var.f180243m, str, false);
                        t9Var.L.d(t9Var.f180243m);
                        t9Var.L.c(t9Var.f180243m);
                        t9Var.o();
                        t9Var.f180245o.fullScroll(130);
                    } else if (i16 == 3) {
                        r9 r9Var = t9Var.f180241i;
                        if (r9Var != null) {
                            r9Var.a();
                        }
                    } else if (i16 == 1 || i16 == 4) {
                        if (m00Var.f213557b == 1) {
                            t9Var.G = true;
                        } else {
                            t9Var.G = false;
                        }
                        t9Var.L.e(t9Var.f180243m, m00Var.f213558c, false);
                        t9Var.L.d(t9Var.f180243m);
                        t9Var.L.c(t9Var.f180243m);
                        t9Var.o();
                        t9Var.f180245o.fullScroll(130);
                        t9.d(t9Var, m00Var.f213556a);
                    } else {
                        t9Var.n();
                    }
                    return true;
                }
            };
            this.M = iListener;
            iListener.alive();
        }
        if (this.f180236d == null) {
            VoiceInputLayout voiceInputLayout = (VoiceInputLayout) findViewById(R.id.p5x);
            this.f180236d = voiceInputLayout;
            voiceInputLayout.setVoiceDetectListener(this.f180256x0);
            this.f180236d.setLongClickLisnter(this.W);
            this.f180236d.setFromFullScreen(this.f180252u);
        }
        this.f180248q.setVisibility(0);
        if (this.P == null) {
            this.P = new jw0.d();
        }
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        if (sharedPreferencesD != null) {
            String string = sharedPreferencesD.getString("voiceinput_downdistance_content", "");
            if (!string.equalsIgnoreCase("")) {
                this.L.c(this.f180243m);
                this.L.e(this.f180243m, string, false);
                this.L.d(this.f180243m);
                this.L.c(this.f180243m);
                o();
                this.f180245o.fullScroll(130);
                sharedPreferencesD.edit().remove("voiceinput_downdistance_content").apply();
            }
        }
        TelephonyManager telephonyManager = (TelephonyManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("phone");
        this.N = telephonyManager;
        if (telephonyManager != null) {
            if (this.f180247p0 == null) {
                this.f180247p0 = new s9(this.f180236d);
            }
            ((com.tencent.mm.sdk.platformtools.p5) bv4.n0.c(com.tencent.mm.sdk.platformtools.p5.class)).aa(this.f180247p0);
        }
    }

    public final void i(VoiceInputBehavior voiceInputBehavior) throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "report cancel = %s send = %s click = %s longClick = %s longClickTime = %s textClick = %s textChangeCount = %s textChangeTime = %s textChangeReturn = %s voiceInputTime = %s fail = %s clear = %s smileIconClick = %s voiceIconClick = %s fullScreenVoiceLongClick = %s fullScreenVoiceLongClickTime = %s", Integer.valueOf(voiceInputBehavior.cancel), Integer.valueOf(voiceInputBehavior.send), Integer.valueOf(voiceInputBehavior.click), Integer.valueOf(voiceInputBehavior.longClick), Long.valueOf(voiceInputBehavior.longClickTime), Integer.valueOf(voiceInputBehavior.textClick), Integer.valueOf(voiceInputBehavior.textChangeCount), Long.valueOf(voiceInputBehavior.textChangeTime), Integer.valueOf(voiceInputBehavior.textChangeReturn), Long.valueOf(voiceInputBehavior.voiceInputTime), Integer.valueOf(voiceInputBehavior.fail), Integer.valueOf(voiceInputBehavior.clear), Integer.valueOf(voiceInputBehavior.smileIconClick), Integer.valueOf(voiceInputBehavior.voiceIconClick), Integer.valueOf(voiceInputBehavior.fullScreenVoiceLongClick), Long.valueOf(voiceInputBehavior.fullScreenVoiceLongClickTime));
        log_13905 log_13905Var = new log_13905();
        log_13905Var.viOp_ = voiceInputBehavior;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.H(13905, log_13905Var, false, false);
    }

    public void j() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "pause", null);
        VoiceInputLayout voiceInputLayout = this.f180236d;
        if (voiceInputLayout != null) {
            voiceInputLayout.a();
        }
        this.f180253v = 0.0f;
        this.f180254w = false;
        this.f180255x = false;
        this.f180257y = false;
        this.f180259z = false;
        this.F = false;
        this.f180242l1 = true;
    }

    public void k(boolean z16) {
        if (z16) {
            this.U = com.tencent.mm.sdk.platformtools.x8.X(16);
        }
        w9 w9Var = this.f180249r;
        if (w9Var != null) {
            w9Var.e(z16);
        }
    }

    public void l(int i16) {
        m(i16, "");
    }

    public void m(int i16, String str) {
        Integer numValueOf = Integer.valueOf(i16);
        String strD = com.tencent.mm.sdk.platformtools.k2.d();
        ArrayList arrayList = this.T;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "action:%d, applang:%s, voiceLang:%s, sessionId:%s, wording:%d", numValueOf, strD, ((Integer) arrayList.get(this.R)).toString(), this.U, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.R(str)));
        StreamVoiceInputStruct streamVoiceInputStruct = new StreamVoiceInputStruct();
        streamVoiceInputStruct.f58067d = i16;
        streamVoiceInputStruct.f58068e = streamVoiceInputStruct.b("WechatLanguage", com.tencent.mm.sdk.platformtools.k2.d(), true);
        streamVoiceInputStruct.f58069f = streamVoiceInputStruct.b("InputLanguage", ((Integer) arrayList.get(this.R)).toString(), true);
        streamVoiceInputStruct.f58070g = streamVoiceInputStruct.b("SessionID", this.U, true);
        streamVoiceInputStruct.f58071h = streamVoiceInputStruct.b("Wording", str, true);
        streamVoiceInputStruct.k();
    }

    public void n() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "VoiceInputPanel reset", null);
        j();
        this.G = false;
        this.K.clear();
        MMEditText mMEditText = this.f180243m;
        if (mMEditText != null) {
            com.tencent.mm.pluginsdk.ui.s3 s3Var = this.L;
            if (s3Var != null) {
                s3Var.c(mMEditText);
                this.L.e(this.f180243m, "", false);
                this.L.d(this.f180243m);
                this.L.c(this.f180243m);
            }
            o();
        }
    }

    public final void o() {
        MMEditText mMEditText = this.f180243m;
        boolean z16 = this.f180252u;
        if (mMEditText == null || mMEditText.getText() == null || this.f180243m.getText().length() != 0) {
            MMEditText mMEditText2 = this.f180243m;
            if (mMEditText2 != null) {
                mMEditText2.setCursorVisible(true);
            }
            this.f180239g.setVisibility(0);
            if (!z16) {
                this.f180237e.setVisibility(8);
                this.f180238f.setVisibility(0);
            }
            this.f180248q.setVisibility(8);
        } else {
            this.f180243m.setSelection(0);
            this.f180243m.setCursorVisible(false);
            this.f180239g.setVisibility(4);
            if (!z16) {
                this.f180237e.setVisibility(0);
            }
            this.f180238f.setVisibility(8);
            this.f180248q.setVisibility(0);
        }
        if (z16) {
            MMEditText mMEditText3 = this.f180244n;
            if (mMEditText3 == null || mMEditText3.getText() == null || this.f180244n.getText().length() != 0) {
                this.f180239g.setVisibility(0);
            } else {
                this.f180239g.setVisibility(4);
            }
        }
        MMEditText mMEditText4 = this.f180243m;
        if (mMEditText4 != null) {
            mMEditText4.clearFocus();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "resumeMusic", null);
        bv4.m mVarC = bv4.n0.c(nf1.f.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        mf1.h jVar = ((nf1.f) mVarC).f310834e;
        if (jVar == null) {
            jVar = new mf1.j();
            bv4.m mVarC2 = bv4.n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            ((nf1.f) mVarC2).f310834e = jVar;
            bv4.m mVarC3 = bv4.n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            ((nf1.f) mVarC3).f310836g[0] = "music";
        }
        jVar.c().setStreamMute(3, false);
        if (this.C) {
            return;
        }
        this.C = true;
        System.currentTimeMillis();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void p(int i16) throws IllegalAccessException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceInputPanel", "startVoiceInputUIActivity offset = %s", Integer.valueOf(i16));
        if (this.f180236d != null) {
            VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
            voiceInputBehavior.textClick = this.f180236d.getCurrentState();
            i(voiceInputBehavior);
        }
        Intent intent = new Intent();
        intent.setClass(getContext(), VoiceInputUI.class);
        intent.putExtra("offset", i16);
        intent.putExtra("userCode", this.Q);
        intent.putExtra("isFromWeNote", this.V);
        MMEditText mMEditText = this.f180243m;
        if (mMEditText != null && mMEditText.getText() != null) {
            intent.putExtra(MimeTypes.BASE_TYPE_TEXT, this.f180243m.getText().toString());
            com.tencent.mm.pluginsdk.ui.s3 s3Var = this.L;
            if (s3Var != null) {
                s3Var.c(this.f180243m);
            }
        }
        if (this.I.equalsIgnoreCase("\u3002") || this.I.equalsIgnoreCase(".")) {
            intent.putExtra("punctuation", this.I);
        }
        this.L.b(this.Q, ((Integer) this.T.get(this.R)).intValue());
        Context context = getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel", "startVoiceInputUIActivity", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/chat/VoiceInputPanel", "startVoiceInputUIActivity", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        VoiceInputLayout voiceInputLayout = this.f180236d;
        if (voiceInputLayout != null) {
            com.tencent.mm.sdk.platformtools.x8.s0(voiceInputLayout);
            this.f180236d.a();
        }
    }

    public void setCallback(r9 r9Var) {
        this.f180241i = r9Var;
    }

    public void setFullScreenData(String str) {
        if (str != null) {
            this.I = str;
        }
        o();
    }

    public void setIsFromWeNote(boolean z16) {
        this.V = z16;
        if (z16) {
            this.f180239g.setText(this.f180250s.getString(R.string.lx6));
        }
    }

    public void setPortHeightPX(int i16) {
        if (this.f180258y0 != i16) {
            this.f180258y0 = i16;
            this.f180242l1 = true;
        }
    }

    public void setToUser(String str) {
        int iIntValue;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoiceInputPanel", "setToUser toUser is isNullOrNil", null);
            return;
        }
        this.Q = str;
        this.R = 0;
        com.tencent.mm.pluginsdk.ui.s3 s3Var = this.L;
        synchronized (s3Var) {
            com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.pluginsdk.ui.s3.f180651j;
            if (u2Var.size() == 0) {
                s3Var.a();
            }
            iIntValue = u2Var.k(str) ? ((Integer) u2Var.get(str)).intValue() : 0;
        }
        for (int i16 = 0; i16 < this.T.size(); i16++) {
            if (iIntValue == ((Integer) this.T.get(i16)).intValue()) {
                this.R = i16;
                this.f180240h.setText((CharSequence) this.S.get(i16));
                this.f180236d.setLangType(((Integer) this.T.get(this.R)).intValue());
                if (this.T.size() < 2) {
                    this.f180240h.setVisibility(8);
                    return;
                }
                return;
            }
        }
    }
}
