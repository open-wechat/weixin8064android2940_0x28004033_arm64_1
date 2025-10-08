package qb2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class h implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final FinderJumpInfo f334415d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f334416e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f334417f;

    /* renamed from: g, reason: collision with root package name */
    public int f334418g;

    /* renamed from: h, reason: collision with root package name */
    public final wf1 f334419h;

    public h(FinderJumpInfo data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f334415d = data;
        this.f334416e = new ArrayList();
        this.f334419h = i.f334463a.b(data.getExt_info());
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
