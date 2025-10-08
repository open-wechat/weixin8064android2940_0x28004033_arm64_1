package a95;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.view.TextureRegistry;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a */
    public final TextureRegistry f1867a;

    /* renamed from: b */
    public final SparseArray f1868b;

    /* renamed from: c */
    public final SparseArray f1869c;

    /* renamed from: d */
    public final ConcurrentHashMap f1870d;

    /* renamed from: e */
    public int f1871e;

    /* renamed from: f */
    public e f1872f;

    /* renamed from: g */
    public int f1873g;

    public i(TextureRegistry textureRegistry) {
        kotlin.jvm.internal.o.g(textureRegistry, "textureRegistry");
        this.f1867a = textureRegistry;
        this.f1868b = new SparseArray();
        this.f1869c = new SparseArray();
        this.f1870d = new ConcurrentHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final a95.b a(int r28) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a95.i.a(int):a95.b");
    }

    public final void b(int i16, int i17, int i18, int i19) {
        int i26;
        SparseArray sparseArray = this.f1869c;
        d dVar = (d) sparseArray.get(i16);
        if (dVar == null) {
            sparseArray.put(i16, new d(i16, i17, i18, i19));
            m2.j("MicroMsg.ILinkVoIP.FlutterTextureManager", "onUpdate() initial called with: memberId = " + i16 + ", width = " + i17 + ", height = " + i18 + ", rotate = " + i19, null);
        } else {
            if (i17 == dVar.f1845b && i18 == dVar.f1846c && i19 == dVar.f1847d) {
                return;
            }
            m2.j("MicroMsg.ILinkVoIP.FlutterTextureManager", "onUpdate() update called with: memberId = " + i16 + ", width = " + i17 + ", height = " + i18 + ", rotate = " + i19, null);
            sparseArray.put(i16, new d(i16, i17, i18, i19));
        }
        SparseArray sparseArray2 = this.f1868b;
        boolean z16 = false;
        if (sparseArray2.indexOfKey(i16) >= 0) {
            a aVar = (a) sparseArray2.get(i16);
            if (aVar != null) {
                if (aVar.f1805e.getWidth() != i17 && aVar.f1805e.getHeight() != i18) {
                    z16 = true;
                }
                a aVar2 = z16 ? aVar : null;
                if (aVar2 != null) {
                    Object obj = sparseArray.get(i16);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    d dVar2 = (d) obj;
                    aVar2.a(dVar2.f1845b, dVar2.f1846c);
                }
            }
            de4.z zVar = new de4.z();
            zVar.f210792d = ((a) sparseArray2.get(i16)).f1804d.id();
            boolean[] zArr = zVar.f210797i;
            zArr[1] = true;
            zVar.f210793e = ((d) sparseArray.get(i16)) != null ? r12.f1847d : 0L;
            zArr[2] = true;
            d dVar3 = (d) sparseArray.get(i16);
            zVar.f210794f = (dVar3 == null || (i26 = dVar3.f1846c) == 0) ? 1.0d : dVar3.f1845b / i26;
            zArr[3] = true;
            zVar.f210795g = ((d) sparseArray.get(i16)) != null ? r12.f1845b : 0.0d;
            zArr[4] = true;
            zVar.f210796h = ((d) sparseArray.get(i16)) != null ? r12.f1846c : 0.0d;
            zArr[5] = true;
            this.f1870d.put(Integer.valueOf(i16), Boolean.TRUE);
            com.tencent.mm.plugin.voipmp.platform.f0.f167272b.E(i16, zVar, h.f1862a);
        }
    }
}
