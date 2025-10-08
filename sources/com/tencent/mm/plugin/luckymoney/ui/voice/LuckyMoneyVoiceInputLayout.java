package com.tencent.mm.plugin.luckymoney.ui.voice;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.plugin.luckymoney.model.r4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gw0.d;
import i23.a;
import i23.b;
import i23.c;
import i23.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001\u0002B%\b\u0016\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\u0006\u0010%\u001a\u00020\u0010\u00a2\u0006\u0004\b&\u0010'B\u001d\b\u0016\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\b&\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@DX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceInputLayout;", "Lcom/tencent/mm/view/x2c/X2CLinearLayout;", "Li23/a;", "d", "Li23/a;", "getVoiceDetectListener", "()Li23/a;", "setVoiceDetectListener", "(Li23/a;)V", "voiceDetectListener", "", "e", "Ljava/lang/String;", "getFilePath", "()Ljava/lang/String;", AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "", "<set-?>", "g", "I", "getCurrentState", "()I", "setCurrentState", "(I)V", "currentState", "", "h", "Z", "getDisableTrans", "()Z", "setDisableTrans", "(Z)V", "disableTrans", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public abstract class LuckyMoneyVoiceInputLayout extends X2CLinearLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public a voiceDetectListener;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final String filePath;

    /* renamed from: f, reason: collision with root package name */
    public d f138935f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int currentState;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean disableTrans;

    /* renamed from: i, reason: collision with root package name */
    public final int f138938i;

    /* renamed from: m, reason: collision with root package name */
    public final int f138939m;

    /* renamed from: n, reason: collision with root package name */
    public final q3 f138940n;

    /* renamed from: o, reason: collision with root package name */
    public final q3 f138941o;

    /* renamed from: p, reason: collision with root package name */
    public final e4 f138942p;

    public LuckyMoneyVoiceInputLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        String strF = r4.f();
        o.f(strF, "getVoiceFilePath(...)");
        this.filePath = strF;
        this.currentState = 1;
        this.f138938i = 3000;
        this.f138939m = 10000;
        this.f138940n = new e(this);
        this.f138941o = new c(this);
        this.f138942p = new e4(new b(this), true);
    }

    public final void d() {
        int i16 = this.currentState;
        if (i16 == 1 || i16 != 2) {
            return;
        }
        this.currentState = 3;
        a aVar = this.voiceDetectListener;
        if (aVar != null) {
            ((i23.o) aVar).a();
        }
        this.f138942p.d();
        q3 q3Var = this.f138940n;
        q3Var.removeMessages(0);
        q3Var.sendEmptyMessageDelayed(0, this.f138938i);
        q3Var.sendEmptyMessageDelayed(1, this.f138939m);
        e(true);
        d dVar = this.f138935f;
        if (dVar != null) {
            dVar.stop(true);
        }
    }

    public abstract void e(boolean z16);

    public final int getCurrentState() {
        return this.currentState;
    }

    public final boolean getDisableTrans() {
        return this.disableTrans;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final a getVoiceDetectListener() {
        return this.voiceDetectListener;
    }

    public abstract void i(int i16);

    public abstract void j();

    public final void setCurrentState(int i16) {
        this.currentState = i16;
    }

    public final void setDisableTrans(boolean z16) {
        this.disableTrans = z16;
    }

    public final void setVoiceDetectListener(a aVar) {
        this.voiceDetectListener = aVar;
    }

    public LuckyMoneyVoiceInputLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        String strF = r4.f();
        o.f(strF, "getVoiceFilePath(...)");
        this.filePath = strF;
        this.currentState = 1;
        this.f138938i = 3000;
        this.f138939m = 10000;
        this.f138940n = new e(this);
        this.f138941o = new c(this);
        this.f138942p = new e4(new b(this), true);
    }
}
