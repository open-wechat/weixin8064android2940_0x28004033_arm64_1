package com.tencent.mm.pluginsdk.ui.websearch;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.ui.y3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.websearch.WebSearchVoiceUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class k implements y3 {

    /* renamed from: a */
    public final /* synthetic */ m f181602a;

    public k(m mVar) {
        this.f181602a = mVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void a(String[] strArr, List list) {
        if (strArr == null || strArr.length <= 0 || strArr[0].length() <= 0) {
            return;
        }
        m mVar = this.f181602a;
        if (mVar.f181618v) {
            mVar.f181618v = false;
        }
        m2.j("MicroMsg.VoiceInputPanel", "onDetected %s", strArr[0]);
        mVar.f181608i.setText(strArr[0]);
        if (!mVar.f181612p && strArr[0].length() != 0) {
            mVar.f181612p = true;
            mVar.f181615s = System.currentTimeMillis();
            System.currentTimeMillis();
            long j16 = mVar.f181615s;
            long j17 = mVar.f181614r;
        }
        ((ArrayList) mVar.f181620x).addAll(list);
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void b() {
        m mVar = this.f181602a;
        mVar.f181607h.getClass();
        mVar.f181608i.setHint((CharSequence) null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m mVar = this.f181602a;
        mVar.f181614r = jCurrentTimeMillis;
        m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectStart time %s", Long.valueOf(jCurrentTimeMillis));
        mVar.f181612p = false;
        mVar.f181613q = true;
        mVar.f181618v = true;
        mVar.f181615s = 0L;
        mVar.f();
        mVar.f181609m.setVisibility(8);
        mVar.f181613q = false;
        AudioManager audioManager = mVar.A;
        if (audioManager != null) {
            audioManager.setStreamMute(3, true);
        }
        Context context = mVar.f181610n;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().addFlags(128);
        }
        mVar.f181606g.setVisibility(4);
        mVar.f181604e.setVisibility(4);
        mVar.f181605f.setVisibility(8);
        mVar.f181608i.setHint(mVar.getResources().getString(R.string.k9b));
        x45.c cVar = (x45.c) mVar.f181607h;
        cVar.getClass();
        g0 g0Var = g0.INSTANCE;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        WebSearchVoiceUI webSearchVoiceUI = cVar.f419993a;
        g0Var.c(15178, 2, lValueOf, "", webSearchVoiceUI.f197836g, webSearchVoiceUI.f197837h, Integer.valueOf(webSearchVoiceUI.f197838i), Integer.valueOf(webSearchVoiceUI.f197839m));
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void d() {
        m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onStateReset time %s", Long.valueOf(System.currentTimeMillis()));
        m mVar = this.f181602a;
        mVar.f();
        Context context = mVar.f181610n;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        mVar.f181607h.getClass();
        mVar.f181608i.setHint((CharSequence) null);
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void e() {
        m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectFinish  time %s", Long.valueOf(System.currentTimeMillis()));
        m mVar = this.f181602a;
        mVar.f();
        Context context = mVar.f181610n;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        mVar.f181607h.getClass();
        mVar.f181608i.setHint((CharSequence) null);
        m.b(mVar, 2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void f() {
        m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectCancel time " + System.currentTimeMillis(), null);
        m mVar = this.f181602a;
        mVar.f();
        Context context = mVar.f181610n;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        mVar.f181607h.getClass();
        mVar.f181608i.setHint((CharSequence) null);
        m.b(mVar, 2);
    }

    @Override // com.tencent.mm.pluginsdk.ui.y3
    public void g(int i16, int i17, int i18) {
        m2.j("MicroMsg.VoiceInputPanel", "VoiceDetectListener onDetectError localerrorType = %s errorType = %s errCode = %s time %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(System.currentTimeMillis()));
        m mVar = this.f181602a;
        mVar.f();
        Context context = mVar.f181610n;
        if (context instanceof Activity) {
            ((Activity) context).getWindow().clearFlags(128);
        }
        if (i16 == 12) {
            m.a(mVar, R.string.k9c);
        } else {
            m.a(mVar, R.string.to);
        }
        mVar.f181607h.getClass();
        mVar.f181608i.setHint((CharSequence) null);
    }
}
