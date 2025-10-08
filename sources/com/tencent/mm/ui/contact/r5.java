package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import android.content.res.Resources;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class r5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194208d;

    public r5(ModRemarkNameUI modRemarkNameUI) {
        this.f194208d = modRemarkNameUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException, NoSuchAlgorithmException {
        ModRemarkNameUI.L6(this.f194208d);
    }
}
