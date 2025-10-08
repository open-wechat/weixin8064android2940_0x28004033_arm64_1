package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class s5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194228d;

    public s5(ModRemarkNameUI modRemarkNameUI) {
        this.f194228d = modRemarkNameUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws NoSuchAlgorithmException {
        ModRemarkNameUI modRemarkNameUI = this.f194228d;
        modRemarkNameUI.I.clear();
        modRemarkNameUI.I.addAll(modRemarkNameUI.H);
        modRemarkNameUI.Q6();
        modRemarkNameUI.finish();
        modRemarkNameUI.R6(2L);
    }
}
