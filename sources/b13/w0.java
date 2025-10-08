package b13;

import android.content.Context;
import android.graphics.Point;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMGridPaper;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tw4.u2;
import wq4.lj6;
import wq4.py4;

/* loaded from: classes13.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f11070d;

    public w0(a1 a1Var) {
        this.f11070d = a1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c13.h hVar;
        int i16;
        int i17;
        int size;
        int size2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/TrackPointViewMgrImpl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i18 = iArr[0];
        int i19 = iArr[1];
        a1 a1Var = this.f11070d;
        List list = a1Var.f10958b;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Context context = a1Var.f10957a;
            float fD = com.tencent.mm.sdk.platformtools.j.d(context, 85.0f);
            Iterator it = ((ArrayList) list).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                hVar = a1Var.f10968l;
                if (!zHasNext) {
                    break;
                }
                lj6 lj6Var = (lj6) it.next();
                py4 py4Var = lj6Var.f404112e;
                a1 a1Var2 = a1Var;
                int i26 = i19;
                Point pointByGeoPoint = hVar.getPointByGeoPoint(py4Var.f407788d, py4Var.f407789e);
                double d16 = lj6Var.f404112e.f407788d;
                int i27 = pointByGeoPoint.x - i18;
                int i28 = pointByGeoPoint.y - i26;
                if (Math.sqrt((i27 * i27) + (i28 * i28)) < fD) {
                    arrayList2.add(lj6Var.f404111d);
                }
                a1Var = a1Var2;
                i19 = i26;
            }
            int i29 = i19;
            a1 a1Var3 = a1Var;
            lj6 lj6Var2 = a1Var3.f10959c;
            if (lj6Var2 != null) {
                py4 py4Var2 = lj6Var2.f404112e;
                Point pointByGeoPoint2 = hVar.getPointByGeoPoint(py4Var2.f407788d, py4Var2.f407789e);
                double d17 = a1Var3.f10959c.f404112e.f407788d;
                int i36 = pointByGeoPoint2.x - i18;
                int i37 = pointByGeoPoint2.y - i29;
                if (Math.sqrt((i36 * i36) + (i37 * i37)) < fD) {
                    arrayList2.add(a1Var3.f10959c.f404111d);
                }
            }
            arrayList2.size();
            if (arrayList2.size() > 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "12", 0, 0, 0);
                arrayList2.size();
                h2 h2Var = new h2(context, R.style.x9);
                ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.j2, (ViewGroup) null);
                MMGridPaper mMGridPaper = (MMGridPaper) viewGroup.findViewById(R.id.cz_);
                mMGridPaper.B = 8;
                mMGridPaper.C = 15;
                mMGridPaper.setDialogMode(true);
                mMGridPaper.G = 3;
                mMGridPaper.F = 3;
                mMGridPaper.setMaxRow(3);
                mMGridPaper.setMaxCol(3);
                mMGridPaper.setHeaderView(null);
                mMGridPaper.B = 8;
                mMGridPaper.C = 15;
                mMGridPaper.setItemWidthInDp(70);
                mMGridPaper.setItemHeightInDp(70);
                h2Var.setCanceledOnTouchOutside(true);
                h2Var.setContentView(viewGroup);
                b bVar = new b();
                mMGridPaper.setGridPaperAdapter(bVar);
                ArrayList arrayList3 = new ArrayList();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    arrayList3.add((String) it5.next());
                }
                if (arrayList3.size() < 3) {
                    mMGridPaper.setMaxCol(arrayList3.size());
                } else {
                    mMGridPaper.setMaxCol(3);
                }
                ViewGroup.LayoutParams layoutParams = mMGridPaper.getLayoutParams();
                int iB = is4.a.b(context, 70);
                int iB2 = is4.a.b(context, 8);
                if (arrayList3.size() > 0) {
                    if (arrayList3.size() < 3) {
                        size = iB * arrayList3.size();
                        size2 = iB2 * (arrayList3.size() - 1);
                    } else {
                        size = iB * 3;
                        size2 = iB2 * 2;
                    }
                    i16 = size + size2;
                } else {
                    i16 = 0;
                }
                com.tencent.mm.sdk.platformtools.j.f(context);
                arrayList3.size();
                layoutParams.width = i16;
                int iB3 = is4.a.b(context, 70);
                int iB4 = is4.a.b(context, 15);
                if (arrayList3.size() > 0) {
                    if (arrayList3.size() > 3) {
                        if (arrayList3.size() <= 6) {
                            iB3 *= 2;
                        } else {
                            iB3 = (iB3 * 3) + (iB4 * 2);
                            iB4 = is4.a.b(context, 10);
                        }
                    }
                    i17 = iB3 + iB4;
                } else {
                    i17 = 0;
                }
                layoutParams.height = i17;
                mMGridPaper.setLayoutParams(layoutParams);
                mMGridPaper.requestLayout();
                ArrayList arrayList4 = bVar.f10980b;
                arrayList4.clear();
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    arrayList4.add((String) it6.next());
                }
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(bVar.f367832a == null);
                m2.j("MicroMsg.MMGridPaperAdapter", "notifyDataSetChange, notifier is null ? %B", objArr);
                u2 u2Var = bVar.f367832a;
                if (u2Var != null) {
                    MMGridPaper mMGridPaper2 = ((tw4.m2) u2Var).f367726a;
                    mMGridPaper2.f185807n = mMGridPaper2.f185808o * mMGridPaper2.f185813t * mMGridPaper2.f185814u;
                    mMGridPaper2.d();
                }
                h2Var.show();
            }
            arrayList2.size();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/TrackPointViewMgrImpl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
