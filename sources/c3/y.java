package c3;

import android.R;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import java.util.ArrayList;
import java.util.List;
import w2.m1;

/* loaded from: classes12.dex */
public final class y implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final m f19343a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f19344b;

    /* renamed from: c, reason: collision with root package name */
    public int f19345c;

    /* renamed from: d, reason: collision with root package name */
    public e0 f19346d;

    /* renamed from: e, reason: collision with root package name */
    public int f19347e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f19348f;

    /* renamed from: g, reason: collision with root package name */
    public final List f19349g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f19350h;

    public y(e0 initState, m eventCallback, boolean z16) {
        kotlin.jvm.internal.o.g(initState, "initState");
        kotlin.jvm.internal.o.g(eventCallback, "eventCallback");
        this.f19343a = eventCallback;
        this.f19344b = z16;
        this.f19346d = initState;
        this.f19349g = new ArrayList();
        this.f19350h = true;
    }

    public final void a(d dVar) {
        this.f19345c++;
        try {
            ((ArrayList) this.f19349g).add(dVar);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i16 = this.f19345c - 1;
        this.f19345c = i16;
        if (i16 == 0) {
            List list = this.f19349g;
            if (!list.isEmpty()) {
                List listT0 = ph5.n0.T0(list);
                j0 j0Var = (j0) this.f19343a;
                j0Var.getClass();
                j0Var.f19302a.f19324d.invoke(listT0);
                ((ArrayList) list).clear();
            }
        }
        return this.f19345c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z16 = this.f19350h;
        if (!z16) {
            return z16;
        }
        this.f19345c++;
        return true;
    }

    public final void c(int i16) {
        sendKeyEvent(new KeyEvent(0, i16));
        sendKeyEvent(new KeyEvent(1, i16));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i16) {
        boolean z16 = this.f19350h;
        if (z16) {
            return false;
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        ((ArrayList) this.f19349g).clear();
        this.f19345c = 0;
        this.f19350h = false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z16 = this.f19350h;
        if (z16) {
            return false;
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo inputContentInfo, int i16, Bundle bundle) {
        kotlin.jvm.internal.o.g(inputContentInfo, "inputContentInfo");
        boolean z16 = this.f19350h;
        if (z16) {
            return false;
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z16 = this.f19350h;
        return z16 ? this.f19344b : z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i16) {
        boolean z16 = this.f19350h;
        if (z16) {
            a(new a(String.valueOf(charSequence), i16));
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i16, int i17) {
        boolean z16 = this.f19350h;
        if (!z16) {
            return z16;
        }
        a(new b(i16, i17));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i16, int i17) {
        boolean z16 = this.f19350h;
        if (!z16) {
            return z16;
        }
        a(new c(i16, i17));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z16 = this.f19350h;
        if (!z16) {
            return z16;
        }
        a(new h());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i16) {
        e0 e0Var = this.f19346d;
        return TextUtils.getCapsMode(e0Var.f19282a.f388478d, m1.f(e0Var.f19283b), i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i16) {
        boolean z16 = (i16 & 1) != 0;
        this.f19348f = z16;
        if (z16) {
            this.f19347e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return q.a(this.f19346d);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i16) {
        if (m1.b(this.f19346d.f19283b)) {
            return null;
        }
        return f0.a(this.f19346d).f388478d;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i16, int i17) {
        return f0.b(this.f19346d, i16).f388478d;
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i16, int i17) {
        return f0.c(this.f19346d, i16).f388478d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i16) {
        boolean z16 = this.f19350h;
        if (z16) {
            z16 = false;
            switch (i16) {
                case R.id.selectAll:
                    a(new b0(0, this.f19346d.f19282a.f388478d.length()));
                    break;
                case R.id.cut:
                    c(com.tencent.mm.plugin.appbrand.jsapi.bio.soter.k.CTRL_INDEX);
                    break;
                case R.id.copy:
                    c(278);
                    break;
                case R.id.paste:
                    c(279);
                    break;
            }
        }
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean performEditorAction(int r4) {
        /*
            r3 = this;
            boolean r0 = r3.f19350h
            if (r0 == 0) goto L28
            r0 = 1
            if (r4 == 0) goto L17
            switch(r4) {
                case 2: goto L15;
                case 3: goto L13;
                case 4: goto L11;
                case 5: goto Lf;
                case 6: goto Ld;
                case 7: goto Lb;
                default: goto La;
            }
        La:
            goto L17
        Lb:
            r4 = 5
            goto L18
        Ld:
            r4 = 7
            goto L18
        Lf:
            r4 = 6
            goto L18
        L11:
            r4 = 4
            goto L18
        L13:
            r4 = 3
            goto L18
        L15:
            r4 = 2
            goto L18
        L17:
            r4 = r0
        L18:
            c3.m r1 = r3.f19343a
            c3.j0 r1 = (c3.j0) r1
            c3.p0 r1 = r1.f19302a
            di5.l r1 = r1.f19325e
            c3.k r2 = new c3.k
            r2.<init>(r4)
            r1.invoke(r2)
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c3.y.performEditorAction(int):boolean");
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z16 = this.f19350h;
        if (z16) {
            return true;
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z16) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i16) {
        boolean z16 = this.f19350h;
        if (z16) {
            return false;
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        boolean z16 = this.f19350h;
        if (!z16) {
            return z16;
        }
        j0 j0Var = (j0) this.f19343a;
        j0Var.getClass();
        ((BaseInputConnection) j0Var.f19302a.f19329i.getValue()).sendKeyEvent(event);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i16, int i17) {
        boolean z16 = this.f19350h;
        if (z16) {
            a(new z(i16, i17));
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i16) {
        boolean z16 = this.f19350h;
        if (z16) {
            a(new a0(String.valueOf(charSequence), i16));
        }
        return z16;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i16, int i17) {
        boolean z16 = this.f19350h;
        if (!z16) {
            return z16;
        }
        a(new b0(i16, i17));
        return true;
    }
}
