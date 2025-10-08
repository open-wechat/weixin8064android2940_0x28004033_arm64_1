package g25;

import a53.p;
import a53.q;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import l43.t;

/* loaded from: classes3.dex */
public final class i extends a53.k {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // a53.k
    public List L3(l43.k info) {
        o.g(info, "info");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p(q.f1250e, R.string.i29, R.raw.icons_filled_share, Integer.valueOf(R.color.f35342m)));
        if (info.getType() == t.f295717e) {
            arrayList.add(new p(q.f1252g, R.string.hjg, R.raw.bottomsheet_icon_fav, null));
        }
        return arrayList;
    }

    @Override // a53.k
    public a53.o M3(l43.k info, l43.p apiCenter) {
        o.g(info, "info");
        o.g(apiCenter, "apiCenter");
        return info.getType() == t.f295717e ? new j(info, apiCenter) : super.M3(info, apiCenter);
    }

    @Override // a53.k
    public List N3(l43.k info) {
        o.g(info, "info");
        boolean booleanExtra = getIntent().getBooleanExtra("view_only", true);
        ArrayList arrayList = new ArrayList();
        q qVar = q.f1251f;
        Integer numValueOf = Integer.valueOf(R.color.FG_0);
        arrayList.add(new p(qVar, R.string.i8c, R.raw.icons_outlined_download, numValueOf));
        if (info.getType() == t.f295717e) {
            arrayList.add(new p(q.f1253h, R.string.b2d, R.raw.icons_outlined_pencil, numValueOf));
            if (!booleanExtra) {
                arrayList.add(new p(q.f1255m, R.string.nbv, R.raw.icons_outlined_delete, numValueOf));
            }
        }
        return arrayList;
    }
}
