package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderPickerDataReportStruct;
import com.tencent.mm.plugin.finder.gallery.FinderGalleryFragment;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class w3 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ FinderGallerySearchUI f104843d;

    public w3(FinderGallerySearchUI finderGallerySearchUI) {
        this.f104843d = finderGallerySearchUI;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX >= 0) {
            FinderGallerySearchUI finderGallerySearchUI = this.f104843d;
            if (iX < finderGallerySearchUI.f103448x.size()) {
                ArrayList arrayList = finderGallerySearchUI.f103448x;
                sf2.j5 j5Var = (sf2.j5) ph5.n0.Y(arrayList, iX);
                if (j5Var instanceof BaseFinderFeed) {
                    int i17 = FinderGalleryFragment.B;
                    StringBuilder sb6 = new StringBuilder("onClick ");
                    sb6.append(iX);
                    sb6.append(" id:");
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                    sb6.append(baseFinderFeed.getFeedObject().getId());
                    sb6.append(", pos:");
                    sb6.append(iX);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGalleryFragment", sb6.toString(), null);
                    String strT = ah0.v.t(baseFinderFeed.getItemId());
                    bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    fk2.f3 f3Var = (fk2.f3) mVarC;
                    String str = finderGallerySearchUI.f103449y;
                    String str2 = finderGallerySearchUI.f103444t;
                    String str3 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
                    int i18 = finderGallerySearchUI.f103450z;
                    jz jzVar = (jz) d05.z.f207384a.a(finderGallerySearchUI).a(jz.class);
                    fk2.f3.mc(f3Var, str, str2, 2, 2, strT, i16, 3, 1, str3, 2, i18, jzVar != null ? jzVar.J3() : null, null, 0, 12288, null);
                    long itemId = baseFinderFeed.getItemId();
                    boolean z16 = baseFinderFeed.getFeedObject().getMediaType() == 2;
                    String str4 = finderGallerySearchUI.f103444t;
                    int i19 = i16 + 1;
                    com.tencent.mm.plugin.finder.gallery.b0.f105520e = str4 == null ? "" : str4;
                    FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
                    finderPickerDataReportStruct.q(com.tencent.mm.plugin.finder.gallery.b0.f105517b);
                    finderPickerDataReportStruct.f54650e = com.tencent.mm.plugin.finder.gallery.b0.f105518c;
                    finderPickerDataReportStruct.f54651f = 5L;
                    finderPickerDataReportStruct.p(z16 ? "pic_feed" : "vid_feed");
                    finderPickerDataReportStruct.f54653h = 6L;
                    StringBuilder sb7 = new StringBuilder("{\"feedid\":\"");
                    sb7.append(ah0.v.t(itemId));
                    sb7.append("\";\"feed_position\":\"");
                    sb7.append(i19);
                    sb7.append("\";\"keyword\":\"");
                    if (str4 == null) {
                        str4 = "";
                    }
                    sb7.append(str4);
                    sb7.append("\"}");
                    finderPickerDataReportStruct.s(sb7.toString());
                    finderPickerDataReportStruct.r(String.valueOf(nt0.kc.c()));
                    finderPickerDataReportStruct.k();
                    String strN = finderPickerDataReportStruct.n();
                    kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                    com.tencent.mm.sdk.platformtools.m2.j("FinderGalleryReportLogic", "report22878 ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
                    if (!finderGallerySearchUI.T6().b()) {
                        finderGallerySearchUI.T6().i(finderGallerySearchUI, finderGallerySearchUI.f103440J, baseFinderFeed, ph5.j0.G(finderGallerySearchUI.f103448x, BaseFinderFeed.class), null, true);
                        return;
                    }
                    Intent intent = new Intent();
                    j42.z.b(intent, iX, ph5.j0.G(arrayList, BaseFinderFeed.class), finderGallerySearchUI.f103447w, null);
                    ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).cf(finderGallerySearchUI, intent, finderGallerySearchUI.T6().g(), finderGallerySearchUI.T6().f105526a.f105509b, finderGallerySearchUI.T6().f105526a.f105510c, finderGallerySearchUI.f103440J);
                }
            }
        }
    }
}
