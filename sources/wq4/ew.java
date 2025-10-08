package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class ew extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398549d;

    /* renamed from: f, reason: collision with root package name */
    public int f398551f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f398552g;

    /* renamed from: h, reason: collision with root package name */
    public int f398553h;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f398550e = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f398554i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ew)) {
            return false;
        }
        ew ewVar = (ew) fVar;
        return oy0.f.a(Integer.valueOf(this.f398549d), Integer.valueOf(ewVar.f398549d)) && oy0.f.a(this.f398550e, ewVar.f398550e) && oy0.f.a(Integer.valueOf(this.f398551f), Integer.valueOf(ewVar.f398551f)) && oy0.f.a(this.f398552g, ewVar.f398552g) && oy0.f.a(Integer.valueOf(this.f398553h), Integer.valueOf(ewVar.f398553h)) && oy0.f.a(this.f398554i, ewVar.f398554i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398554i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398549d);
            aVar.g(2, 8, this.f398550e);
            aVar.e(3, this.f398551f);
            oh5 oh5Var = this.f398552g;
            if (oh5Var != null) {
                aVar.i(4, oh5Var.computeSize());
                this.f398552g.writeFields(aVar);
            }
            aVar.e(5, this.f398553h);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398549d) + 0 + gl5.a.g(2, 8, this.f398550e) + gl5.a.e(3, this.f398551f);
            oh5 oh5Var2 = this.f398552g;
            if (oh5Var2 != null) {
                iE += gl5.a.i(4, oh5Var2.computeSize());
            }
            return iE + gl5.a.e(5, this.f398553h) + gl5.a.g(6, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f398550e.clear();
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
        ew ewVar = (ew) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ewVar.f398549d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    fw fwVar = new fw();
                    if (bArr2 != null && bArr2.length > 0) {
                        fwVar.parseFrom(bArr2);
                    }
                    ewVar.f398550e.add(fwVar);
                }
                return 0;
            case 3:
                ewVar.f398551f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    oh5 oh5Var3 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var3.b(bArr3);
                    }
                    ewVar.f398552g = oh5Var3;
                }
                return 0;
            case 5:
                ewVar.f398553h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    iw iwVar = new iw();
                    if (bArr4 != null && bArr4.length > 0) {
                        iwVar.parseFrom(bArr4);
                    }
                    ewVar.f398554i.add(iwVar);
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            Integer numValueOf = Integer.valueOf(this.f398549d);
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "MemberCount", numValueOf, false);
            eVar.d(jSONObject, "ChatRoomMember", this.f398550e, false);
            eVar.d(jSONObject, "InfoMask", Integer.valueOf(this.f398551f), false);
            eVar.d(jSONObject, "ChatRoomUserName", this.f398552g, false);
            eVar.d(jSONObject, "WatchMemberCount", Integer.valueOf(this.f398553h), false);
            eVar.d(jSONObject, "WatchMembers", this.f398554i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
