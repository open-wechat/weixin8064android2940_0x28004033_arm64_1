package ao2;

import ah0.v;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import mj0.n;

/* loaded from: classes3.dex */
public final class h implements oj0.e {

    /* renamed from: a */
    public final /* synthetic */ i f8260a;

    /* renamed from: b */
    public final /* synthetic */ i f8261b;

    public h(i iVar, i iVar2) {
        this.f8260a = iVar;
        this.f8261b = iVar2;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            if (!(!bitmap.isRecycled())) {
                bitmap = null;
            }
            if (bitmap != null) {
                i iVar = this.f8260a;
                String str = iVar.f8264c;
                StringBuilder sb6 = new StringBuilder("loaded, view:");
                WeakReference weakReference = iVar.f8265d;
                View view = (View) weakReference.get();
                sb6.append(view != null ? Integer.valueOf(view.hashCode()) : null);
                sb6.append(", ");
                i iVar2 = this.f8261b;
                sb6.append(iVar2.f8262a);
                m2.j(str, sb6.toString(), null);
                View view2 = (View) weakReference.get();
                Object tag = view2 != null ? view2.getTag(iVar.f8263b) : null;
                String str2 = tag instanceof String ? (String) tag : null;
                if (o.b(iVar2.f8262a, str2)) {
                    v.V(new g(iVar, bitmap));
                    return;
                }
                StringBuilder sb7 = new StringBuilder("loaded not match, view:");
                View view3 = (View) weakReference.get();
                sb7.append(view3 != null ? Integer.valueOf(view3.hashCode()) : null);
                sb7.append(", lastUrl:");
                sb7.append(str2);
                m2.j(iVar.f8264c, sb7.toString(), null);
            }
        }
    }
}
