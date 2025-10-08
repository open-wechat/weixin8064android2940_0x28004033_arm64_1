package com.tencent.mm.plugin.fav.ui;

import android.os.Message;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class da extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f95009a;

    /* renamed from: b, reason: collision with root package name */
    public float f95010b;

    /* renamed from: c, reason: collision with root package name */
    public float f95011c;

    /* renamed from: d, reason: collision with root package name */
    public int f95012d;

    /* renamed from: e, reason: collision with root package name */
    public int f95013e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FavVoiceBaseView f95014f;

    public da(FavVoiceBaseView favVoiceBaseView, ba baVar) {
        this.f95014f = favVoiceBaseView;
    }

    public void b() {
        d();
        this.f95009a = false;
        FavVoiceBaseView favVoiceBaseView = this.f95014f;
        favVoiceBaseView.f94884f.setImageResource(R.raw.voicepost_pauseicon);
        favVoiceBaseView.f94884f.setContentDescription(favVoiceBaseView.getContext().getResources().getString(R.string.f46482x5));
        sendEmptyMessage(4096);
    }

    public void c() {
        float f16 = 1.0f - (this.f95011c / this.f95010b);
        FavVoiceBaseView favVoiceBaseView = this.f95014f;
        int width = favVoiceBaseView.f94882d.getWidth();
        this.f95012d = ((int) (f16 * (width - r3))) + this.f95013e;
        favVoiceBaseView.f94885g.setText(p6.b(favVoiceBaseView.getContext(), Math.min((int) Math.ceil(this.f95011c), (int) this.f95010b)));
        favVoiceBaseView.f94883e.setWidth(this.f95012d);
    }

    public void d() {
        this.f95009a = false;
        removeMessages(4096);
        int i16 = FavVoiceBaseView.f94881n;
        FavVoiceBaseView favVoiceBaseView = this.f95014f;
        favVoiceBaseView.getClass();
        this.f95009a = false;
        com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
        float f16 = 0 / 1000.0f;
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        if (f16 > 60.0f) {
            f16 = 60.0f;
        }
        float fRound = Math.round(f16);
        this.f95010b = fRound;
        this.f95011c = fRound;
        this.f95013e = is4.a.b(favVoiceBaseView.getContext(), 3);
        favVoiceBaseView.f94885g.setText(p6.b(favVoiceBaseView.getContext(), (int) this.f95010b));
        favVoiceBaseView.f94884f.setImageResource(R.raw.voicepost_beginicon);
        favVoiceBaseView.f94884f.setContentDescription(favVoiceBaseView.getContext().getResources().getString(R.string.f46491xf));
        favVoiceBaseView.f94883e.setWidth(this.f95013e);
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        this.f95011c = Math.max(0.0f, this.f95011c - 0.256f);
        c();
        if (this.f95011c <= 0.1f) {
            return;
        }
        sendEmptyMessageDelayed(4096, 256L);
    }
}
