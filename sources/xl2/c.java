package xl2;

import android.os.Looper;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderHomeSlideProfileUI;
import com.tencent.mm.sdk.platformtools.q3;
import h42.s;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c extends h42.d {

    /* renamed from: g */
    public final q3 f424687g = new q3(Looper.getMainLooper());

    /* renamed from: h */
    public long f424688h;

    /* renamed from: i */
    public final /* synthetic */ FinderHomeSlideProfileUI f424689i;

    public c(FinderHomeSlideProfileUI finderHomeSlideProfileUI) {
        this.f424689i = finderHomeSlideProfileUI;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        o.g(ev5, "ev");
        if (ev5 instanceof s) {
            this.f424687g.post(new b(ev5, this, this.f424689i));
        }
    }
}
