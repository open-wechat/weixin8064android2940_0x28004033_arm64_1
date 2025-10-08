package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class bf implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfQRCodeUI f121284d;

    public bf(FinderSelfQRCodeUI finderSelfQRCodeUI) {
        this.f121284d = finderSelfQRCodeUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderSelfQRCodeUI finderSelfQRCodeUI = this.f121284d;
        View view2 = finderSelfQRCodeUI.f121066x;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("qrcodeContainer");
            throw null;
        }
        Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(view2);
        if (bitmapW != null) {
            com.tencent.mm.plugin.finder.assist.j9 j9Var = com.tencent.mm.plugin.finder.assist.j9.f96800a;
            String str = com.tencent.mm.plugin.finder.assist.j9.f96809j + System.nanoTime() + ResourcesUtils.JPG;
            com.tencent.mm.sdk.platformtools.x.z0(bitmapW, 80, Bitmap.CompressFormat.JPEG, str, true);
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(finderSelfQRCodeUI, str, new ve(finderSelfQRCodeUI));
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(1278L, 7L, 1L, false);
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            String username = finderSelfQRCodeUI.f121059q;
            f3Var.getClass();
            kotlin.jvm.internal.o.g(username, "username");
            String str2 = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ',' + username;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderReportLogic", "18973 " + str2, null);
            fVar.kvStat(18973, str2);
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(finderSelfQRCodeUI);
            b4Var.f198353c = finderSelfQRCodeUI.getString(R.string.h93);
            b4Var.b(R.raw.check_mark_regular);
            b4Var.c();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSelfQRCodeUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
