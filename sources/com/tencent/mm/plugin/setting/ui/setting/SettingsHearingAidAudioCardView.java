package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.media.MediaPlayer;
import android.os.ParcelFileDescriptor;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.VoiceAnimImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010F\u001a\u00020E\u0012\b\u0010H\u001a\u0004\u0018\u00010G\u00a2\u0006\u0004\bI\u0010JB'\b\u0016\u0012\u0006\u0010F\u001a\u00020E\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G\u0012\b\b\u0002\u0010K\u001a\u00020,\u00a2\u0006\u0004\bI\u0010LR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R<\u0010\u001a\u001a\u001c\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R6\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010+\u001a\u00020#2\u0006\u0010$\u001a\u00020#8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u00103\u001a\u00020,2\u0006\u0010$\u001a\u00020,8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00107\u001a\u00020#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R*\u0010;\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b8\u0010\f\u001a\u0004\b9\u0010\u000e\"\u0004\b:\u0010\u0010R\"\u0010=\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b<\u0010\f\u001a\u0004\b=\u0010\u000e\"\u0004\b>\u0010\u0010R\"\u0010B\u001a\u00020#8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b?\u0010&\u001a\u0004\b@\u0010(\"\u0004\bA\u0010*R*\u0010C\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010\f\u001a\u0004\bC\u0010\u000e\"\u0004\bD\u0010\u0010\u00a8\u0006M"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidAudioCardView;", "Landroid/widget/RelativeLayout;", "", "g", "J", "getLoopPlayAutoEnableBtnDelay", "()J", "setLoopPlayAutoEnableBtnDelay", "(J)V", "loopPlayAutoEnableBtnDelay", "", "h", "Z", "isLoopPlay", "()Z", "setLoopPlay", "(Z)V", "Lkotlin/Function3;", "Landroid/view/View;", "Loh5/f0;", "i", "Ldi5/q;", "getOnStateChangedCallback", "()Ldi5/q;", "setOnStateChangedCallback", "(Ldi5/q;)V", "onStateChangedCallback", "Lkotlin/Function2;", "m", "Ldi5/p;", "getOnHasPlayedCallback", "()Ldi5/p;", "setOnHasPlayedCallback", "(Ldi5/p;)V", "onHasPlayedCallback", "", "value", "o", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "p", "I", "getChooseType", "()I", "setChooseType", "(I)V", "chooseType", "q", "getSource", "setSource", oa.b.SOURCE, "r", "getHasPlayed", "setHasPlayed", "hasPlayed", "s", "isPlaying", "setPlaying", "t", "getToastText", "setToastText", "toastText", "isBtnEnable", "setBtnEnable", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public final class SettingsHearingAidAudioCardView extends RelativeLayout {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f150995u = 0;

    /* renamed from: d, reason: collision with root package name */
    public final VoiceAnimImageView f150996d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f150997e;

    /* renamed from: f, reason: collision with root package name */
    public MediaPlayer f150998f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public long loopPlayAutoEnableBtnDelay;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isLoopPlay;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public di5.q onStateChangedCallback;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public di5.p onHasPlayedCallback;

    /* renamed from: n, reason: collision with root package name */
    public final String f151003n;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public String name;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public int chooseType;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public String source;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public boolean hasPlayed;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public boolean isPlaying;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public String toastText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingsHearingAidAudioCardView(Context context) {
        this(context, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.view.VoiceAnimImageView] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x007c -> B:14:0x0088). Please report as a decompilation issue!!! */
    public final void a(boolean z16) throws IllegalStateException, IOException, IllegalArgumentException {
        if (this.isPlaying) {
            return;
        }
        this.isPlaying = true;
        String str = "MicroMsg.SettingsHearingAidAudioCardView";
        this.f150998f = new MediaPlayer();
        try {
            try {
                ParcelFileDescriptor parcelFileDescriptorA = com.tencent.mm.vfs.w6.A(com.tencent.mm.vfs.z7.a(this.f151003n + '/' + this.source), null, "r");
                kotlin.jvm.internal.o.d(parcelFileDescriptorA);
                MediaPlayer mediaPlayer = this.f150998f;
                if (mediaPlayer != null) {
                    mediaPlayer.setDataSource(parcelFileDescriptorA.getFileDescriptor());
                    mediaPlayer.setLooping(this.isLoopPlay);
                    parcelFileDescriptorA.close();
                    mediaPlayer.setOnErrorListener(new kc(this));
                    mediaPlayer.prepareAsync();
                    mediaPlayer.setOnPreparedListener(new lc(mediaPlayer));
                    mediaPlayer.setOnCompletionListener(new mc(this));
                }
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SettingsHearingAidAudioCardView", "Audio file not found: " + this.source, null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "playSound failed", new Object[0]);
            b(false);
        }
        str = this.f150996d;
        if (str == 0) {
            kotlin.jvm.internal.o.o("audioAnimIv");
            throw null;
        }
        if (!str.isPlaying) {
            str.isPlaying = true;
            str.f200176g.start();
        }
        if (this.isLoopPlay) {
            postDelayed(new jc(this), this.loopPlayAutoEnableBtnDelay);
        }
        di5.q qVar = this.onStateChangedCallback;
        if (qVar != null) {
            qVar.invoke(this, Boolean.TRUE, Boolean.valueOf(z16));
        }
    }

    public final void b(boolean z16) {
        MediaPlayer mediaPlayer = this.f150998f;
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.f150998f;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.f150998f = null;
        VoiceAnimImageView voiceAnimImageView = this.f150996d;
        if (voiceAnimImageView == null) {
            kotlin.jvm.internal.o.o("audioAnimIv");
            throw null;
        }
        voiceAnimImageView.isPlaying = false;
        WeImageView weImageView = voiceAnimImageView.f200175f;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("animShape");
            throw null;
        }
        weImageView.setVisibility(0);
        AnimationDrawable animationDrawable = voiceAnimImageView.f200176g;
        animationDrawable.stop();
        animationDrawable.selectDrawable(3);
        setHasPlayed(true);
        di5.q qVar = this.onStateChangedCallback;
        if (qVar != null) {
            qVar.invoke(this, Boolean.FALSE, Boolean.valueOf(z16));
        }
        this.isPlaying = false;
    }

    public final int getChooseType() {
        return this.chooseType;
    }

    public final boolean getHasPlayed() {
        return this.hasPlayed;
    }

    public final long getLoopPlayAutoEnableBtnDelay() {
        return this.loopPlayAutoEnableBtnDelay;
    }

    public final String getName() {
        return this.name;
    }

    public final di5.p getOnHasPlayedCallback() {
        return this.onHasPlayedCallback;
    }

    public final di5.q getOnStateChangedCallback() {
        return this.onStateChangedCallback;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getToastText() {
        return this.toastText;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws IllegalStateException {
        super.onDetachedFromWindow();
        MediaPlayer mediaPlayer = this.f150998f;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.f150998f;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        this.f150998f = null;
    }

    public final void setBtnEnable(boolean z16) {
    }

    public final void setChooseType(int i16) {
        this.chooseType = i16;
    }

    public final void setHasPlayed(boolean z16) {
        if (this.hasPlayed == z16) {
            return;
        }
        this.hasPlayed = z16;
        di5.p pVar = this.onHasPlayedCallback;
        if (pVar != null) {
            pVar.invoke(this, Boolean.valueOf(z16));
        }
    }

    public final void setLoopPlay(boolean z16) {
        this.isLoopPlay = z16;
    }

    public final void setLoopPlayAutoEnableBtnDelay(long j16) {
        this.loopPlayAutoEnableBtnDelay = j16;
    }

    public final void setName(String value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.name = value;
        TextView textView = this.f150997e;
        textView.setVisibility(0);
        textView.setText(value);
    }

    public final void setOnHasPlayedCallback(di5.p pVar) {
        this.onHasPlayedCallback = pVar;
    }

    public final void setOnStateChangedCallback(di5.q qVar) {
        this.onStateChangedCallback = qVar;
    }

    public final void setPlaying(boolean z16) {
        this.isPlaying = z16;
    }

    public final void setSource(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.source = str;
    }

    public final void setToastText(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.toastText = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SettingsHearingAidAudioCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsHearingAidAudioCardView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.loopPlayAutoEnableBtnDelay = 5000L;
        this.f151003n = com.tencent.mm.vfs.q7.b("care_mode_hearing_aid");
        this.name = "";
        this.source = "";
        this.toastText = "";
        com.tencent.mm.ui.ad.b(context).inflate(R.layout.eb_, this);
        View viewFindViewById = findViewById(R.id.se8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        VoiceAnimImageView voiceAnimImageView = (VoiceAnimImageView) viewFindViewById;
        this.f150996d = voiceAnimImageView;
        voiceAnimImageView.setIconColor(context.getResources().getColor(R.color.Brand_100));
        View viewFindViewById2 = findViewById(R.id.a76);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f150997e = textView;
        textView.setTextSize(0, is4.a.f(context, R.dimen.f36392r) * is4.a.m(context));
    }
}
