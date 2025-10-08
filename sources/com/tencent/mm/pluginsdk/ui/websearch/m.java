package com.tencent.mm.pluginsdk.ui.websearch;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.VoiceInputResultEvent;
import com.tencent.mm.plugin.report.kvdata.VoiceInputBehavior;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.VoiceInputLayout;
import com.tencent.mm.pluginsdk.ui.x3;
import com.tencent.mm.pluginsdk.ui.y3;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.websearch.WebSearchVoiceUI;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import dl.m00;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class m extends LinearLayout {
    public AudioManager A;
    public final x3 B;
    public l5 C;
    public final y3 D;
    public final int E;
    public boolean F;

    /* renamed from: d, reason: collision with root package name */
    public VoiceInputLayout f181603d;

    /* renamed from: e, reason: collision with root package name */
    public ImageButton f181604e;

    /* renamed from: f, reason: collision with root package name */
    public Button f181605f;

    /* renamed from: g, reason: collision with root package name */
    public Button f181606g;

    /* renamed from: h, reason: collision with root package name */
    public l f181607h;

    /* renamed from: i, reason: collision with root package name */
    public MMEditText f181608i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f181609m;

    /* renamed from: n, reason: collision with root package name */
    public Context f181610n;

    /* renamed from: o, reason: collision with root package name */
    public long f181611o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f181612p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f181613q;

    /* renamed from: r, reason: collision with root package name */
    public long f181614r;

    /* renamed from: s, reason: collision with root package name */
    public long f181615s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f181616t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f181617u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f181618v;

    /* renamed from: w, reason: collision with root package name */
    public Toast f181619w;

    /* renamed from: x, reason: collision with root package name */
    public final List f181620x;

    /* renamed from: y, reason: collision with root package name */
    public IListener f181621y;

    /* renamed from: z, reason: collision with root package name */
    public String f181622z;

    public m(Context context, boolean z16, MMEditText mMEditText) {
        super(context);
        this.f181611o = 0L;
        this.f181612p = false;
        this.f181613q = false;
        this.f181614r = 0L;
        this.f181615s = 0L;
        this.f181616t = false;
        this.f181617u = false;
        this.f181618v = false;
        this.f181620x = new ArrayList();
        this.f181622z = "";
        this.B = new i(this);
        this.C = new j(this);
        this.D = new k(this);
        this.E = is4.a.b(getContext(), CdnLogic.kAppTypeNewLife);
        this.F = true;
        this.f181610n = context;
        View.inflate(getContext(), R.layout.d9n, this);
        this.f181604e = (ImageButton) findViewById(R.id.p5p);
        this.f181605f = (Button) findViewById(R.id.p5o);
        this.f181606g = (Button) findViewById(R.id.p5u);
        this.f181609m = (TextView) findViewById(R.id.f43312ni0);
        this.f181604e.setVisibility(0);
        this.f181606g.setVisibility(4);
        this.f181605f.setVisibility(8);
        MMEditText mMEditText2 = (MMEditText) findViewById(R.id.p5w);
        this.f181608i = mMEditText2;
        mMEditText2.setHintTextColor(getResources().getColor(R.color.a09));
        this.f181608i.setClickable(false);
        this.f181604e.setOnClickListener(new h(this));
        this.f181608i.clearFocus();
        this.f181608i.setFocusable(false);
        this.f181608i.setClickable(false);
        this.f181608i.setLongClickable(false);
        this.A = (AudioManager) getContext().getSystemService("audio");
        String strValueOf = String.valueOf(System.nanoTime());
        this.f181622z = strValueOf;
        m2.j("MicroMsg.VoiceInputPanel", "mToUser %s", strValueOf);
        d();
    }

    public static void a(m mVar, int i16) {
        Toast toast = mVar.f181619w;
        if (toast != null) {
            toast.cancel();
        }
        Context context = mVar.f181610n;
        Toast toastMakeText = co.a.makeText(context, context.getResources().getString(i16), 0);
        mVar.f181619w = toastMakeText;
        toastMakeText.setGravity(17, 0, 0);
        mVar.f181619w.show();
    }

    public static void b(m mVar, int i16) {
        MMEditText mMEditText = mVar.f181608i;
        if (mMEditText == null || mMEditText.getText() == null) {
            return;
        }
        String string = mVar.f181608i.getText().toString();
        if ((string.trim().length() == 0 && string.length() == 0) || mVar.f181607h == null) {
            return;
        }
        VoiceInputBehavior voiceInputBehavior = new VoiceInputBehavior();
        voiceInputBehavior.send = 1;
        if (mVar.f181617u) {
            voiceInputBehavior.send = 2;
        }
        if (i16 != 1 && i16 == 4) {
            voiceInputBehavior.send = 4;
        }
        m2.j("MicroMsg.VoiceInputPanel", "sendMsg onSendMsg", null);
        x45.c cVar = (x45.c) mVar.f181607h;
        cVar.getClass();
        if (!TextUtils.isEmpty(string) && string.length() > 2) {
            string = string.substring(0, string.length() - 1);
        }
        String str = string;
        Intent intent = new Intent();
        intent.putExtra(MimeTypes.BASE_TYPE_TEXT, str);
        WebSearchVoiceUI webSearchVoiceUI = cVar.f419993a;
        webSearchVoiceUI.setResult(0, intent);
        g0.INSTANCE.c(15178, 3, Long.valueOf(System.currentTimeMillis()), str, webSearchVoiceUI.f197836g, webSearchVoiceUI.f197837h, Integer.valueOf(webSearchVoiceUI.f197838i), Integer.valueOf(webSearchVoiceUI.f197839m));
        webSearchVoiceUI.finish();
    }

    public void c() {
        m2.j("MicroMsg.VoiceInputPanel", "destroy", null);
        e();
        IListener iListener = this.f181621y;
        if (iListener != null) {
            iListener.dead();
            this.f181621y = null;
        }
        VoiceInputLayout voiceInputLayout = this.f181603d;
        if (voiceInputLayout != null) {
            voiceInputLayout.a();
            this.f181603d.setVoiceDetectListener(null);
            this.f181603d.c();
            VoiceInputLayout voiceInputLayout2 = this.f181603d;
            q3 q3Var = voiceInputLayout2.f179570o;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            q3 q3Var2 = voiceInputLayout2.f179571p;
            if (q3Var2 != null) {
                q3Var2.removeCallbacksAndMessages(null);
            }
            e4 e4Var = voiceInputLayout2.f179572q;
            if (e4Var != null) {
                e4Var.d();
            }
            this.f181603d = null;
        }
        ((p5) n0.c(p5.class)).ga(this.C);
        this.C = null;
        this.f181610n = null;
    }

    public void d() {
        boolean z16 = x8.f182599a;
        this.f181611o = SystemClock.elapsedRealtime();
        if (this.f181621y == null) {
            m2.j("MicroMsg.VoiceInputPanel", " initVoiceResultListener", null);
            final b0 b0Var = b0.f50648d;
            IListener<VoiceInputResultEvent> iListener = new IListener<VoiceInputResultEvent>(b0Var) { // from class: com.tencent.mm.pluginsdk.ui.websearch.WebSearchVoiceInputPanel$3
                {
                    this.__eventId = -191167627;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    m00 m00Var;
                    VoiceInputResultEvent voiceInputResultEvent = (VoiceInputResultEvent) iEvent;
                    if (!(voiceInputResultEvent instanceof VoiceInputResultEvent)) {
                        return false;
                    }
                    if (voiceInputResultEvent == null || (m00Var = voiceInputResultEvent.f52275g) == null) {
                        m2.e("MicroMsg.VoiceInputPanel", "VoiceInputResultEvent event data is null", null);
                        return false;
                    }
                    String str = m00Var.f213559d;
                    m mVar = this.f181589d;
                    if (!str.equalsIgnoreCase(mVar.f181622z)) {
                        m2.e("MicroMsg.VoiceInputPanel", "VoiceInputResultEvent userCode not equals!", null);
                        mVar.c();
                        return false;
                    }
                    m2.j("MicroMsg.VoiceInputPanel", "VoiceInputResultEvent action = %s, textChange: %b", Integer.valueOf(m00Var.f213556a), Integer.valueOf(m00Var.f213557b));
                    int i16 = m00Var.f213556a;
                    if (i16 == 2) {
                        if (m00Var.f213557b == 1) {
                            mVar.f181617u = true;
                        } else {
                            mVar.f181617u = false;
                        }
                        mVar.f181608i.setText(m00Var.f213558c);
                        mVar.f();
                    } else if (i16 == 3) {
                        l lVar = mVar.f181607h;
                        if (lVar != null) {
                            ((x45.c) lVar).a();
                        }
                    } else if (i16 == 1 || i16 == 4) {
                        if (m00Var.f213557b == 1) {
                            mVar.f181617u = true;
                        } else {
                            mVar.f181617u = false;
                        }
                        mVar.f181608i.setText(m00Var.f213558c);
                        mVar.f();
                        m.b(mVar, m00Var.f213556a);
                    } else {
                        mVar.e();
                    }
                    return true;
                }
            };
            this.f181621y = iListener;
            iListener.alive();
        }
        if (this.f181603d == null) {
            VoiceInputLayout voiceInputLayout = (VoiceInputLayout) findViewById(R.id.p5x);
            this.f181603d = voiceInputLayout;
            voiceInputLayout.setVoiceDetectListener(this.D);
            this.f181603d.setLongClickLisnter(this.B);
        }
        this.f181609m.setVisibility(0);
        ((p5) n0.c(p5.class)).aa(this.C);
    }

    public void e() {
        m2.j("MicroMsg.VoiceInputPanel", "VoiceInputPanel reset", null);
        m2.j("MicroMsg.VoiceInputPanel", "pause", null);
        VoiceInputLayout voiceInputLayout = this.f181603d;
        if (voiceInputLayout != null) {
            voiceInputLayout.a();
        }
        this.f181616t = false;
        this.F = true;
        this.f181617u = false;
        ((ArrayList) this.f181620x).clear();
        MMEditText mMEditText = this.f181608i;
        if (mMEditText != null) {
            mMEditText.setText("");
            f();
        }
    }

    public final void f() {
        MMEditText mMEditText = this.f181608i;
        if (mMEditText == null || mMEditText.getText() == null || this.f181608i.getText().length() != 0) {
            this.f181604e.setVisibility(4);
            this.f181609m.setVisibility(8);
        } else {
            this.f181606g.setVisibility(4);
            this.f181604e.setVisibility(0);
            this.f181605f.setVisibility(8);
            this.f181609m.setVisibility(0);
        }
        AudioManager audioManager = this.A;
        if (audioManager != null) {
            audioManager.setStreamMute(3, false);
        }
        if (this.f181613q) {
            return;
        }
        this.f181613q = true;
        System.currentTimeMillis();
    }

    public void setCallback(l lVar) {
        this.f181607h = lVar;
    }

    public void setToUser(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.VoiceInputPanel", "setToUser toUser is isNullOrNil", null);
        } else {
            this.f181622z = str;
        }
    }
}
