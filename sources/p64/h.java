package p64;

import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LocalCheckResUpdateCacheFileEvent f325341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent) {
        super(0);
        this.f325341d = localCheckResUpdateCacheFileEvent;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        String str = vj0.b.e() + "textstatus/icon";
        if (!w6.k(str)) {
            w6.v(str);
        }
        w6.f(str);
        y yVar = y.f325504a;
        String filePath = this.f325341d.f51827g.f212723c;
        kotlin.jvm.internal.o.f(filePath, "filePath");
        yVar.b0(filePath);
        return oh5.f0.f319900a;
    }
}
