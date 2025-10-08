package f03;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.inputmethod.InputConnection;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.t4;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.nk;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.android.wechat.TenpaySecureEditText;
import g4.a1;
import g4.o1;
import gl.d4;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class x0 extends LinearLayout implements t4, TextWatcher, MyKeyboardWindow.IMyKeyboardWindowActionEvent {

    /* renamed from: t */
    public static final /* synthetic */ int f224909t = 0;

    /* renamed from: d */
    public String f224910d;

    /* renamed from: e */
    public Long f224911e;

    /* renamed from: f */
    public String f224912f;

    /* renamed from: g */
    public z0 f224913g;

    /* renamed from: h */
    public long f224914h;

    /* renamed from: i */
    public int f224915i;

    /* renamed from: m */
    public boolean f224916m;

    /* renamed from: n */
    public y0 f224917n;

    /* renamed from: o */
    public TenpaySecureEditText f224918o;

    /* renamed from: p */
    public InputConnection f224919p;

    /* renamed from: q */
    public int f224920q;

    /* renamed from: r */
    public int f224921r;

    /* renamed from: s */
    public boolean f224922s;

    public x0(Context context) {
        super(context);
        this.f224913g = z0.f224929d;
        this.f224921r = 6;
        setId(R.id.pyp);
        setOrientation(1);
        setVisibility(4);
        TenpaySecureEditText tenpaySecureEditText = new TenpaySecureEditText(getContext());
        this.f224918o = tenpaySecureEditText;
        tenpaySecureEditText.setImeOptions(6);
        TenpaySecureEditText tenpaySecureEditText2 = this.f224918o;
        if (tenpaySecureEditText2 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        tenpaySecureEditText2.setInputType(128);
        TenpaySecureEditText tenpaySecureEditText3 = this.f224918o;
        if (tenpaySecureEditText3 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        tenpaySecureEditText3.setMovementMethod(null);
        TenpaySecureEditText tenpaySecureEditText4 = this.f224918o;
        if (tenpaySecureEditText4 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        tenpaySecureEditText4.setBackgroundResource(R.color.a9e);
        TenpaySecureEditText tenpaySecureEditText5 = this.f224918o;
        if (tenpaySecureEditText5 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        tenpaySecureEditText5.setIsPasswordFormat(true, true);
        TenpaySecureEditText tenpaySecureEditText6 = this.f224918o;
        if (tenpaySecureEditText6 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        tenpaySecureEditText6.setImportantForAccessibility(2);
        TenpaySecureEditText tenpaySecureEditText7 = this.f224918o;
        if (tenpaySecureEditText7 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        tenpaySecureEditText7.set993EnvCallBackListener(w0.f224907a);
        u();
        w();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String getEncryptPassword() throws java.security.NoSuchAlgorithmException {
        /*
            r7 = this;
            java.lang.String r0 = r7.f224910d
            java.lang.Long r1 = r7.f224911e
            r2 = 1
            if (r0 == 0) goto L12
            int r3 = r0.length()
            if (r3 != 0) goto Lf
            r3 = r2
            goto L10
        Lf:
            r3 = 0
        L10:
            if (r3 == 0) goto L16
        L12:
            java.lang.String r0 = r7.getSaltTime()
        L16:
            if (r1 == 0) goto L22
            r3 = 0
            long r5 = r1.longValue()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 != 0) goto L2d
        L22:
            long r3 = nt0.kc.a()
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r5
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
        L2d:
            f03.z0 r3 = r7.f224913g
            int r3 = r3.ordinal()
            r4 = 0
            java.lang.String r5 = "tenpaySecureEditText"
            java.lang.String r6 = "getEncryptPassword(...)"
            if (r3 == 0) goto L56
            if (r3 == r2) goto L40
            java.lang.String r0 = ""
            goto L67
        L40:
            com.tenpay.android.wechat.TenpaySecureEditText r2 = r7.f224918o
            if (r2 == 0) goto L52
            com.tenpay.android.wechat.TenpaySecureEditText$EncryptMode r3 = com.tenpay.android.wechat.TenpaySecureEditText.EncryptMode.SM2_WITH_PBKDF2
            long r4 = r1.longValue()
            java.lang.String r0 = r2.getEncryptPassword(r3, r4, r0)
            kotlin.jvm.internal.o.f(r0, r6)
            goto L67
        L52:
            kotlin.jvm.internal.o.o(r5)
            throw r4
        L56:
            com.tenpay.android.wechat.TenpaySecureEditText r2 = r7.f224918o
            if (r2 == 0) goto L68
            com.tenpay.android.wechat.TenpaySecureEditText$EncryptMode r3 = com.tenpay.android.wechat.TenpaySecureEditText.EncryptMode.SM2_WITH_MD5
            long r4 = r1.longValue()
            java.lang.String r0 = r2.getEncryptPassword(r3, r4, r0)
            kotlin.jvm.internal.o.f(r0, r6)
        L67:
            return r0
        L68:
            kotlin.jvm.internal.o.o(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f03.x0.getEncryptPassword():java.lang.String");
    }

    private final JSONObject getHKEncryptPassword() throws JSONException {
        String hKSoftEncryptPassword = "";
        if (this.f224910d == null || this.f224911e == null || this.f224912f == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", -1);
            jSONObject.put("encryptPassword", "");
            jSONObject.put(StateEvent.Name.MESSAGE, "invalid params, please check extra-data required field[pwdNonce\u3001pwdTimestamp\u3001pwdSoftSalt]");
            return jSONObject;
        }
        int iOrdinal = this.f224913g.ordinal();
        if (iOrdinal == 2) {
            TenpaySecureEditText tenpaySecureEditText = this.f224918o;
            if (tenpaySecureEditText == null) {
                kotlin.jvm.internal.o.o("tenpaySecureEditText");
                throw null;
            }
            TenpaySecureEditText.HKSoftEncryMode hKSoftEncryMode = TenpaySecureEditText.HKSoftEncryMode.HKSOFT_RSA2048_WITH_MD5;
            Long l16 = this.f224911e;
            kotlin.jvm.internal.o.d(l16);
            hKSoftEncryptPassword = tenpaySecureEditText.getHKSoftEncryptPassword(hKSoftEncryMode, l16.longValue(), this.f224910d, this.f224912f);
        } else if (iOrdinal == 3) {
            TenpaySecureEditText tenpaySecureEditText2 = this.f224918o;
            if (tenpaySecureEditText2 == null) {
                kotlin.jvm.internal.o.o("tenpaySecureEditText");
                throw null;
            }
            TenpaySecureEditText.HKSoftEncryMode hKSoftEncryMode2 = TenpaySecureEditText.HKSoftEncryMode.HKSOFT_RSA2048_WITH_PBKDF2;
            Long l17 = this.f224911e;
            kotlin.jvm.internal.o.d(l17);
            hKSoftEncryptPassword = tenpaySecureEditText2.getHKSoftEncryptPassword(hKSoftEncryMode2, l17.longValue(), this.f224910d, this.f224912f);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("encryptPassword", hKSoftEncryptPassword);
        return jSONObject2;
    }

    private final String getPasswordHash() {
        TenpaySecureEditText tenpaySecureEditText = this.f224918o;
        if (tenpaySecureEditText == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        String passwordHash = tenpaySecureEditText.getPasswordHash();
        kotlin.jvm.internal.o.f(passwordHash, "getPasswordHash(...)");
        return passwordHash;
    }

    private final String getSaltTime() {
        return String.valueOf((((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_use_safe_time, 0) == 0 ? kc.c() : kc.a()) / 1000);
    }

    private final void setHideOverlayWindows(boolean z16) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lite_app_safe_keyboard_revert_overlay_hidden, false)) {
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "setHideOverlayWindows ignoreOverlay", null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                if (u3.j.a(getContext(), "android.permission.HIDE_OVERLAY_WINDOWS") != 0) {
                    m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "no permission", null);
                    ql3.f.INSTANCE.kvStat(28867, "100");
                } else {
                    Context context = getContext();
                    kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                    ((Activity) context).getWindow().setHideOverlayWindows(z16);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.LiteAppSafePasswordKeyboardPanel", e16, "", new Object[0]);
            }
        }
    }

    private final <_InputEventReceiver extends ee1.b> void setInputEventReceiver(_InputEventReceiver _inputeventreceiver) {
        this.f224919p = _inputeventreceiver != null ? _inputeventreceiver.a() : null;
    }

    private final void setPasswordLength(int i16) {
        this.f224921r = i16;
        u();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws JSONException, NoSuchAlgorithmException {
        v();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    public final long getAppUuid() {
        return this.f224914h;
    }

    public final boolean getForceLightMode() {
        return this.f224916m;
    }

    @Override // android.view.View
    public int getMinimumHeight() {
        return 0;
    }

    public final int getNodeId() {
        return this.f224915i;
    }

    public final z0 getPwdEncryptMode() {
        return this.f224913g;
    }

    public final String getPwdNonce() {
        return this.f224910d;
    }

    public final String getPwdSoftSalt() {
        return this.f224912f;
    }

    public final Long getPwdTimestamp() {
        return this.f224911e;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f224916m) {
            return;
        }
        y0 y0Var = this.f224917n;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("keyboard");
            throw null;
        }
        removeView(y0Var);
        w();
        if (this.f224916m) {
            y0 y0Var2 = this.f224917n;
            if (y0Var2 == null) {
                kotlin.jvm.internal.o.o("keyboard");
                throw null;
            }
            y0Var2.a();
            x();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
    }

    @Override // com.tenpay.android.wechat.MyKeyboardWindow.IMyKeyboardWindowActionEvent
    public int onKeyboardActionGetInputLength() {
        m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "keyboard action", null);
        TenpaySecureEditText tenpaySecureEditText = this.f224918o;
        if (tenpaySecureEditText == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        if (tenpaySecureEditText != null) {
            return tenpaySecureEditText.getInputLength();
        }
        kotlin.jvm.internal.o.o("tenpaySecureEditText");
        throw null;
    }

    @Override // com.tenpay.android.wechat.MyKeyboardWindow.IMyKeyboardWindowActionEvent
    public void onKeyboardActionWithCode(int i16) {
        m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "keyboard action", null);
        TenpaySecureEditText tenpaySecureEditText = this.f224918o;
        if (tenpaySecureEditText == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        if (tenpaySecureEditText != null) {
            tenpaySecureEditText.handlePwdKeyBoardEvent(i16);
        } else {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t4
    public boolean q() {
        WeakHashMap weakHashMap = o1.f235921a;
        return a1.c(this);
    }

    public final void setActivitySecure(boolean z16) {
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_kinda_secure_page_flag, 1) != 1) {
            return;
        }
        if (z16) {
            boolean z17 = (activity.getWindow().getAttributes().flags & 8192) != 0;
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "setActivitySecure isSecure %b", Boolean.valueOf(z17));
            if (!z17) {
                m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "setActivitySecure add secure flag", null);
                activity.getWindow().addFlags(8192);
                this.f224922s = true;
            }
        } else if (this.f224922s) {
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "setActivitySecure clear secure flag", null);
            activity.getWindow().clearFlags(8192);
            this.f224922s = false;
        }
        if (z16) {
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "setHideOverlayWindows: true", null);
            setHideOverlayWindows(true);
        } else {
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "setHideOverlayWindows: false", null);
            setHideOverlayWindows(false);
        }
    }

    public final void setAppUuid(long j16) {
        this.f224914h = j16;
    }

    public final void setForceLightMode(boolean z16) {
        this.f224916m = z16;
        if (z16) {
            y0 y0Var = this.f224917n;
            if (y0Var == null) {
                kotlin.jvm.internal.o.o("keyboard");
                throw null;
            }
            y0Var.a();
            x();
        }
    }

    public final void setNodeId(int i16) {
        this.f224915i = i16;
    }

    public final void setPwdEncryptMode(z0 z0Var) {
        kotlin.jvm.internal.o.g(z0Var, "<set-?>");
        this.f224913g = z0Var;
    }

    public final void setPwdNonce(String str) {
        this.f224910d = str;
    }

    public final void setPwdSoftSalt(String str) {
        this.f224912f = str;
    }

    public final void setPwdTimestamp(Long l16) {
        this.f224911e = l16;
    }

    public final void u() {
        TenpaySecureEditText tenpaySecureEditText = this.f224918o;
        if (tenpaySecureEditText == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        tenpaySecureEditText.setPwdLength(this.f224921r);
        TenpaySecureEditText tenpaySecureEditText2 = this.f224918o;
        if (tenpaySecureEditText2 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        InputFilter[] filters = tenpaySecureEditText2.getFilters();
        kotlin.jvm.internal.o.f(filters, "getFilters(...)");
        List listX0 = ph5.z.x0(filters);
        ArrayList arrayList = (ArrayList) listX0;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (((InputFilter) it.next()) instanceof InputFilter.LengthFilter) {
                break;
            } else {
                i16++;
            }
        }
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(this.f224921r);
        if (i16 >= 0) {
            arrayList.set(i16, lengthFilter);
        } else {
            arrayList.add(lengthFilter);
        }
        TenpaySecureEditText tenpaySecureEditText3 = this.f224918o;
        if (tenpaySecureEditText3 != null) {
            tenpaySecureEditText3.setFilters((InputFilter[]) listX0.toArray(new InputFilter[0]));
        } else {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
    }

    public final void v() throws JSONException, NoSuchAlgorithmException {
        int i16 = this.f224920q;
        TenpaySecureEditText tenpaySecureEditText = this.f224918o;
        if (tenpaySecureEditText == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        boolean z16 = true;
        if (i16 < tenpaySecureEditText.getInputLength()) {
            InputConnection inputConnection = this.f224919p;
            if (inputConnection != null) {
                inputConnection.sendKeyEvent(new KeyEvent(0, 17));
            }
            InputConnection inputConnection2 = this.f224919p;
            if (inputConnection2 != null) {
                inputConnection2.sendKeyEvent(new KeyEvent(1, 17));
            }
        } else {
            InputConnection inputConnection3 = this.f224919p;
            if (inputConnection3 != null) {
                inputConnection3.sendKeyEvent(new KeyEvent(0, 67));
            }
            InputConnection inputConnection4 = this.f224919p;
            if (inputConnection4 != null) {
                inputConnection4.sendKeyEvent(new KeyEvent(1, 67));
            }
        }
        TenpaySecureEditText tenpaySecureEditText2 = this.f224918o;
        if (tenpaySecureEditText2 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        this.f224920q = tenpaySecureEditText2.getInputLength();
        int i17 = this.f224921r;
        TenpaySecureEditText tenpaySecureEditText3 = this.f224918o;
        if (tenpaySecureEditText3 == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        if (i17 != tenpaySecureEditText3.getInputLength() || this.f224914h == 0 || this.f224915i == 0) {
            return;
        }
        z0 z0Var = this.f224913g;
        if (z0Var != z0.f224931f && z0Var != z0.f224932g) {
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.LiteAppSafePasswordKeyboardPanel", "useHKPasswordMode encryptMode=" + this.f224913g, null);
            JSONObject hKEncryptPassword = getHKEncryptPassword();
            hKEncryptPassword.putOpt("passwordHash", getPasswordHash());
            LiteAppCenter.publishEventToTopPage(this.f224914h, this.f224915i, "safe-password-input-complete", hKEncryptPassword);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String encryptPassword = getEncryptPassword();
        String passwordHash = getPasswordHash();
        jSONObject.putOpt("encryptPassword", encryptPassword);
        jSONObject.putOpt("passwordHash", passwordHash);
        LiteAppCenter.publishEventToTopPage(this.f224914h, this.f224915i, "safe-password-input-complete", jSONObject);
    }

    public final void w() {
        setBackgroundColor(getResources().getColor(R.color.BW_100));
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        y0 y0Var = new y0(context);
        this.f224917n = y0Var;
        TenpaySecureEditText tenpaySecureEditText = this.f224918o;
        if (tenpaySecureEditText == null) {
            kotlin.jvm.internal.o.o("tenpaySecureEditText");
            throw null;
        }
        y0Var.setInputEditText(tenpaySecureEditText);
        x();
        int i16 = Build.VERSION.SDK_INT;
        u0 u0Var = new u0(true);
        y0 y0Var2 = this.f224917n;
        if (y0Var2 == null) {
            kotlin.jvm.internal.o.o("keyboard");
            throw null;
        }
        y0Var2.setSecureAccessibility(u0Var);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_revert_password_edittext_event_v2, false)) {
            TenpaySecureEditText tenpaySecureEditText2 = this.f224918o;
            if (tenpaySecureEditText2 == null) {
                kotlin.jvm.internal.o.o("tenpaySecureEditText");
                throw null;
            }
            tenpaySecureEditText2.setIgnoreTextChangeEvent(false);
            TenpaySecureEditText tenpaySecureEditText3 = this.f224918o;
            if (tenpaySecureEditText3 == null) {
                kotlin.jvm.internal.o.o("tenpaySecureEditText");
                throw null;
            }
            tenpaySecureEditText3.addTextChangedListener(this);
        } else {
            TenpaySecureEditText tenpaySecureEditText4 = this.f224918o;
            if (tenpaySecureEditText4 == null) {
                kotlin.jvm.internal.o.o("tenpaySecureEditText");
                throw null;
            }
            tenpaySecureEditText4.setIgnoreTextChangeEvent(true);
            TenpaySecureEditText tenpaySecureEditText5 = this.f224918o;
            if (tenpaySecureEditText5 == null) {
                kotlin.jvm.internal.o.o("tenpaySecureEditText");
                throw null;
            }
            tenpaySecureEditText5.setPasswdInputChangeListener(new v0(this));
            y0 y0Var3 = this.f224917n;
            if (y0Var3 == null) {
                kotlin.jvm.internal.o.o("keyboard");
                throw null;
            }
            y0Var3.setUseEditTextEventMode(this);
        }
        Context context2 = getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context2;
        WindowInsets windowInsetsB = ck.b(activity);
        int iC = (i16 < 30 || windowInsetsB == null) ? nk.c(activity) : windowInsetsB.getInsets(WindowInsets.Type.navigationBars()).bottom;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, is4.a.b(getContext(), -2));
        layoutParams.setMargins(0, 0, 0, iC);
        View view = this.f224917n;
        if (view == null) {
            kotlin.jvm.internal.o.o("keyboard");
            throw null;
        }
        addView(view, layoutParams);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_lite_app_safe_keyboard_revert_delegate_mode, false);
        y0 y0Var4 = this.f224917n;
        if (y0Var4 != null) {
            y0Var4.setUseKeyboardWindowDelegateMode(!zNa);
        } else {
            kotlin.jvm.internal.o.o("keyboard");
            throw null;
        }
    }

    public final void x() {
        y0 y0Var = this.f224917n;
        if (y0Var == null) {
            kotlin.jvm.internal.o.o("keyboard");
            throw null;
        }
        TextView textView = (TextView) y0Var.findViewById(getContext().getResources().getIdentifier("tenpay_keyboard_x", d4.COL_ID, getContext().getPackageName()));
        if (textView != null) {
            if (TextUtils.isEmpty(textView.getText())) {
                textView.setImportantForAccessibility(2);
            } else {
                textView.setImportantForAccessibility(1);
            }
        }
    }

    public final void y(ee1.b bVar) {
        if (bVar == null) {
            return;
        }
        setInputEventReceiver(bVar);
        setVisibility(0);
        setActivitySecure(true);
    }
}
