package sj2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class h extends po2.c {

    /* renamed from: l, reason: collision with root package name */
    public final int f356800l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String title) {
        super(title);
        o.g(title, "title");
        this.f356800l = (int) a3.f181960a.getResources().getDimension(R.dimen.f36550dv);
    }

    @Override // po2.k, po2.i
    public int a() {
        return R.layout.b39;
    }

    @Override // po2.i
    public int[] b() {
        return new int[]{0, 24};
    }

    @Override // po2.c
    public int[] n() {
        int i16 = this.f356800l;
        return new int[]{i16, i16};
    }
}
