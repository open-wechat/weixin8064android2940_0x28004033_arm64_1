package iw0;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Vibrator;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import gw0.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import ph5.n0;
import pp4.u;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a */
    public Context f273154a;

    /* renamed from: b */
    public MMEditText f273155b;

    /* renamed from: c */
    public SpeechInputLayout f273156c;

    /* renamed from: d */
    public boolean f273157d;

    /* renamed from: e */
    public int f273158e;

    /* renamed from: f */
    public int f273159f;

    /* renamed from: g */
    public boolean f273160g;

    /* renamed from: l */
    public Vibrator f273165l;

    /* renamed from: m */
    public v f273166m;

    /* renamed from: n */
    public q2 f273167n;

    /* renamed from: o */
    public int f273168o;

    /* renamed from: p */
    public boolean f273169p;

    /* renamed from: h */
    public String f273161h = "";

    /* renamed from: i */
    public final int[] f273162i = new int[2];

    /* renamed from: j */
    public final int[] f273163j = new int[2];

    /* renamed from: k */
    public final q3 f273164k = new q3(Looper.getMainLooper());

    /* renamed from: q */
    public final b f273170q = new b(this);

    public final boolean a() {
        SpeechInputLayout speechInputLayout;
        SpeechInputLayout speechInputLayout2;
        MMEditText mMEditText = this.f273155b;
        if (mMEditText != null) {
            SpeechInputLayout speechInputLayout3 = this.f273156c;
            int curV2TStatus = speechInputLayout3 != null ? speechInputLayout3.getCurV2TStatus() : 0;
            int selectionStart = mMEditText.getSelectionStart();
            Layout layout = mMEditText.getLayout();
            if (layout != null && selectionStart != -1) {
                int lineForOffset = layout.getLineForOffset(selectionStart);
                float primaryHorizontal = layout.getPrimaryHorizontal(selectionStart);
                int lineBottom = layout.getLineBottom(lineForOffset);
                SpeechInputLayout speechInputLayout4 = this.f273156c;
                int[] iArr = this.f273162i;
                if (speechInputLayout4 != null) {
                    speechInputLayout4.getLocationOnScreen(iArr);
                }
                int[] iArr2 = this.f273163j;
                mMEditText.getLocationOnScreen(iArr2);
                if (primaryHorizontal + iArr2[0] > iArr[0] - lk.e(this.f273154a, R.dimen.c8) && lineBottom + iArr2[1] > iArr[1]) {
                    if (curV2TStatus == 1 && (speechInputLayout2 = this.f273156c) != null) {
                        speechInputLayout2.d(0);
                    }
                    return true;
                }
                if (this.f273169p && curV2TStatus == 0 && (speechInputLayout = this.f273156c) != null) {
                    speechInputLayout.d(1);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i16) {
        if (this.f273169p) {
            jw0.j jVar = jw0.j.f284401a;
            String userName = this.f273161h;
            boolean z16 = this.f273160g;
            kotlin.jvm.internal.o.g(userName, "userName");
            u2 u2Var = jw0.j.f284405e;
            String str = (String) u2Var.get(userName);
            ArrayList arrayList = jw0.j.f284402b;
            String strE0 = n0.e0(arrayList, "#", null, null, 0, null, jw0.f.f284397d, 30, null);
            boolean z17 = true;
            if ((str == null || wk5.n0.K(str)) == true || wk5.n0.K(strE0)) {
                if ((str == null || wk5.n0.K(str)) == true) {
                    str = strE0;
                } else {
                    kotlin.jvm.internal.o.d(str);
                }
            } else {
                str = str + '#' + strE0;
            }
            u2 u2Var2 = jw0.j.f284406f;
            String str2 = (String) u2Var2.get(userName);
            ArrayList arrayList2 = jw0.j.f284403c;
            String strE02 = n0.e0(arrayList2, "#", null, null, 0, null, jw0.e.f284396d, 30, null);
            if ((str2 == null || wk5.n0.K(str2)) == true || wk5.n0.K(strE02)) {
                if (str2 != null && !wk5.n0.K(str2)) {
                    z17 = false;
                }
                if (z17) {
                    str2 = strE02;
                } else {
                    kotlin.jvm.internal.o.d(str2);
                }
            } else {
                str2 = str2 + '#' + strE02;
            }
            m2.j("MicroMsg.VoiceInputReporter", "reportVoiceInputSend userName:%s, textCount:%s, change:%s, sceneList:%s, voiceIdList:%s", userName, Integer.valueOf(i16), Boolean.valueOf(z16), str2, str);
            HashMap map = new HashMap();
            map.put("view_id", "speech_to_text_button");
            map.put("voiceid_list", str);
            map.put("text_cnt", Integer.valueOf(i16));
            map.put("stt_has_change", Integer.valueOf(z16 ? 1 : 0));
            map.put("stt_trig_scenes_list", str2);
            map.put("chat_username", userName);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("stt_send_success", map, 35268);
            u2Var.remove(userName);
            u2Var2.remove(userName);
            arrayList.clear();
            arrayList2.clear();
        }
    }

    public final void c(Context context, int i16, MMEditText mMEditText, SpeechInputLayout speechInputLayout, String userName) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f273154a = context;
        this.f273158e = i16;
        this.f273155b = mMEditText;
        this.f273156c = speechInputLayout;
        this.f273161h = userName;
        m2.j("MicroMsg.SpeechInputHelper", "setSpeechInputListener() called with: voiceInputScene = " + i16, null);
        MMEditText mMEditText2 = this.f273155b;
        if (mMEditText2 != null) {
            mMEditText2.addTextChangedListener(this.f273170q);
        }
        jw0.j.f284401a.c();
        jw0.j.f284402b.clear();
        jw0.j.f284403c.clear();
    }

    public final void d() {
        Context context = this.f273154a;
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = context != null ? context.getString(R.string.ob2) : null;
        c4 c4VarC = b4Var.c();
        jw0.j jVar = jw0.j.f284401a;
        kotlin.jvm.internal.o.d(c4VarC);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(c4VarC, "Abnormal_toast_exposure");
        aVar.ae(c4VarC, 32, 35268);
    }

    public final void e(int i16) {
        this.f273157d = false;
        if (gp.b.C(this.f273154a) || gp.b.v(this.f273154a) || gp.b.e(this.f273154a) || gp.b.z(this.f273154a)) {
            m2.s("MicroMsg.SpeechInputHelper", "voip is running, cann't record voice", null);
            SpeechInputLayout speechInputLayout = this.f273156c;
            if (speechInputLayout != null) {
                speechInputLayout.d(i16);
                return;
            }
            return;
        }
        if (!w4.s(this.f273154a)) {
            d();
            SpeechInputLayout speechInputLayout2 = this.f273156c;
            if (speechInputLayout2 != null) {
                speechInputLayout2.d(i16);
                return;
            }
            return;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = this.f273154a;
        ((g70.f) jVar).getClass();
        if (!u.d(context, "android.permission.RECORD_AUDIO", true)) {
            Context context2 = this.f273154a;
            if (context2 instanceof Activity) {
                ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                u.i((Activity) context2, "android.permission.RECORD_AUDIO", 80);
                return;
            }
            m2.s("MicroMsg.SpeechInputHelper", "context !is Activity", null);
            SpeechInputLayout speechInputLayout3 = this.f273156c;
            if (speechInputLayout3 != null) {
                speechInputLayout3.d(i16);
                return;
            }
            return;
        }
        this.f273169p = true;
        if (this.f273165l == null) {
            Context context3 = this.f273154a;
            Object systemService = context3 != null ? context3.getSystemService("vibrator") : null;
            if (systemService != null) {
                this.f273165l = (Vibrator) systemService;
            }
        }
        this.f273166m = new v(this.f273158e, this.f273159f, this.f273161h, new f(this));
        MMEditText mMEditText = this.f273155b;
        if (mMEditText != null) {
            mMEditText.f();
            mMEditText.setInputListener(new c(this));
        }
        v vVar = this.f273166m;
        if (vVar != null) {
            vVar.start();
        }
    }

    public final void f() {
        this.f273157d = true;
        MMEditText mMEditText = this.f273155b;
        if (mMEditText != null) {
            Object[] spans = mMEditText.getText().getSpans(0, mMEditText.getText().length(), j.class);
            kotlin.jvm.internal.o.f(spans, "getSpans(...)");
            for (Object obj : spans) {
                mMEditText.getText().removeSpan(obj);
            }
        }
        v vVar = this.f273166m;
        if (vVar != null) {
            vVar.cancel(true);
        }
        q2 q2Var = this.f273167n;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f273167n = null;
    }

    public final void g(CharSequence charSequence, int i16, int i17) {
        CharSequence string;
        MMEditText mMEditText = this.f273155b;
        if (mMEditText != null) {
            if (this.f273157d) {
                m2.e("MicroMsg.SpeechInputHelper", "updateWordToWord() called with isStopRecord !!", null);
                return;
            }
            if (i16 != -1 && this.f273168o == 0) {
                this.f273168o = i17 - i16;
            }
            int i18 = this.f273168o;
            int length = charSequence.length() - this.f273168o;
            charSequence.toString();
            Objects.toString(mMEditText.getText());
            if (2 <= length && length < 11) {
                int i19 = this.f273168o + 1;
                this.f273168o = i19;
                string = charSequence.subSequence(0, i19).toString();
            } else {
                this.f273168o = charSequence.length();
                string = charSequence;
            }
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new j(), 0, spannableString.length(), 33);
            Editable text = mMEditText.getText();
            int length2 = text != null ? text.length() : 0;
            if (i16 != -1) {
                int iF = ji5.p.f(i16, 0, length2);
                int iF2 = ji5.p.f(i18 + i16, iF, length2);
                Editable text2 = mMEditText.getText();
                if (text2 != null) {
                    text2.replace(iF, iF2, spannableString);
                }
            } else if (i18 == 0) {
                int iF3 = ji5.p.f(i17, 0, length2);
                Editable text3 = mMEditText.getText();
                if (text3 != null) {
                    text3.insert(iF3, spannableString);
                }
            } else {
                int iF4 = ji5.p.f(i17, 0, length2);
                int iF5 = ji5.p.f(i18 + i17, iF4, length2);
                if (iF4 >= length2) {
                    Editable text4 = mMEditText.getText();
                    if (text4 != null) {
                        text4.insert(length2, spannableString);
                    }
                } else {
                    Editable text5 = mMEditText.getText();
                    if (text5 != null) {
                        text5.replace(iF4, iF5, spannableString);
                    }
                }
            }
            int length3 = charSequence.length() - this.f273168o;
            if (length3 > 0) {
                this.f273164k.postDelayed(new h(this, charSequence, i16, i17), length3 > 5 ? 40L : 60L);
            }
        }
    }

    public final void h(int i16) {
        SpeechInputLayout speechInputLayout = this.f273156c;
        if ((speechInputLayout != null ? speechInputLayout.getCurV2TStatus() : 0) >= 2) {
            return;
        }
        this.f273159f = i16;
        SpeechInputLayout speechInputLayout2 = this.f273156c;
        if (speechInputLayout2 != null) {
            speechInputLayout2.d(2);
        }
    }

    public final void i(int i16) {
        SpeechInputLayout speechInputLayout = this.f273156c;
        if ((speechInputLayout != null ? speechInputLayout.getCurV2TStatus() : 0) < 2) {
            return;
        }
        v vVar = this.f273166m;
        if (vVar != null) {
            vVar.g(i16);
        }
        SpeechInputLayout speechInputLayout2 = this.f273156c;
        if (speechInputLayout2 != null) {
            speechInputLayout2.d(1);
        }
    }
}
