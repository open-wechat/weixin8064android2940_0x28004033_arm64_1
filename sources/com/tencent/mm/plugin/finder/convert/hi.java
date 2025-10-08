package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class hi implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ ji f97950d;

    public hi(ji jiVar) {
        this.f97950d = jiVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        ji jiVar = this.f97950d;
        int i16 = jiVar.f98105o;
        if (i16 <= 0) {
            return false;
        }
        int i17 = i16 - 1;
        jiVar.f98105o = i17;
        TextView textView = jiVar.f98106p;
        if (textView != null) {
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cm1, Integer.valueOf(i17)));
        }
        if (jiVar.f98105o == 0) {
            di5.l lVar = jiVar.f98098e;
            if (lVar != null) {
                lVar.invoke(Integer.valueOf(jiVar.f98111u));
            }
            jiVar.B();
        }
        return true;
    }
}
