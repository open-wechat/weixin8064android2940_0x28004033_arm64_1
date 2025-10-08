package y43;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l43.k;
import n70.a0;
import rd5.t0;

/* loaded from: classes3.dex */
public final class c implements a0 {

    /* renamed from: a */
    public final /* synthetic */ String f429741a;

    /* renamed from: b */
    public final /* synthetic */ e f429742b;

    /* renamed from: c */
    public final /* synthetic */ k f429743c;

    public c(String str, e eVar, k kVar) {
        this.f429741a = str;
        this.f429742b = eVar;
        this.f429743c = kVar;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        o.g(srcPath, "srcPath");
        o.g(destPath, "destPath");
        m2.j("MediaGallery.DefaultSaveComponent", "save video success, srcPath: " + this.f429741a + " , destPath: " + destPath, null);
        e eVar = this.f429742b;
        eVar.getClass();
        ((t0) t0.f344539d).B(new d(eVar));
        mt4.c.f(destPath, eVar.getActivity());
        eVar.K3(this.f429743c, destPath);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        o.g(srcPath, "srcPath");
        o.g(destPath, "destPath");
        m2.e("MediaGallery.DefaultSaveComponent", "save video failed, srcPath: " + this.f429741a + " , destPath: " + destPath, null);
        e eVar = this.f429742b;
        co.a.makeText(eVar.getContext(), eVar.getContext().getString(R.string.nvo), 1).show();
    }
}
