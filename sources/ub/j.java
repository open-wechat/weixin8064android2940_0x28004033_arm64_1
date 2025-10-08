package ub;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public abstract class j {

    /* renamed from: d */
    public final long f371727d;

    /* renamed from: e */
    public long f371728e;

    /* renamed from: f */
    public h f371729f;

    /* renamed from: g */
    public int f371730g;

    public j(long j16, o oVar) {
        new ArrayList();
        this.f371727d = j16;
    }

    public vb.a h() {
        return this.f371729f.f371721i.f371750a;
    }

    public e i() {
        return this.f371729f.f371721i.b(this.f371728e);
    }

    public int j() {
        return this.f371730g;
    }

    public long k() {
        m mVar = this.f371729f.f371721i;
        q qVar = q.OBJECT;
        int i16 = mVar.f371754e[2];
        if (i16 == 1) {
            return ((vb.b) h()).c();
        }
        if (i16 == 2) {
            return ((vb.b) h()).f();
        }
        if (i16 == 4) {
            return ((vb.b) h()).d();
        }
        if (i16 != 8) {
            return 0L;
        }
        return ((vb.b) h()).e();
    }

    public Object l(q qVar) {
        switch (qVar) {
            case OBJECT:
                return this.f371729f.f371721i.d(k());
            case BOOLEAN:
                return Boolean.valueOf(((vb.b) h()).c() != 0);
            case CHAR:
                vb.b bVar = (vb.b) h();
                char c16 = bVar.f380737b[bVar.a()].getChar(bVar.b());
                bVar.f380739d += 2;
                return Character.valueOf(c16);
            case FLOAT:
                vb.b bVar2 = (vb.b) h();
                float f16 = bVar2.f380737b[bVar2.a()].getFloat(bVar2.b());
                bVar2.f380739d += 4;
                return Float.valueOf(f16);
            case DOUBLE:
                vb.b bVar3 = (vb.b) h();
                double d16 = bVar3.f380737b[bVar3.a()].getDouble(bVar3.b());
                bVar3.f380739d += 8;
                return Double.valueOf(d16);
            case BYTE:
                return Byte.valueOf(((vb.b) h()).c());
            case SHORT:
                return Short.valueOf(((vb.b) h()).f());
            case INT:
                return Integer.valueOf(((vb.b) h()).d());
            case LONG:
                return Long.valueOf(((vb.b) h()).e());
            default:
                return null;
        }
    }
}
