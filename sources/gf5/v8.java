package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245301d;

    /* renamed from: e, reason: collision with root package name */
    public String f245302e;

    /* renamed from: f, reason: collision with root package name */
    public String f245303f;

    /* renamed from: g, reason: collision with root package name */
    public w8 f245304g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245305h = new boolean[5];

    static {
        new v8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public v8 parseFrom(byte[] bArr) {
        return (v8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v8)) {
            return false;
        }
        v8 v8Var = (v8) fVar;
        return oy0.f.a(Integer.valueOf(this.f245301d), Integer.valueOf(v8Var.f245301d)) && oy0.f.a(this.f245302e, v8Var.f245302e) && oy0.f.a(this.f245303f, v8Var.f245303f) && oy0.f.a(this.f245304g, v8Var.f245304g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245305h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245301d);
            }
            String str = this.f245302e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f245303f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            w8 w8Var = this.f245304g;
            if (w8Var != null && zArr[4]) {
                aVar.i(4, w8Var.computeSize());
                this.f245304g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245301d) : 0;
            String str3 = this.f245302e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f245303f;
            if (str4 != null && zArr[3]) {
                iE += gl5.a.j(3, str4);
            }
            w8 w8Var2 = this.f245304g;
            return (w8Var2 == null || !zArr[4]) ? iE : iE + gl5.a.i(4, w8Var2.computeSize());
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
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
            this.f245301d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245302e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245303f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            w8 w8Var3 = new w8();
            if (bArr != null && bArr.length > 0) {
                w8Var3.parseFrom(bArr);
            }
            this.f245304g = w8Var3;
        }
        zArr[4] = true;
        return 0;
    }
}
