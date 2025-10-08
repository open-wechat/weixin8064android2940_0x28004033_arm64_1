package com.tencent.mm.plugin.recordvideo.ui.editor.music.component;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public interface d {
    void A();

    void M(ArrayList arrayList, boolean z16);

    void f(qj3.d dVar, Bundle bundle);

    Activity getActivity();

    default long getVideoDuration() {
        return 0L;
    }

    void k(boolean z16);

    void q();

    String u();

    oj3.c v();

    void x();
}
