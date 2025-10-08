package k55;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import com.tencent.mm.ui.kk;

/* loaded from: classes12.dex */
public final class p implements InputConnection {

    /* renamed from: a, reason: collision with root package name */
    public final InputConnection f286506a;

    public p(InputConnection ic6) {
        kotlin.jvm.internal.o.g(ic6, "ic");
        this.f286506a = ic6;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        return this.f286506a.beginBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i16) {
        return this.f286506a.clearMetaKeyStates(i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f286506a.closeConnection();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(CompletionInfo completionInfo) {
        return this.f286506a.commitCompletion(completionInfo);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(InputContentInfo p06, int i16, Bundle bundle) {
        kotlin.jvm.internal.o.g(p06, "p0");
        return this.f286506a.commitContent(p06, i16, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(CorrectionInfo correctionInfo) {
        return this.f286506a.commitCorrection(correctionInfo);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i16) {
        return this.f286506a.commitText(charSequence, i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i16, int i17) {
        return this.f286506a.deleteSurroundingText(i16, i17);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i16, int i17) {
        return this.f286506a.deleteSurroundingTextInCodePoints(i16, i17);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return this.f286506a.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        return this.f286506a.finishComposingText();
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i16) {
        return this.f286506a.getCursorCapsMode(i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i16) {
        return this.f286506a.getExtractedText(extractedTextRequest, i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public Handler getHandler() {
        return this.f286506a.getHandler();
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getSelectedText(int i16) {
        return this.f286506a.getSelectedText(i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextAfterCursor(int i16, int i17) {
        try {
            return this.f286506a.getTextAfterCursor(i16, i17);
        } catch (Throwable th6) {
            kk.d("SafeProxyInputConnection", th6, "getTextAfterCursor err", new Object[0]);
            return "";
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public CharSequence getTextBeforeCursor(int i16, int i17) {
        try {
            return this.f286506a.getTextBeforeCursor(i16, i17);
        } catch (Throwable th6) {
            kk.d("SafeProxyInputConnection", th6, "getTextBeforeCursor err", new Object[0]);
            return "";
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i16) {
        return this.f286506a.performContextMenuAction(i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i16) {
        return this.f286506a.performEditorAction(i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(String str, Bundle bundle) {
        return this.f286506a.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z16) {
        return this.f286506a.reportFullscreenMode(z16);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i16) {
        return this.f286506a.requestCursorUpdates(i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        return this.f286506a.sendKeyEvent(keyEvent);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i16, int i17) {
        return this.f286506a.setComposingRegion(i16, i17);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(CharSequence charSequence, int i16) {
        return this.f286506a.setComposingText(charSequence, i16);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i16, int i17) {
        return this.f286506a.setSelection(i16, i17);
    }
}
