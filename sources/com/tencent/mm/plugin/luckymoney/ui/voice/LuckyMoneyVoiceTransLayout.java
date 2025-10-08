package com.tencent.mm.plugin.luckymoney.ui.voice;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import i23.n;
import i23.o;
import i23.p;
import i23.q;
import i23.r;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0004B%\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\b\u0012\u0010\u0013B\u001d\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0004\b\u0012\u0010\u0014J\u0006\u0010\u0003\u001a\u00020\u0002R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceTransLayout;", "Lcom/tencent/mm/plugin/luckymoney/ui/voice/LuckyMoneyVoiceInputLayout;", "", "getUseTime", "Li23/n;", "t", "Li23/n;", "getVoiceListener", "()Li23/n;", "setVoiceListener", "(Li23/n;)V", "voiceListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class LuckyMoneyVoiceTransLayout extends LuckyMoneyVoiceInputLayout {

    /* renamed from: q, reason: collision with root package name */
    public long f138956q;

    /* renamed from: r, reason: collision with root package name */
    public long f138957r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f138958s;

    /* renamed from: t, reason: collision with root package name and from kotlin metadata */
    public n voiceListener;

    /* renamed from: u, reason: collision with root package name */
    public final View.OnTouchListener f138960u;

    /* renamed from: v, reason: collision with root package name */
    public final e4 f138961v;

    public LuckyMoneyVoiceTransLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o oVar = new o(this);
        q qVar = new q(this);
        this.f138960u = qVar;
        p pVar = new p(this);
        this.f138961v = new e4(new r(this), true);
        setOnTouchListener(qVar);
        setOnLongClickListener(pVar);
        setVoiceDetectListener(oVar);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceInputLayout
    public void e(boolean z16) {
    }

    /* renamed from: getUseTime, reason: from getter */
    public final long getF138957r() {
        return this.f138957r;
    }

    public final n getVoiceListener() {
        return this.voiceListener;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceInputLayout
    public void i(int i16) {
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.voice.LuckyMoneyVoiceInputLayout
    public void j() {
    }

    public void k(boolean z16) {
        boolean z17 = x8.f182599a;
        this.f138956q = System.currentTimeMillis();
        this.f138961v.c(5000L, 5000L);
    }

    public final void setVoiceListener(n nVar) {
        this.voiceListener = nVar;
    }

    public LuckyMoneyVoiceTransLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o oVar = new o(this);
        q qVar = new q(this);
        this.f138960u = qVar;
        p pVar = new p(this);
        this.f138961v = new e4(new r(this), true);
        setOnTouchListener(qVar);
        setOnLongClickListener(pVar);
        setVoiceDetectListener(oVar);
    }
}
