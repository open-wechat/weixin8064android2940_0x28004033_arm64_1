package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderPickerDataReportStruct;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class s4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderGalleryUI f104712d;

    public s4(FinderGalleryUI finderGalleryUI) {
        this.f104712d = finderGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FinderGalleryUI context = this.f104712d;
        Intent intent = new Intent(context.getIntent());
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        intent.putExtra("SOURCE_REQUEST_CODE", 20000);
        intent.setClass(context, FinderGallerySearchUI.class);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(20000);
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGallerySearchUI", "(Landroid/content/Context;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
        finderPickerDataReportStruct.q(com.tencent.mm.plugin.finder.gallery.b0.f105517b);
        finderPickerDataReportStruct.f54650e = com.tencent.mm.plugin.finder.gallery.b0.f105518c;
        finderPickerDataReportStruct.f54651f = 2L;
        finderPickerDataReportStruct.p("search_icon");
        finderPickerDataReportStruct.f54653h = com.tencent.mm.plugin.finder.gallery.b0.f105519d;
        finderPickerDataReportStruct.s("");
        finderPickerDataReportStruct.r(String.valueOf(nt0.kc.c()));
        finderPickerDataReportStruct.k();
        StringBuilder sb6 = new StringBuilder("report");
        sb6.append(22878);
        sb6.append(' ');
        String strN = finderPickerDataReportStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        sb6.append(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        com.tencent.mm.sdk.platformtools.m2.j("FinderGalleryReportLogic", sb6.toString(), null);
        return true;
    }
}
