package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class fi5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f399103d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f399104e;

    /* renamed from: f, reason: collision with root package name */
    public long f399105f;

    /* renamed from: g, reason: collision with root package name */
    public long f399106g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f399107h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fi5)) {
            return false;
        }
        fi5 fi5Var = (fi5) fVar;
        return oy0.f.a(this.f399103d, fi5Var.f399103d) && oy0.f.a(Boolean.valueOf(this.f399104e), Boolean.valueOf(fi5Var.f399104e)) && oy0.f.a(Long.valueOf(this.f399105f), Long.valueOf(fi5Var.f399105f)) && oy0.f.a(Long.valueOf(this.f399106g), Long.valueOf(fi5Var.f399106g)) && oy0.f.a(Boolean.valueOf(this.f399107h), Boolean.valueOf(fi5Var.f399107h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399103d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.a(2, this.f399104e);
            aVar.h(3, this.f399105f);
            aVar.h(4, this.f399106g);
            aVar.a(5, this.f399107h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList) + 0 + gl5.a.a(2, this.f399104e) + gl5.a.h(3, this.f399105f) + gl5.a.h(4, this.f399106g) + gl5.a.a(5, this.f399107h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        fi5 fi5Var = (fi5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                gi5 gi5Var = new gi5();
                if (bArr2 != null && bArr2.length > 0) {
                    gi5Var.parseFrom(bArr2);
                }
                fi5Var.f399103d.add(gi5Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            fi5Var.f399104e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fi5Var.f399105f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fi5Var.f399106g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fi5Var.f399107h = aVar3.c(iIntValue);
        return 0;
    }
}
