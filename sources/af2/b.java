package af2;

import android.view.ViewGroup;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes2.dex */
public class b implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final String f2893d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup.MarginLayoutParams f2894e;

    public b(String desc, ViewGroup.MarginLayoutParams lp5) {
        o.g(desc, "desc");
        o.g(lp5, "lp");
        this.f2893d = desc;
        this.f2894e = lp5;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        if (obj instanceof b) {
            return o.b(this.f2893d, ((b) obj).f2893d) ? 0 : -1;
        }
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return CdnLogic.kMediaTypeExposeImage;
    }
}
