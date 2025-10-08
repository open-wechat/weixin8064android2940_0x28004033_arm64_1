package iw0;

import android.text.Selection;
import android.text.SpannableString;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import com.tencent.mm.pluginsdk.ui.z2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.thumbplayer.utils.TPGlobalEventNofication;
import gw0.u;
import gw0.v;
import java.io.IOException;
import java.util.List;
import java.util.Objects;
import ph5.z;

/* loaded from: classes3.dex */
public final class f implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f273147a;

    public f(i iVar) {
        this.f273147a = iVar;
    }

    @Override // gw0.b
    public void a(String[] lst, List voiceIdSet) throws IOException {
        z2 z2Var;
        kotlin.jvm.internal.o.g(lst, "lst");
        kotlin.jvm.internal.o.g(voiceIdSet, "voiceIdSet");
        String strY = z.Y(lst, "", null, null, 0, null, null, 62, null);
        z.u0(lst).toString();
        voiceIdSet.toString();
        if (strY.length() == 0) {
            return;
        }
        i iVar = this.f273147a;
        SpeechInputLayout speechInputLayout = iVar.f273156c;
        if (speechInputLayout != null && (z2Var = speechInputLayout.f179542o) != null) {
            z2Var.d();
        }
        iVar.f273169p = true;
        iVar.getClass();
        MMEditText mMEditText = iVar.f273155b;
        if (mMEditText != null) {
            j[] jVarArr = (j[]) mMEditText.getText().getSpans(0, mMEditText.getText().length(), j.class);
            j jVar = jVarArr != null ? (j) z.L(jVarArr) : null;
            SpannableString spannableString = new SpannableString(strY);
            spannableString.setSpan(new j(), 0, spannableString.length(), 33);
            int selectionEnd = Selection.getSelectionEnd(mMEditText.getText());
            Objects.toString(mMEditText.getText());
            if (selectionEnd == -1) {
                selectionEnd = mMEditText.getText().length();
            }
            int length = spannableString.length();
            if (jVar == null) {
                iVar.f273168o = 0;
                iVar.g(spannableString, -1, selectionEnd);
                return;
            }
            int spanStart = mMEditText.getText().getSpanStart(jVar);
            int spanEnd = mMEditText.getText().getSpanEnd(jVar);
            if (length > spanEnd - spanStart) {
                iVar.g(spannableString, spanStart, spanEnd);
                return;
            }
            if (spanStart == -1 || spanEnd == -1) {
                mMEditText.getText().insert(selectionEnd, spannableString);
            } else {
                mMEditText.getText().replace(spanStart, spanEnd, spannableString);
            }
            iVar.f273168o = Math.min(iVar.f273168o, length);
        }
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void c(String str, boolean z16, boolean z17) {
    }

    @Override // gw0.b
    public void d() {
        zs4.b.g(new e(this.f273147a));
    }

    @Override // gw0.b
    public void e(int i16) {
        SpeechInputLayout speechInputLayout;
        z2 z2Var;
        int i17;
        i iVar = this.f273147a;
        SpeechInputLayout speechInputLayout2 = iVar.f273156c;
        int curV2TStatus = speechInputLayout2 != null ? speechInputLayout2.getCurV2TStatus() : 0;
        m2.j("MicroMsg.SpeechInputHelper", "onRecognize Finish curV2TStatus:" + curV2TStatus + ", endFlag:" + i16, null);
        if (curV2TStatus >= 2) {
            v vVar = iVar.f273166m;
            if (vVar != null) {
                if (i16 == 2) {
                    i17 = 100002;
                } else {
                    i17 = i16 == 3 ? TPGlobalEventNofication.EVENT_ID_UPC_CHANGED : 100001;
                }
                vVar.g(i17);
            }
            SpeechInputLayout speechInputLayout3 = iVar.f273156c;
            if (speechInputLayout3 != null) {
                speechInputLayout3.d(1);
            }
            if (!(i16 == 2) || (speechInputLayout = iVar.f273156c) == null || (z2Var = speechInputLayout.f179542o) == null) {
                return;
            }
            z2Var.b();
        }
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        m2.e("MicroMsg.SpeechInputHelper", "onError() called with: localCode = " + i16 + ", errType = " + i17 + ", errCode = " + i18 + ", voiceid = " + j16, null);
        zs4.b.g(new d(this.f273147a, i16, i18, i17));
    }

    @Override // gw0.b
    public void g() {
    }
}
