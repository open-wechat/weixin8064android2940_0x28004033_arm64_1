package com.tencent.wechat.aff.ext_device;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;

/* loaded from: classes4.dex */
public class e extends f {

    /* renamed from: d, reason: collision with root package name */
    public int f202768d;

    /* renamed from: e, reason: collision with root package name */
    public g f202769e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f202770f = new boolean[3];

    static {
        new e();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e parseFrom(byte[] bArr) {
        return (e) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(Integer.valueOf(this.f202768d), Integer.valueOf(eVar.f202768d)) && oy0.f.a(this.f202769e, eVar.f202769e);
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new e();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f202770f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f202768d);
            }
            g gVar = this.f202769e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f202768d) : 0;
            g gVar2 = this.f202769e;
            return (gVar2 == null || !zArr[2]) ? iE : iE + gl5.a.b(2, gVar2);
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f202768d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f202769e = aVar3.d(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
