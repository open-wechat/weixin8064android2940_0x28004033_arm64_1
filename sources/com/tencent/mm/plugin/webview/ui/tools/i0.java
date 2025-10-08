package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;

/* loaded from: classes.dex */
public class i0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ OpenFileChooserUI f174773d;

    public i0(OpenFileChooserUI openFileChooserUI) {
        this.f174773d = openFileChooserUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        OpenFileChooserUI openFileChooserUI = this.f174773d;
        AppCompatActivity context = openFileChooserUI.getContext();
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(context, "android.permission.CAMERA", 16, "", "");
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new com.tencent.mm.sdk.platformtools.c4(), openFileChooserUI.getContext());
        if (zA) {
            j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
            AppCompatActivity context2 = openFileChooserUI.getContext();
            int i17 = OpenFileChooserUI.f173572w;
            String strP6 = openFileChooserUI.P6();
            String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
            ((i70.e) oVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.g7.k(context2, strP6, str, 2);
        }
    }
}
