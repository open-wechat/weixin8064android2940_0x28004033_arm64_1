package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public class x implements t1 {

    /* renamed from: a */
    public final /* synthetic */ y f90257a;

    public x(y yVar) {
        this.f90257a = yVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        m2.j("MicroMsg.ChooseMsgFileUI", "bOk:%b", Boolean.valueOf(z16));
        if (z16) {
            ChooseMsgFileUI chooseMsgFileUI = this.f90257a.f90258d;
            int i16 = ChooseMsgFileUI.f90211z;
            chooseMsgFileUI.getClass();
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("FILEPATHS", chooseMsgFileUI.f90218n.a());
            chooseMsgFileUI.setResult(-1, intent);
            chooseMsgFileUI.finish();
        }
    }
}
