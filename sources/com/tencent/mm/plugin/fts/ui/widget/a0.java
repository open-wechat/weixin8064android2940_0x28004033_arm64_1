package com.tencent.mm.plugin.fts.ui.widget;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public final class a0 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f129896d;

    public a0(e0 e0Var) {
        this.f129896d = e0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        FTSVoiceInputLayoutImpl fTSVoiceInputLayoutImpl = ((j0) ((oh5.n) this.f129896d.f129911v).getValue()).f129942d;
        if (fTSVoiceInputLayoutImpl != null) {
            fTSVoiceInputLayoutImpl.d();
            q3 q3Var = fTSVoiceInputLayoutImpl.f129892n;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            q3 q3Var2 = fTSVoiceInputLayoutImpl.f129893o;
            if (q3Var2 != null) {
                q3Var2.removeCallbacksAndMessages(null);
            }
            e4 e4Var = fTSVoiceInputLayoutImpl.f129894p;
            if (e4Var != null) {
                e4Var.d();
            }
        }
    }
}
