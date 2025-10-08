package mf;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes8.dex */
public final class p0 {

    /* renamed from: a */
    public static final p0 f304700a = new p0();

    /* renamed from: b */
    public static final Collection f304701b = new LinkedHashSet();

    public final void a(boolean z16) {
        Iterator it = f304701b.iterator();
        while (it.hasNext()) {
            yd.b bVar = (yd.b) ((h) it.next());
            bVar.getClass();
            m2.j("MicroMsg.AppBrandPageViewKeyboardHeightEmitter", "canDispatchKeyboardStatusChanged: " + z16, null);
            bVar.f434796i = z16;
        }
    }
}
