package cf1;

import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;

/* loaded from: classes9.dex */
public final class j implements jf1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BizAudioFlutterActivity f23332a;

    public j(BizAudioFlutterActivity bizAudioFlutterActivity) {
        this.f23332a = bizAudioFlutterActivity;
    }

    @Override // jf1.b
    public void a() {
        int i16 = BizAudioFlutterActivity.f86947y;
        BizAudioFlutterActivity bizAudioFlutterActivity = this.f23332a;
        bizAudioFlutterActivity.finish();
        bizAudioFlutterActivity.overridePendingTransition(-1, -1);
    }

    @Override // jf1.b
    public void onAnimationEnd() {
        int i16 = BizAudioFlutterActivity.f86947y;
        BizAudioFlutterActivity bizAudioFlutterActivity = this.f23332a;
        bizAudioFlutterActivity.finish();
        bizAudioFlutterActivity.overridePendingTransition(-1, -1);
    }

    @Override // jf1.b
    public void onAnimationStart() {
        BizAudioFlutterActivity bizAudioFlutterActivity = this.f23332a;
        String str = bizAudioFlutterActivity.f86948v;
        bizAudioFlutterActivity.P6();
    }
}
