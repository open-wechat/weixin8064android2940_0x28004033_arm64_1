package com.tencent.mm.plugin.fts.ui.widget;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f129904d;

    /* renamed from: e */
    public final /* synthetic */ Context f129905e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, Context context) {
        super(0);
        this.f129904d = e0Var;
        this.f129905e = context;
    }

    @Override // di5.a
    public Object invoke() {
        f0 voiceInputDrawable;
        f0 voiceInputDrawable2;
        FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl = (FTSVoiceInputLayoutImpl) this.f129904d.findViewById(R.id.ggi);
        Context context = this.f129905e;
        if (fTSVoiceInputLayoutImpl != null && (voiceInputDrawable2 = fTSVoiceInputLayoutImpl.getVoiceInputDrawable()) != null) {
            voiceInputDrawable2.f129918e = is4.a.d(context, R.color.aaq);
        }
        if (fTSVoiceInputLayoutImpl != null && (voiceInputDrawable = fTSVoiceInputLayoutImpl.getVoiceInputDrawable()) != null) {
            voiceInputDrawable.f129915b = is4.a.i(context, R.drawable.c68);
        }
        if (fTSVoiceInputLayoutImpl != null) {
            fTSVoiceInputLayoutImpl.setActivity(context instanceof Activity ? (Activity) context : null);
        }
        if (fTSVoiceInputLayoutImpl != null) {
            fTSVoiceInputLayoutImpl.invalidate();
        }
        return fTSVoiceInputLayoutImpl;
    }
}
