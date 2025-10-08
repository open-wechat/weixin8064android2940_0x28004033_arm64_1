package com.tencent.mm.plugin.mv.ui.shake;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.v9;

/* loaded from: classes9.dex */
public class e implements v9 {

    /* renamed from: d */
    public final /* synthetic */ MusicMainUINew f142127d;

    public e(MusicMainUINew musicMainUINew) {
        this.f142127d = musicMainUINew;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (1 == i16 && i17 == -1) {
            MusicMainUINew musicMainUINew = this.f142127d;
            co.a.makeText(musicMainUINew.getContext(), musicMainUINew.getContext().getResources().getString(R.string.j3v), 0).show();
        }
    }
}
