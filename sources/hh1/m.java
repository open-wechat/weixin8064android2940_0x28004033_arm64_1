package hh1;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedHashSet;
import wk5.n0;

/* loaded from: classes7.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final m f261628d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        q qVar = q.f261632a;
        String strT = ((r4) ((oh5.n) q.f261635d).getValue()).t("lastActiveDevice", "");
        kotlin.jvm.internal.o.f(strT, "decodeString(...)");
        linkedHashSet.addAll(n0.a0(strT, new char[]{','}, false, 0, 6, null));
        return linkedHashSet;
    }
}
