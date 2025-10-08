package bg2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import wq4.k71;
import wq4.r22;

/* loaded from: classes2.dex */
public final class m extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public r22 f15562a;

    /* renamed from: b, reason: collision with root package name */
    public k71 f15563b;

    /* renamed from: c, reason: collision with root package name */
    public int f15564c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i16, int i17, String str, r22 r22Var, k71 k71Var, int i18, int i19, kotlin.jvm.internal.i iVar) {
        super(i16, i17, str);
        r22Var = (i19 & 8) != 0 ? null : r22Var;
        k71Var = (i19 & 16) != 0 ? null : k71Var;
        i18 = (i19 & 32) != 0 ? -1 : i18;
        this.f15562a = r22Var;
        this.f15563b = k71Var;
        this.f15564c = i18;
    }
}
