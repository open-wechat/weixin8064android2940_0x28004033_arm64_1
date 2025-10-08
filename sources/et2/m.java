package et2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes4.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final m f223849d = new m();

    public m() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iH = n.f223850d.h();
        m2.j("MicroMsg.MJTemplateHandleNew", "updateAlbumUISelectLimit: newLimit:" + iH, null);
        if (iH > 0) {
            Iterator it = n.f223852f.iterator();
            while (it.hasNext()) {
                ((o) it.next()).b(iH);
            }
        }
        return f0.f319900a;
    }
}
