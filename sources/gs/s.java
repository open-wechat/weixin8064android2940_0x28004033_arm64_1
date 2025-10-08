package gs;

import android.content.Context;
import android.os.SystemClock;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.IOException;
import java.lang.ref.WeakReference;
import oh3.g2;
import pe0.n0;

@cv4.b
/* loaded from: classes7.dex */
public final class s extends ug0.o implements hs.c0 {

    /* renamed from: m */
    public static final oh5.g f255568m;

    static {
        new p(null);
        f255568m = oh5.h.a(o.f255565d);
    }

    public void Ca(Context context, ls.k recordLoaderParams, ImageView imageView) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recordLoaderParams, "recordLoaderParams");
        kotlin.jvm.internal.o.g(imageView, "imageView");
        String strFa = Fa(recordLoaderParams);
        m2.j("MicroMsg.AppMsg.AppMsgLoaderFeatureService", "attachMsgImgThumb imageKey:" + strFa, null);
        ct4.z zVar = new ct4.z();
        zVar.l("Common_ImageKey", strFa);
        zVar.l("Common_TempFolder", new r6(((qy2.g) ((n0) bv4.n0.c(n0.class))).Ba(), strFa + "_thumb"));
        zVar.l("Common_StartTimestamp", Long.valueOf(SystemClock.elapsedRealtime()));
        zVar.l("Common_MakeSureUIThread", Boolean.TRUE);
        zVar.l("Common_ImageViewRef", new zs4.c(imageView));
        zVar.l("key_record_params", recordLoaderParams);
        imageView.setTag(R.id.h9z, strFa);
        new pe0.j(ph5.c0.k(ls.b.class, ls.f.class, ls.a.class, ls.m.class, ls.j.class, ls.e.class)).a(zVar, new WeakReference(new q(imageView)));
    }

    public String Fa(ls.k recordLoaderParams) {
        kotlin.jvm.internal.o.g(recordLoaderParams, "recordLoaderParams");
        StringBuilder sb6 = new StringBuilder("key_");
        sb6.append(recordLoaderParams.f299407a);
        sb6.append('_');
        xn4.h hVar = recordLoaderParams.f299408b;
        sb6.append(hVar.getString(hVar.f329097d + 3));
        sb6.append('_');
        sb6.append(recordLoaderParams.f299409c);
        return sb6.toString();
    }

    public String Ia(String imageKey, ls.k recordLoaderParams) throws IOException {
        kotlin.jvm.internal.o.g(imageKey, "imageKey");
        kotlin.jvm.internal.o.g(recordLoaderParams, "recordLoaderParams");
        g73.d dVar = recordLoaderParams.f299410d;
        xn4.h dataItem = recordLoaderParams.f299408b;
        if (dVar != null) {
            if (!(dVar.getLong(dVar.f236587d + 0) > 0)) {
                dVar = null;
            }
            if (dVar != null) {
                int i16 = a80.k.f1541b0;
                int i17 = dVar.f236587d;
                long j16 = dVar.getLong(i17 + 0);
                long j17 = dVar.getLong(i17 + 1);
                String msgTalker = dVar.getString(i17 + 3);
                int i18 = recordLoaderParams.f299409c;
                kotlin.jvm.internal.o.g(dataItem, "dataItem");
                kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
                ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
                String strG = g2.G(dataItem.getString(dataItem.f329097d + 3), msgTalker, j16, j17, i18);
                kotlin.jvm.internal.o.f(strG, "getThumbPath(...)");
                return strG;
            }
        }
        String strF = ct.a.f(dataItem);
        String str = (strF == null || wk5.n0.K(strF)) ^ true ? strF : null;
        if (str != null) {
            return str;
        }
        String strO = new r6(((qy2.g) ((n0) bv4.n0.c(n0.class))).Ba(), imageKey.concat("_thumb")).o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        return strO;
    }
}
