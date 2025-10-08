package vq4;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class b extends f {

    /* renamed from: d, reason: collision with root package name */
    public int f385523d;

    /* renamed from: e, reason: collision with root package name */
    public String f385524e;

    /* renamed from: f, reason: collision with root package name */
    public String f385525f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f385526g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f385527h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Integer.valueOf(this.f385523d), Integer.valueOf(bVar.f385523d)) && oy0.f.a(this.f385524e, bVar.f385524e) && oy0.f.a(this.f385525f, bVar.f385525f) && oy0.f.a(this.f385526g, bVar.f385526g) && oy0.f.a(Integer.valueOf(this.f385527h), Integer.valueOf(bVar.f385527h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f385523d);
            String str = this.f385524e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f385525f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, this.f385526g);
            aVar.e(5, this.f385527h);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f385523d) + 0;
            String str3 = this.f385524e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f385525f;
            if (str4 != null) {
                iE += gl5.a.j(3, str4);
            }
            return iE + gl5.a.g(4, 8, this.f385526g) + gl5.a.e(5, this.f385527h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f385526g.clear();
            hl5.a aVar2 = new hl5.a(bArr, f.unknownTagHandler);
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bVar.f385523d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bVar.f385524e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bVar.f385525f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            bVar.f385527h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            a aVar4 = new a();
            if (bArr2 != null && bArr2.length > 0) {
                aVar4.parseFrom(bArr2);
            }
            bVar.f385526g.add(aVar4);
        }
        return 0;
    }
}
