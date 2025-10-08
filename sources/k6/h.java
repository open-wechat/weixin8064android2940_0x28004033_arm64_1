package k6;

import android.content.Context;
import android.os.StatFs;
import java.io.File;
import kotlin.jvm.internal.q;
import pl5.p0;
import pl5.q0;

/* loaded from: classes11.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f286540d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(0);
        this.f286540d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        long jG;
        p0 p0Var = new p0();
        Context context = this.f286540d.f286541a;
        kotlin.jvm.internal.o.g(context, "context");
        File file = new File(context.getCacheDir(), "image_cache");
        file.mkdirs();
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            jG = ji5.p.g((long) (statFs.getBlockCountLong() * 0.02d * statFs.getBlockSizeLong()), 10485760L, 262144000L);
        } catch (Exception unused) {
            jG = 10485760;
        }
        p0Var.f328544j = new pl5.j(file, jG);
        p0Var.f328545k = null;
        return new q0(p0Var);
    }
}
