package y43;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import n70.a0;
import rd5.t0;

/* loaded from: classes3.dex */
public final class b implements a0 {

    /* renamed from: a */
    public final /* synthetic */ e f429740a;

    public b(e eVar) {
        this.f429740a = eVar;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        o.g(srcPath, "srcPath");
        o.g(destPath, "destPath");
        m2.j("MediaGallery.DefaultSaveComponent", "save translated image success, srcPath: " + srcPath + " , destPath: " + destPath, null);
        e eVar = this.f429740a;
        eVar.getClass();
        ((t0) t0.f344539d).B(new d(eVar));
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        o.g(srcPath, "srcPath");
        o.g(destPath, "destPath");
        m2.e("MediaGallery.DefaultSaveComponent", "save translated image failed, srcPath: " + srcPath + " , destPath: " + destPath, null);
        e eVar = this.f429740a;
        co.a.makeText(eVar.getContext(), eVar.getContext().getString(R.string.i87), 1).show();
    }
}
