package com.tencent.mm.plugin.finder.gallery;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderPickerDataReportStruct;
import com.tencent.mm.plugin.finder.feed.j1;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import nt0.kc;
import s65.q3;
import sf2.j5;
import tw4.u7;

/* loaded from: classes2.dex */
public abstract class v0 extends j1 {

    /* renamed from: v, reason: collision with root package name */
    public final d f105581v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(MMActivity context, d galleryConfig, int i16) {
        super(context, 0, 0, false, i16, false, 32, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(galleryConfig, "galleryConfig");
        this.f105581v = galleryConfig;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean B() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(c2 adapter, View view, int i16) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        j5 j5Var = (j5) u().f103191e.getDataListJustForAdapter().get(iX);
        if (j5Var instanceof BaseFinderFeed) {
            int i17 = FinderGalleryFragment.B;
            StringBuilder sb6 = new StringBuilder("onClick ");
            sb6.append(iX);
            sb6.append(" id:");
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            sb6.append(baseFinderFeed.getFeedObject().getId());
            sb6.append(", pos:");
            sb6.append(iX);
            sb6.append(", field_localFlag:");
            sb6.append(baseFinderFeed.getFeedObject().field_localFlag);
            m2.j("Finder.FinderGalleryFragment", sb6.toString(), null);
            boolean zIsPostFinish = baseFinderFeed.getFeedObject().isPostFinish();
            MMActivity mMActivity = this.f101159d;
            if (!zIsPostFinish) {
                if (baseFinderFeed.getFeedObject().isPostFailed() && baseFinderFeed.getFeedObject().isPostFailedCanRetry()) {
                    ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
                    im2.e0.f270956a.q(baseFinderFeed.getFeedObject());
                    return;
                } else {
                    if (baseFinderFeed.getFeedObject().isPostFailed()) {
                        return;
                    }
                    u7.g(mMActivity, mMActivity.getString(R.string.exj));
                    return;
                }
            }
            d dVar = this.f105581v;
            if (dVar.b()) {
                dVar.c(mMActivity, u().f103191e, iX, this.f101162g);
            } else {
                d dVar2 = this.f105581v;
                kotlin.jvm.internal.o.e(mMActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                dVar2.i(mMActivity, this.f101162g, baseFinderFeed, u().f103191e.getListOfType(BaseFinderFeed.class), u().f103191e.getLastBuffer(), false);
            }
            long itemId = j5Var.getItemId();
            boolean z16 = ((BaseFinderFeed) j5Var).getFeedObject().getMediaType() == 2;
            FinderPickerDataReportStruct finderPickerDataReportStruct = new FinderPickerDataReportStruct();
            finderPickerDataReportStruct.q(b0.f105517b);
            finderPickerDataReportStruct.f54650e = b0.f105518c;
            finderPickerDataReportStruct.f54651f = 2L;
            finderPickerDataReportStruct.p(z16 ? "pic_feed" : "vid_feed");
            finderPickerDataReportStruct.f54653h = b0.f105519d;
            finderPickerDataReportStruct.s("{\"feedid\":\"" + ah0.v.t(itemId) + "\"}");
            finderPickerDataReportStruct.r(String.valueOf(kc.c()));
            finderPickerDataReportStruct.k();
            StringBuilder sb7 = new StringBuilder("report");
            sb7.append(22878);
            sb7.append(' ');
            String strN = finderPickerDataReportStruct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            sb7.append(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
            m2.j("FinderGalleryReportLogic", sb7.toString(), null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean M() {
        return this.f101162g == 5;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        if (this.f105581v.d()) {
            TextView textView = (TextView) g(R.id.dft);
            MMActivity mMActivity = this.f101159d;
            if (textView != null) {
                textView.setTextColor(mMActivity.getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
            TextView textView2 = (TextView) g(R.id.m2g);
            if (textView2 != null) {
                textView2.setTextColor(mMActivity.getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
            TextView textView3 = (TextView) g(R.id.ili);
            if (textView3 != null) {
                textView3.setTextColor(mMActivity.getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        View viewG = g(R.id.f40819dg3);
        if (viewG instanceof View) {
            return viewG;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        return this.f105581v.e(this.f101162g);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return this.f105581v.f(context, this.f101162g);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
