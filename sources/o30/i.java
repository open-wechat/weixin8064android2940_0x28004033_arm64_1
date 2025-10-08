package o30;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class i implements s50.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f316245a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f316246b;

    public i(int i16, r rVar) {
        this.f316245a = i16;
        this.f316246b = rVar;
    }

    @Override // s50.e
    public final void a(String phash, String pdqHash) {
        kotlin.jvm.internal.o.g(phash, "phash");
        kotlin.jvm.internal.o.g(pdqHash, "pdqHash");
        StringBuilder sb6 = new StringBuilder("computePHash putPHash key:");
        int i16 = this.f316245a;
        sb6.append(i16);
        sb6.append(" phash:");
        sb6.append(phash);
        sb6.append(" pdqHash:");
        sb6.append(pdqHash);
        m2.j("MicroMsg.ImgUpload.MsgImgFeatureService", sb6.toString(), null);
        ((HashMap) ((oh5.n) this.f316246b.f316263r).getValue()).put(Integer.valueOf(i16), new oh5.l(phash, pdqHash));
    }
}
