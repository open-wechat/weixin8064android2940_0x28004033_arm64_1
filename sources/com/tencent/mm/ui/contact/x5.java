package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.view.MenuItem;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes.dex */
public class x5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f194297d;

    public x5(ModRemarkNameUI modRemarkNameUI) {
        this.f194297d = modRemarkNameUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException, NoSuchAlgorithmException {
        ModRemarkNameUI.L6(this.f194297d);
        return true;
    }
}
