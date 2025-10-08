package gk1;

import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f247873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f247874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f247875f;

    public o(int i16, r rVar, String str) {
        this.f247873d = i16;
        this.f247874e = rVar;
        this.f247875f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.f247874e;
        int i16 = this.f247873d;
        if (i16 != 3) {
            w6.f(rVar.ga(i16, this.f247875f));
            return;
        }
        w6.f(r.f247881d);
        rVar.fa().remove("article_draft_key");
        rVar.fa().remove("picture_draft_key");
    }
}
