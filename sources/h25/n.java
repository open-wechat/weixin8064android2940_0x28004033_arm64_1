package h25;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.GalleryTranslateReportStruct;
import java.util.ArrayList;
import java.util.List;
import wq4.zk0;

/* loaded from: classes3.dex */
public final class n extends a53.k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // a53.k, a53.m
    public void L(l43.k info, l43.p apiCenter) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        super.L(info, apiCenter);
    }

    @Override // a53.k
    public List L3(l43.k info) {
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a53.p(a53.q.f1250e, R.string.i29, R.raw.icons_filled_share, Integer.valueOf(R.color.f35342m)));
        if (info.getType() == l43.t.f295717e) {
            arrayList.add(new a53.p(a53.q.f1252g, R.string.hjg, R.raw.bottomsheet_icon_fav, null));
        }
        return arrayList;
    }

    @Override // a53.k
    public a53.o M3(l43.k info, l43.p apiCenter) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(apiCenter, "apiCenter");
        return new m(info, this, super.M3(info, apiCenter));
    }

    @Override // a53.k
    public List N3(l43.k info) {
        kotlin.jvm.internal.o.g(info, "info");
        ArrayList arrayList = new ArrayList();
        a53.q qVar = a53.q.f1251f;
        Integer numValueOf = Integer.valueOf(R.color.FG_0);
        arrayList.add(new a53.p(qVar, R.string.i8c, R.raw.icons_outlined_download, numValueOf));
        if (info.getType() == l43.t.f295717e) {
            arrayList.add(new a53.p(a53.q.f1253h, R.string.b2d, R.raw.icons_outlined_pencil, numValueOf));
            arrayList.add(new a53.p(a53.q.f1254i, R.string.b2f, R.raw.icons_outlined_translate, numValueOf));
        }
        return arrayList;
    }

    @Override // a53.k
    public void O3(l43.k info) {
        zk0 zk0Var;
        kotlin.jvm.internal.o.g(info, "info");
        GalleryTranslateReportStruct galleryTranslateReportStruct = new GalleryTranslateReportStruct();
        galleryTranslateReportStruct.f55481e = 1L;
        galleryTranslateReportStruct.f55482f = 5L;
        e25.c cVar = info instanceof e25.c ? (e25.c) info : null;
        if (cVar != null && (zk0Var = cVar.f218074a) != null) {
            galleryTranslateReportStruct.q(zk0Var.f416107s);
            galleryTranslateReportStruct.p(zk0Var.f416111u);
        }
        galleryTranslateReportStruct.k();
    }
}
