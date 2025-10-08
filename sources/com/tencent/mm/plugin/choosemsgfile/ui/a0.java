package com.tencent.mm.plugin.choosemsgfile.ui;

import android.view.MenuItem;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import tw4.t4;

/* loaded from: classes13.dex */
public class a0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileUI f90231d;

    public a0(ChooseMsgFileUI chooseMsgFileUI) {
        this.f90231d = chooseMsgFileUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ChooseMsgFileUI chooseMsgFileUI = this.f90231d;
        String str = chooseMsgFileUI.f90214g;
        String str2 = FlattProperty.PROC_ALL;
        if (i16 != 0) {
            if (i16 == 1) {
                str2 = "image";
            } else if (i16 == 2) {
                str2 = "video";
            } else if (i16 == 3) {
                str2 = "file";
            }
        }
        chooseMsgFileUI.f90217m.c(true, str2, chooseMsgFileUI.f90216i);
        chooseMsgFileUI.M6(str2);
    }
}
