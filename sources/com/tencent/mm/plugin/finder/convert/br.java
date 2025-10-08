package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.R;
import org.libpag.PAGView;

/* loaded from: classes2.dex */
public final class br extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b6d;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018e  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r21, c75.c r22, int r23, int r24, boolean r25, java.util.List r26) {
        /*
            Method dump skipped, instructions count: 740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.br.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    public final void n(String str, PAGView pAGView, View view, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileTingMusicPatchItemConvert", "setPagViewState listenId:" + str + " state:" + i16, null);
        if (i16 != 1 && i16 != 2) {
            if (i16 != 3) {
                if (i16 != 5) {
                    if (i16 != 6) {
                        if (i16 == 11 || i16 == 12) {
                            if (pAGView.isPlaying()) {
                                pAGView.stop();
                            }
                            if (pAGView.getVisibility() == 0) {
                                pAGView.setVisibility(8);
                            }
                            view.setBackground(view.getContext().getResources().getDrawable(R.color.a9e));
                            return;
                        }
                        return;
                    }
                }
            }
            if (!pAGView.isPlaying()) {
                pAGView.play();
            }
            if (pAGView.getVisibility() == 8) {
                pAGView.setVisibility(0);
            }
            view.setBackground(view.getContext().getResources().getDrawable(R.color.BW_0_Alpha_0_5));
            return;
        }
        if (pAGView.isPlaying()) {
            pAGView.stop();
        }
        pAGView.setProgress(0.0d);
        if (pAGView.getVisibility() == 8) {
            pAGView.setVisibility(0);
        }
        view.setBackground(view.getContext().getResources().getDrawable(R.color.BW_0_Alpha_0_5));
    }
}
