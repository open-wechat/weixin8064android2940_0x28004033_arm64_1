package com.tencent.mm.plugin.emojicapture.ui;

import android.view.KeyEvent;
import av1.g;
import av1.v;
import bv1.f;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.HardCoderSystemEvent;
import com.tencent.mm.plugin.emojicapture.api.EmojiCaptureReporter;
import com.tencent.mm.plugin.emojicapture.proxy.EmojiCaptureReceiver;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureContainer;
import com.tencent.mm.plugin.emojicapture.ui.capture.CaptureDecoration;
import com.tencent.mm.plugin.emojicapture.ui.capture.EditorStickerView;
import com.tencent.mm.plugin.emojicapture.ui.editor.CaptureEditorContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.text.FontAnimTextView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import cv1.m;
import dl.ih;
import h70.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lm0.b;
import pp4.u;
import pu4.i;
import qu4.e;
import tw4.a;
import vn.v1;
import vu1.c;
import vu1.d;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/EmojiCaptureUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "cv1/h", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiCaptureUI extends MMActivity {

    /* renamed from: v */
    public static final /* synthetic */ int f93063v = 0;

    /* renamed from: f */
    public CaptureContainer f93065f;

    /* renamed from: g */
    public CaptureEditorContainer f93066g;

    /* renamed from: h */
    public vu1.a f93067h;

    /* renamed from: i */
    public c f93068i;

    /* renamed from: m */
    public int f93069m;

    /* renamed from: n */
    public long f93070n;

    /* renamed from: p */
    public boolean f93072p;

    /* renamed from: q */
    public String f93073q;

    /* renamed from: r */
    public EmojiCaptureReceiver f93074r;

    /* renamed from: u */
    public final EmojiCaptureUI$hardCoderSystemEventListener$1 f93077u;

    /* renamed from: e */
    public final String f93064e = "MicroMsg.EmojiCaptureUI";

    /* renamed from: o */
    public int f93071o = 2;

    /* renamed from: s */
    public final EmojiCaptureReporter f93075s = new EmojiCaptureReporter();

    /* renamed from: t */
    public final m f93076t = new m(this);

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI$hardCoderSystemEventListener$1] */
    public EmojiCaptureUI() {
        final b0 b0Var = b0.f50648d;
        this.f93077u = new IListener<HardCoderSystemEvent>(b0Var) { // from class: com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI$hardCoderSystemEventListener$1
            {
                this.__eventId = -637576831;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EmojiCaptureUI emojiCaptureUI;
                CaptureContainer captureContainer;
                HardCoderSystemEvent event = (HardCoderSystemEvent) iEvent;
                o.g(event, "event");
                ih ihVar = event.f51779g;
                if (ihVar == null || (captureContainer = (emojiCaptureUI = this.f93078d).f93065f) == null) {
                    return false;
                }
                m2.j(emojiCaptureUI.f93064e, "summerhardcoder system event [%s] BackCamera[%s]", Integer.valueOf(ihVar.f213152a), Boolean.valueOf(captureContainer.f93118z));
                if (ihVar.f213152a != 1 || !captureContainer.f93118z) {
                    return false;
                }
                captureContainer.e();
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(-1, R.anim.n);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return v1.f384934b.O ? 7 : 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a6a;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x000f  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            r4 = this;
            vu1.c r0 = r4.f93068i
            r1 = 0
            if (r0 == 0) goto Lf
            av1.v r0 = (av1.v) r0
            boolean r0 = r0.f()
            r2 = 1
            if (r0 != r2) goto Lf
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r2 != 0) goto L19
            cv1.m r0 = r4.f93076t
            r2 = 2
            r3 = 0
            cv1.h.a(r0, r1, r3, r2, r3)
        L19:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI.onBackPressed():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04e0  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r26) {
        /*
            Method dump skipped, instructions count: 1279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emojicapture.ui.EmojiCaptureUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        dead();
        super.onDestroy();
        vu1.a aVar = this.f93067h;
        if (aVar != null) {
            g gVar = (g) aVar;
            gVar.f9551k.d();
            f fVar = gVar.f9552l;
            if (fVar != null) {
                fVar.f18236a = null;
            }
        }
        CaptureContainer captureContainer = this.f93065f;
        if (captureContainer != null) {
            EditorStickerView editorStickerView = captureContainer.f93106n;
            editorStickerView.getClass();
            i.f330806a.f(editorStickerView.f93139v);
            editorStickerView.f93131n.getClass();
            e.f340420h = null;
        }
        c cVar = this.f93068i;
        if (cVar != null) {
            v vVar = (v) cVar;
            m2.j("MicroMsg.EditorPresenter", "destroy", null);
            d dVar = vVar.f9592b;
            EmojiVideoPlayTextureView f93155h = dVar.getF93155h();
            if (f93155h != null) {
                f93155h.stop();
            }
            dVar.getF93156i().b();
            CaptureEditorContainer captureEditorContainer = (CaptureEditorContainer) dVar;
            StringBuilder sb6 = new StringBuilder("destroy ");
            ChatFooterPanel chatFooterPanel = captureEditorContainer.f93165u;
            sb6.append(chatFooterPanel);
            m2.j(captureEditorContainer.f93151d, sb6.toString(), null);
            chatFooterPanel.a();
            vVar.f9602l.getClass();
            kq.e.f293510a.b(vVar.f9603m.f439721b, vVar.f9605o);
        }
        EmojiCaptureReceiver emojiCaptureReceiver = this.f93074r;
        if (emojiCaptureReceiver != null) {
            unregisterReceiver(emojiCaptureReceiver);
        }
        m2.j("MicroMsg.EmojiCaptureDetailIDKeyStat", "markEmojiCaptureUIOnDestroy", null);
        g0.INSTANCE.B(1012L, 1L, 1L);
        b.f298742a.c();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent event) {
        o.g(event, "event");
        if (v1.f384934b.f384773f == 1 && i16 == 700) {
            CaptureContainer captureContainer = this.f93065f;
            if ((captureContainer != null && captureContainer.f93118z) && captureContainer != null) {
                captureContainer.e();
            }
        }
        return super.onKeyDown(i16, event);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f93069m != 0) {
            c cVar = this.f93068i;
            if (cVar != null) {
                ((v) cVar).g();
                return;
            }
            return;
        }
        CaptureContainer captureContainer = this.f93065f;
        if (captureContainer != null) {
            m2.j(captureContainer.f93099d, "PauseCapture", null);
            CaptureDecoration f93108p = captureContainer.getF93108p();
            f93108p.f93119v.b();
            FontAnimTextView fontAnimTextView = f93108p.f93120w;
            fontAnimTextView.removeCallbacks(fontAnimTextView.f93238g);
            captureContainer.f93117y.k();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f93069m != 0) {
            c cVar = this.f93068i;
            if (cVar != null) {
                ((v) cVar).h();
                return;
            }
            return;
        }
        ((g70.f) ((j) n0.c(j.class))).getClass();
        if (!u.h(this, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
            m2.j(this.f93064e, "initOnCreateAfterConnected: no permission", null);
            return;
        }
        CaptureContainer captureContainer = this.f93065f;
        if (captureContainer != null) {
            captureContainer.d();
        }
    }
}
