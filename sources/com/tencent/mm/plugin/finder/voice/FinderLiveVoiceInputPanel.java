package com.tencent.mm.plugin.finder.voice;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.exifinterface.media.ExifInterface;
import bv4.n0;
import co.a;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.g0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;
import wk5.i0;
import yo2.a0;
import yo2.c;
import yo2.d;
import yo2.e;
import yo2.r;
import yo2.t;
import yo2.u;
import yo2.v;
import yo2.y;
import yo2.z;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\t\u000fB\u001b\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\b\u001b\u0010\u001cB#\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001d\u001a\u00020\f\u00a2\u0006\u0004\b\u001b\u0010\u001eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setCloseBtnListener", "Lcom/tencent/mm/ui/widget/MMEditText;", "view", "setTextArea", "Lyo2/r;", "callback", "setCallback", "", "value", "setPortHeightPX", "Lyo2/t;", ExifInterface.LONGITUDE_EAST, "Lyo2/t;", "getMPhoneStateListener", "()Lyo2/t;", "setMPhoneStateListener", "(Lyo2/t;)V", "mPhoneStateListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderLiveVoiceInputPanel extends LinearLayout {
    public int A;
    public final ArrayList B;
    public final ArrayList C;
    public final d D;

    /* renamed from: E */
    public t mPhoneStateListener;
    public final e F;
    public int G;

    /* renamed from: d */
    public final String f128564d;

    /* renamed from: e */
    public FinderLiveVoiceInputLayout f128565e;

    /* renamed from: f */
    public View f128566f;

    /* renamed from: g */
    public View f128567g;

    /* renamed from: h */
    public TextView f128568h;

    /* renamed from: i */
    public TextView f128569i;

    /* renamed from: m */
    public View f128570m;

    /* renamed from: n */
    public r f128571n;

    /* renamed from: o */
    public MMEditText f128572o;

    /* renamed from: p */
    public g0 f128573p;

    /* renamed from: q */
    public final Context f128574q;

    /* renamed from: r */
    public long f128575r;

    /* renamed from: s */
    public final String f128576s;

    /* renamed from: t */
    public boolean f128577t;

    /* renamed from: u */
    public boolean f128578u;

    /* renamed from: v */
    public boolean f128579v;

    /* renamed from: w */
    public String f128580w;

    /* renamed from: x */
    public Toast f128581x;

    /* renamed from: y */
    public c f128582y;

    /* renamed from: z */
    public TelephonyManager f128583z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveVoiceInputPanel(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }

    public static final void a(FinderLiveVoiceInputPanel finderLiveVoiceInputPanel) {
        MMEditText mMEditText = finderLiveVoiceInputPanel.f128572o;
        if (mMEditText == null || mMEditText.getText() == null) {
            return;
        }
        MMEditText mMEditText2 = finderLiveVoiceInputPanel.f128572o;
        String strValueOf = String.valueOf(mMEditText2 != null ? mMEditText2.getText() : null);
        if (strValueOf.length() > 0) {
            MMEditText mMEditText3 = finderLiveVoiceInputPanel.f128572o;
            if ((mMEditText3 != null ? mMEditText3.getSelectionStart() : 0) >= strValueOf.length()) {
                String strSubstring = strValueOf.substring(strValueOf.length() - 1, strValueOf.length());
                o.f(strSubstring, "substring(...)");
                finderLiveVoiceInputPanel.f128580w = strSubstring;
                m2.j(finderLiveVoiceInputPanel.f128564d, "delPunctuation msg = %s ,msg.length() = %s, punctuation = %s", x8.G1(strValueOf), Integer.valueOf(strValueOf.length()), finderLiveVoiceInputPanel.f128580w);
                if (i0.n(finderLiveVoiceInputPanel.f128580w, "\u3002", true) || i0.n(finderLiveVoiceInputPanel.f128580w, ".", true)) {
                    String strSubstring2 = strValueOf.substring(0, strValueOf.length() - 1);
                    o.f(strSubstring2, "substring(...)");
                    MMEditText mMEditText4 = finderLiveVoiceInputPanel.f128572o;
                    if (mMEditText4 != null) {
                        mMEditText4.setText(strSubstring2);
                    }
                }
            }
        }
    }

    public static final void b(FinderLiveVoiceInputPanel finderLiveVoiceInputPanel, int i16) {
        Resources resources;
        Toast toast = finderLiveVoiceInputPanel.f128581x;
        if (toast != null) {
            toast.cancel();
        }
        Context context = finderLiveVoiceInputPanel.f128574q;
        Toast toastMakeText = a.makeText(context, (context == null || (resources = context.getResources()) == null) ? null : resources.getString(i16), 0);
        finderLiveVoiceInputPanel.f128581x = toastMakeText;
        if (toastMakeText != null) {
            toastMakeText.setGravity(17, 0, 0);
        }
        Toast toast2 = finderLiveVoiceInputPanel.f128581x;
        if (toast2 != null) {
            toast2.show();
        }
    }

    public final void c() {
        boolean z16 = x8.f182599a;
        this.f128575r = SystemClock.elapsedRealtime();
        if (this.f128565e == null) {
            View viewFindViewById = findViewById(R.id.p5x);
            o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputLayout");
            FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = (FinderLiveVoiceInputLayout) viewFindViewById;
            this.f128565e = finderLiveVoiceInputLayout;
            finderLiveVoiceInputLayout.setVoiceDetectListener(this.F);
            FinderLiveVoiceInputLayout finderLiveVoiceInputLayout2 = this.f128565e;
            if (finderLiveVoiceInputLayout2 != null) {
                finderLiveVoiceInputLayout2.setLongClickLisnter(this.D);
            }
        }
        SharedPreferences sharedPreferencesD = a3.d();
        if (sharedPreferencesD != null) {
            String str = this.f128576s;
            String string = sharedPreferencesD.getString(str, "");
            if (!i0.n(string, "", true)) {
                c cVar = this.f128582y;
                if (cVar != null) {
                    cVar.a(this.f128572o);
                }
                c cVar2 = this.f128582y;
                if (cVar2 != null) {
                    cVar2.c(this.f128572o, string != null ? string : "", false);
                }
                c cVar3 = this.f128582y;
                if (cVar3 != null) {
                    cVar3.b(this.f128572o);
                }
                c cVar4 = this.f128582y;
                if (cVar4 != null) {
                    cVar4.a(this.f128572o);
                }
                e();
                sharedPreferencesD.edit().remove(str).apply();
            }
        }
        Object systemService = a3.f181960a.getSystemService("phone");
        o.e(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        this.f128583z = (TelephonyManager) systemService;
        if (this.mPhoneStateListener == null) {
            this.mPhoneStateListener = new t(this.f128565e);
        }
        ((p5) n0.c(p5.class)).aa(this.mPhoneStateListener);
    }

    public final void d() {
        String str = this.f128564d;
        m2.j(str, "VoiceInputPanel reset", null);
        m2.j(str, "pause", null);
        FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f128565e;
        if (finderLiveVoiceInputLayout != null) {
            finderLiveVoiceInputLayout.a();
        }
        MMEditText mMEditText = this.f128572o;
        if (mMEditText != null) {
            c cVar = this.f128582y;
            if (cVar != null) {
                cVar.a(mMEditText);
            }
            c cVar2 = this.f128582y;
            if (cVar2 != null) {
                cVar2.c(this.f128572o, "", false);
            }
            c cVar3 = this.f128582y;
            if (cVar3 != null) {
                cVar3.b(this.f128572o);
            }
            c cVar4 = this.f128582y;
            if (cVar4 != null) {
                cVar4.a(this.f128572o);
            }
            e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r13 = this;
            com.tencent.mm.ui.widget.MMEditText r0 = r13.f128572o
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L7a
            android.text.Editable r0 = r0.getText()
            if (r0 == 0) goto L7a
            com.tencent.mm.ui.widget.MMEditText r0 = r13.f128572o
            if (r0 == 0) goto L15
            android.text.Editable r0 = r0.getText()
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 == 0) goto L21
            int r0 = r0.length()
            if (r0 != 0) goto L1f
            goto L21
        L1f:
            r0 = r2
            goto L22
        L21:
            r0 = r1
        L22:
            if (r0 == 0) goto L7a
            android.widget.TextView r0 = r13.f128568h
            r3 = 8
            if (r0 != 0) goto L2b
            goto L2e
        L2b:
            r0.setVisibility(r3)
        L2e:
            android.view.View r0 = r13.f128567g
            if (r0 != 0) goto L34
            goto Lcc
        L34:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.lang.ThreadLocal r4 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r12.add(r3)
            java.util.Collections.reverse(r12)
            java.lang.Object[] r5 = r12.toArray()
            java.lang.String r6 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel"
            java.lang.String r7 = "setTextHintAndColor"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r4 = r0
            ie0.a.d(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r2 = r12.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.setVisibility(r2)
            java.lang.String r5 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel"
            java.lang.String r6 = "setTextHintAndColor"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            ie0.a.f(r4, r5, r6, r7, r8, r9, r10)
            goto Lcc
        L7a:
            android.widget.TextView r0 = r13.f128568h
            if (r0 != 0) goto L7f
            goto L82
        L7f:
            r0.setVisibility(r2)
        L82:
            android.view.View r0 = r13.f128567g
            if (r0 != 0) goto L87
            goto Lcc
        L87:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r11.add(r3)
            java.util.Collections.reverse(r11)
            java.lang.Object[] r4 = r11.toArray()
            java.lang.String r5 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel"
            java.lang.String r6 = "setTextHintAndColor"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "android/view/View_EXEC_"
            java.lang.String r9 = "setVisibility"
            java.lang.String r10 = "(I)V"
            r3 = r0
            ie0.a.d(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r2 = r11.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.setVisibility(r2)
            java.lang.String r4 = "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel"
            java.lang.String r5 = "setTextHintAndColor"
            java.lang.String r6 = "()V"
            java.lang.String r7 = "android/view/View_EXEC_"
            java.lang.String r8 = "setVisibility"
            java.lang.String r9 = "(I)V"
            ie0.a.f(r3, r4, r5, r6, r7, r8, r9)
        Lcc:
            boolean r0 = r13.f128578u
            if (r0 != 0) goto Ld5
            r13.f128578u = r1
            java.lang.System.currentTimeMillis()
        Ld5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.voice.FinderLiveVoiceInputPanel.e():void");
    }

    public final t getMPhoneStateListener() {
        return this.mPhoneStateListener;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final void setCallback(r rVar) {
        this.f128571n = rVar;
    }

    public final void setCloseBtnListener(View.OnClickListener listener) {
        o.g(listener, "listener");
        View view = this.f128566f;
        if (view != null) {
            view.setOnClickListener(listener);
        }
    }

    public final void setMPhoneStateListener(t tVar) {
        this.mPhoneStateListener = tVar;
    }

    public final void setPortHeightPX(int i16) {
        if (this.G != i16) {
            this.G = i16;
        }
    }

    public final void setTextArea(MMEditText view) {
        o.g(view, "view");
        this.f128572o = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveVoiceInputPanel(Context context, AttributeSet attributeSet, int i16) {
        TextView textView;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f128564d = "MicroMsg.FinderLiveVoiceInputPanel";
        this.f128576s = "voiceinput_downdistance_content";
        this.f128580w = "";
        ArrayList arrayList = new ArrayList();
        this.B = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.C = arrayList2;
        this.D = new a0(this);
        this.F = new z(this);
        this.G = is4.a.b(getContext(), gd.d.CTRL_INDEX);
        this.f128574q = context;
        View.inflate(getContext(), R.layout.ed7, this);
        this.f128566f = findViewById(R.id.p5p);
        this.f128567g = findViewById(R.id.p5o);
        this.f128569i = (TextView) findViewById(R.id.p5s);
        this.f128570m = findViewById(R.id.u5q);
        TextView textView2 = (TextView) findViewById(R.id.p5u);
        this.f128568h = textView2;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        View view = this.f128567g;
        if (view != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/voice/FinderLiveVoiceInputPanel", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView3 = this.f128568h;
        if (textView3 != null) {
            textView3.setOnClickListener(new u(this));
        }
        View view2 = this.f128567g;
        if (view2 != null) {
            view2.setOnClickListener(new v(this));
        }
        TextView textView4 = this.f128569i;
        if (textView4 != null) {
            textView4.setOnClickListener(new y(this));
        }
        Context context2 = getContext();
        o.f(context2, "getContext(...)");
        this.f128582y = new c(context2);
        System.nanoTime();
        c();
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("VoiceInputLanguageSupportType", 1);
        if (k2.j()) {
            arrayList.add(getContext().getString(R.string.no2));
            arrayList2.add(1);
            if ((iB & 2) != 0) {
                arrayList.add(getContext().getString(R.string.no1));
                arrayList2.add(2);
            }
            if ((iB & 4) != 0) {
                arrayList.add(getContext().getString(R.string.no3));
                arrayList2.add(4);
            }
            if ((iB & 8) != 0) {
                arrayList.add(getContext().getString(R.string.no4));
                arrayList2.add(8);
            }
        } else if (o.b(k2.d(), "en")) {
            arrayList.add(getContext().getString(R.string.no3));
            arrayList2.add(4);
            arrayList.add(getContext().getString(R.string.no2));
            arrayList2.add(1);
            if ((iB & 2) != 0) {
                arrayList.add(getContext().getString(R.string.no1));
                arrayList2.add(2);
            }
        }
        this.A = 0;
        TextView textView5 = this.f128569i;
        if (textView5 != null) {
            String str = (String) ph5.n0.Y(arrayList, 0);
            textView5.setText(str != null ? str : "");
        }
        Integer num = (Integer) ph5.n0.Y(arrayList2, this.A);
        if (num != null) {
            int iIntValue = num.intValue();
            FinderLiveVoiceInputLayout finderLiveVoiceInputLayout = this.f128565e;
            if (finderLiveVoiceInputLayout != null) {
                finderLiveVoiceInputLayout.setLangType(iIntValue);
            }
        }
        if (arrayList2.size() >= 2 || (textView = this.f128569i) == null) {
            return;
        }
        textView.setVisibility(8);
    }
}
