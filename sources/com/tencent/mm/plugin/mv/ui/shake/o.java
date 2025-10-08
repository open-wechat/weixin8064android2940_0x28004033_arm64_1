package com.tencent.mm.plugin.mv.ui.shake;

import com.tencent.mm.plugin.mv.ui.WeCheckBox;
import f74.a5;
import f74.k8;
import gf5.kb0;

/* loaded from: classes9.dex */
public class o implements a5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142141a;

    public o(MusicMainUINew musicMainUINew) {
        this.f142141a = musicMainUINew;
    }

    @Override // f74.a5
    public void a(int i16, kb0 kb0Var) {
        MusicMainUINew musicMainUINew = this.f142141a;
        kb0 kb0VarHb = ((k8) musicMainUINew.A).Hb();
        if (kb0VarHb != null) {
            for (String str : musicMainUINew.C.keySet()) {
                WeCheckBox weCheckBox = (WeCheckBox) musicMainUINew.C.get(str);
                if (weCheckBox != null) {
                    if (str.equals(kb0VarHb.b())) {
                        if (i16 == 3 || i16 == 6) {
                            weCheckBox.setChecked(true);
                        }
                        if (i16 == 11 || i16 == 12) {
                            weCheckBox.setChecked(false);
                        }
                    } else {
                        weCheckBox.setChecked(false);
                    }
                }
            }
        }
    }
}
