package w63;

import android.app.ActivityManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes11.dex */
public class x extends com.tencent.mm.memory.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x f389385d = new x();

    /* renamed from: e, reason: collision with root package name */
    public static int f389386e = 0;

    @Override // com.tencent.mm.memory.g
    public Object b(Comparable comparable) {
        return new byte[((Integer) comparable).intValue()];
    }

    @Override // com.tencent.mm.memory.g
    public void c() {
        super.c();
    }

    @Override // com.tencent.mm.memory.g
    public long e(Object obj) {
        return ((byte[]) obj).length;
    }

    @Override // com.tencent.mm.memory.g
    public Comparable f(Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr == null || bArr.length <= 0) {
            return 0;
        }
        return Integer.valueOf(bArr.length);
    }

    @Override // com.tencent.mm.memory.g
    public long g() {
        return 10485760L;
    }

    @Override // com.tencent.mm.memory.g
    public long h() {
        if (f389386e <= 0) {
            f389386e = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        }
        return f389386e >= 512 ? 41943040L : 20971520L;
    }

    @Override // com.tencent.mm.memory.g
    public Comparable i(Comparable comparable) {
        return (Integer) comparable;
    }

    @Override // com.tencent.mm.memory.g
    public com.tencent.mm.memory.d j(Comparable comparable) {
        return new com.tencent.mm.memory.h(((Integer) comparable).intValue());
    }

    @Override // com.tencent.mm.memory.a
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public synchronized byte[] m(Integer num) {
        byte[] bArr;
        bArr = (byte[]) super.m(num);
        if (bArr == null) {
            bArr = new byte[num.intValue()];
        }
        return bArr;
    }

    public synchronized void o(byte[] bArr) {
        k(bArr);
    }
}
