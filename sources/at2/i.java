package at2;

import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import e80.g1;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.r;
import nt0.b2;
import qt2.g6;
import y10.j0;

@cv4.b
/* loaded from: classes10.dex */
public final class i extends w implements j0 {
    public void aa(ImageView imageView, int i16, String thumbFilePath, String orgFilePath, long j16, int i17, z10.a aVar, long j17) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(thumbFilePath, "thumbFilePath");
        kotlin.jvm.internal.o.g(orgFilePath, "orgFilePath");
        g6.b(imageView, i16, thumbFilePath, orgFilePath, j16, i17, aVar, j17);
    }

    public void da(ImageView imageView, int i16, String thumbFilePath, String orgFilePath, long j16, long j17) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(thumbFilePath, "thumbFilePath");
        kotlin.jvm.internal.o.g(orgFilePath, "orgFilePath");
        g6.c(imageView, i16, thumbFilePath, orgFilePath, j16, -1, null, null, j17);
    }

    public int fa(String str) {
        return (b2.E(str) || d3.O3(str) || d3.u3().contains(str) || kotlin.jvm.internal.o.b("weixin", str) || d3.d4(str)) ? 26214400 : 1073741824;
    }

    public Object ga(ComponentActivity componentActivity, int i16, ArrayList arrayList, int i17, Continuation continuation) {
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        if (arrayList.isEmpty()) {
            rVar.resumeWith(Result.m311constructorimpl(new g1(-1, -1, 0, null, null, null, 0, 124, null)));
        } else {
            h0 h0Var = new h0();
            String strValueOf = String.valueOf(System.currentTimeMillis());
            h hVar = new h(componentActivity, strValueOf, h0Var, rVar);
            m2.o("MicroMsg.GalleryFeatureService", "optLaunch ui:" + componentActivity, new Object[0]);
            androidx.activity.result.c cVarE = componentActivity.getActivityResultRegistry().e(strValueOf, new g(i16, i17), hVar);
            h0Var.f292782d = cVarE;
            cVarE.a(arrayList, new s3.i(s3.l.a()));
            componentActivity.overridePendingTransition(R.anim.e0, R.anim.e1);
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
