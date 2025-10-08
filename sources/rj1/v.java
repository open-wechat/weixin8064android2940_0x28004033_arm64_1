package rj1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f346515d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346516e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f346517f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f346518g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object[] f346519h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f0 f346520i;

    public v(String str, int i16, int i17, String str2, Object[] objArr, f0 f0Var) {
        this.f346515d = str;
        this.f346516e = i16;
        this.f346517f = i17;
        this.f346518g = str2;
        this.f346519h = objArr;
        this.f346520i = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            String str = this.f346515d;
            int i16 = this.f346516e;
            int i17 = this.f346517f;
            String str2 = this.f346518g;
            Object[] objArr = this.f346519h;
            p1.b(str, i16, i17, str2, Arrays.copyOf(objArr, objArr.length));
        } catch (Exception e16) {
            this.f346520i.getClass();
            m2.s("MicroMsg.BrandServiceImpl", "addToPreload ex %s", e16.getMessage());
        }
    }
}
