package fk;

import com.tencent.mm.plugin.appbrand.p9;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class h3 implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l3 f230004a;

    public h3(l3 l3Var) {
        this.f230004a = l3Var;
    }

    @Override // fk.u
    public void bufferStoreBindTo(long j16, long j17) {
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = ((p9) this.f230004a.f230035c).f81276a.f81071b;
        if (vVar != null) {
            vVar.bufferStoreBindTo(j16, j17);
        }
    }

    @Override // fk.u
    public int generateId() {
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = ((p9) this.f230004a.f230035c).f81276a.f81071b;
        if (vVar != null) {
            return vVar.P();
        }
        return 0;
    }

    @Override // fk.u
    public ByteBuffer getBuffer(int i16, boolean z16) {
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = ((p9) this.f230004a.f230035c).f81276a.f81071b;
        if (vVar != null) {
            return vVar.t0(i16, false);
        }
        return null;
    }

    @Override // fk.u
    public void releaseDirectByteBuffer(ByteBuffer byteBuffer) {
    }

    @Override // fk.u
    public void setBuffer(int i16, ByteBuffer byteBuffer) {
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = ((p9) this.f230004a.f230035c).f81276a.f81071b;
        if (vVar != null) {
            vVar.a0(i16, byteBuffer);
        }
    }

    @Override // fk.u
    public boolean supportBufferStoreBindTo() {
        com.tencent.mm.plugin.appbrand.jsruntime.v vVar = ((p9) this.f230004a.f230035c).f81276a.f81071b;
        if (vVar != null) {
            return vVar.supportBufferStoreBindTo();
        }
        return false;
    }
}
