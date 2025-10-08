package cv1;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes10.dex */
public final class m implements h {

    /* renamed from: a, reason: collision with root package name */
    public r3 f206414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiCaptureUI f206415b;

    public m(EmojiCaptureUI emojiCaptureUI) {
        this.f206415b = emojiCaptureUI;
    }

    public void b() {
        r3 r3Var = this.f206414a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        m2.j(this.f206415b.f93064e, "dismissLoading: " + this.f206414a, null);
    }

    public void c(boolean z16, String str) {
        Intent intent = new Intent();
        EmojiCaptureUI emojiCaptureUI = this.f206415b;
        if (z16) {
            intent.putExtra("key_enter_time", emojiCaptureUI.f93070n);
            intent.putExtra("gif_md5", str);
            emojiCaptureUI.setResult(-1, intent);
        } else {
            EmojiCaptureReporter emojiCaptureReporter = emojiCaptureUI.f93075s;
            long jCurrentTimeMillis = System.currentTimeMillis();
            EmojiCaptureReporter emojiCaptureReporter2 = emojiCaptureUI.f93075s;
            long j16 = emojiCaptureReporter2.f93041d;
            emojiCaptureReporter.f93050p = jCurrentTimeMillis - j16;
            EmojiCaptureReporter.b(6, j16, emojiCaptureReporter2.f93050p, 0L, 0L, 0L, 0L, 0, 0, emojiCaptureReporter2.G);
            emojiCaptureUI.setResult(0);
        }
        emojiCaptureUI.finish();
    }

    public void d() {
        EmojiCaptureUI emojiCaptureUI = this.f206415b;
        m2.j(emojiCaptureUI.f93064e, "go2Capture", null);
        CaptureContainer captureContainer = emojiCaptureUI.f93065f;
        if (captureContainer != null) {
            captureContainer.setVisibility(0);
        }
        CaptureEditorContainer captureEditorContainer = emojiCaptureUI.f93066g;
        if (captureEditorContainer != null) {
            captureEditorContainer.setVisibility(8);
        }
        CaptureContainer captureContainer2 = emojiCaptureUI.f93065f;
        if (captureContainer2 != null) {
            captureContainer2.d();
        }
        emojiCaptureUI.f93069m = 0;
    }

    public void e(String str) {
        vu1.c cVar = this.f206415b.f93068i;
        if (cVar != null) {
            av1.v vVar = (av1.v) cVar;
            m2.j("MicroMsg.EditorPresenter", "voice text callback", null);
            vVar.c(str, new av1.p(vVar, str));
        }
    }

    public void f(Context context, CharSequence msg, boolean z16, int i16, DialogInterface.OnCancelListener onCancelListener) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        ah0.v.V(new l(this, context, msg, z16, i16, onCancelListener));
        m2.j(this.f206415b.f93064e, "showLoading: " + this.f206414a, null);
    }
}
