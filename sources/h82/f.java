package h82;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import oh5.f0;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f259823d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("#clearOldPath ROOT_PATH_OLD=");
        String str = x.f259884b;
        sb6.append(str);
        m2.j("FinderGesturesFilesManager", sb6.toString(), null);
        w6.f(str);
        m2.j("FinderGesturesFilesManager", "#clearOldPath done", null);
        return f0.f319900a;
    }
}
