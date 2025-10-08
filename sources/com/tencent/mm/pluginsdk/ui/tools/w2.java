package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;

/* loaded from: classes10.dex */
public final class w2 implements iq4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181483a;

    public w2(FileSelectorUI fileSelectorUI) {
        this.f181483a = fileSelectorUI;
    }

    @Override // iq4.d
    public void a(int i16, boolean z16) {
        boolean z17 = i16 < 5;
        FileSelectorUI fileSelectorUI = this.f181483a;
        if (z16) {
            if (z17) {
                fileSelectorUI.f180942t.f181060a.f57277m++;
                return;
            } else {
                fileSelectorUI.f180942t.f181060a.f57278n++;
                return;
            }
        }
        if (z17) {
            fileSelectorUI.f180942t.f181060a.f57277m--;
        } else {
            fileSelectorUI.f180942t.f181060a.f57278n--;
        }
    }

    @Override // iq4.d
    public void b(int i16, View view, int i17) {
        this.f181483a.f180942t.f181060a.f57273i = 1L;
    }
}
