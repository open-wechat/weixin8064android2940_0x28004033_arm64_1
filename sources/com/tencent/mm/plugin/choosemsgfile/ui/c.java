package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes13.dex */
public class c implements t1 {

    /* renamed from: a */
    public final /* synthetic */ d f90235a;

    public c(d dVar) {
        this.f90235a = dVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        m2.j("MicroMsg.ChooseMsgFileListUI", "bOk:%b", Boolean.valueOf(z16));
        if (z16) {
            ChooseMsgFileListUI chooseMsgFileListUI = this.f90235a.f90237d;
            int i16 = ChooseMsgFileListUI.f90185r;
            chooseMsgFileListUI.getClass();
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("FILEPATHS", chooseMsgFileListUI.f90191m.a());
            chooseMsgFileListUI.setResult(-1, intent);
            chooseMsgFileListUI.finish();
        }
    }
}
