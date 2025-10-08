package lb1;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView;
import com.tencent.mm.ui.base.MMFormInputView;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.List;

/* loaded from: classes8.dex */
public final class j1 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f297161a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f297162b;

    /* renamed from: c, reason: collision with root package name */
    public final View f297163c;

    /* renamed from: d, reason: collision with root package name */
    public final MMFormVerifyCodeInputView f297164d;

    /* renamed from: e, reason: collision with root package name */
    public final MMFormInputView f297165e;

    /* renamed from: f, reason: collision with root package name */
    public final MMSwitchBtn f297166f;

    /* renamed from: g, reason: collision with root package name */
    public final Button f297167g;

    /* renamed from: h, reason: collision with root package name */
    public final List f297168h;

    public j1(Context mContext, d0 d0Var) {
        MMSwitchBtn mMSwitchBtn;
        EditText contentEditText;
        EditText contentEditText2;
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f297161a = mContext;
        this.f297162b = d0Var;
        View viewInflate = View.inflate(mContext, R.layout.f44157fr, null);
        this.f297163c = viewInflate;
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView = viewInflate != null ? (MMFormVerifyCodeInputView) viewInflate.findViewById(R.id.f39921yv) : null;
        this.f297164d = mMFormVerifyCodeInputView;
        if (mMFormVerifyCodeInputView != null && (contentEditText2 = mMFormVerifyCodeInputView.getContentEditText()) != null) {
            contentEditText2.setTextColor(mContext.getResources().getColor(R.color.a0b));
        }
        MMFormInputView mMFormInputView = viewInflate != null ? (MMFormInputView) viewInflate.findViewById(R.id.f39923yx) : null;
        this.f297165e = mMFormInputView;
        if (mMFormInputView != null && (contentEditText = mMFormInputView.getContentEditText()) != null) {
            contentEditText.setTextColor(mContext.getResources().getColor(R.color.a0b));
        }
        if (viewInflate == null || (mMSwitchBtn = (MMSwitchBtn) viewInflate.findViewById(R.id.f39922yw)) == null) {
            mMSwitchBtn = null;
        } else {
            qd1.m.f335553l.a(mMSwitchBtn, (4090 & 2) != 0 ? null : null, (4090 & 4) != 0 ? null : null, (4090 & 8) != 0 ? false : false, (4090 & 16) != 0 ? null : null, (4090 & 32) != 0 ? null : null, (4090 & 64) != 0 ? null : Integer.valueOf(R.string.f46000iv), (4090 & 128) != 0 ? null : null, (4090 & 256) != 0 ? null : null, (4090 & 512) != 0 ? null : null, (4090 & 1024) != 0 ? null : null, (4090 & 2048) != 0 ? null : null, (4090 & 4096) == 0 ? Integer.valueOf(R.dimen.f36490c9) : null);
            String string = mContext.getString(R.string.f46275r6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = mContext.getString(R.string.f46277r8);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            mMSwitchBtn.setContentDescription(mMSwitchBtn.f197967x ? string : string2);
            mMSwitchBtn.setSwitchListener(new e1(mMSwitchBtn, string, string2));
        }
        this.f297166f = mMSwitchBtn;
        Button button = viewInflate != null ? (Button) viewInflate.findViewById(R.id.f39920yu) : null;
        this.f297167g = button;
        this.f297168h = o0.f297233a.b();
        if (mMFormVerifyCodeInputView != null) {
            mMFormVerifyCodeInputView.setInputType(3);
        }
        if (mMFormVerifyCodeInputView != null) {
            mMFormVerifyCodeInputView.setSendSmsBtnClickListener(new f1(this));
        }
        if (mMFormVerifyCodeInputView != null) {
            g1 g1Var = new g1(this);
            EditText editText = mMFormVerifyCodeInputView.f82314f;
            if (editText != null) {
                editText.addTextChangedListener(g1Var);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.MMFormVerifyCodeInputView", "watcher : %s, contentET : %s", g1Var, editText);
            }
        }
        if (mMFormInputView != null) {
            mMFormInputView.setInputType(3);
        }
        if (mMFormInputView != null) {
            mMFormInputView.a(new h1(this));
        }
        if (button != null) {
            button.setOnClickListener(new i1(this));
        }
    }
}
