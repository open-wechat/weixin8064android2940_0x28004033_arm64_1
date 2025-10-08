package wq4;

import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y96 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415017d;

    /* renamed from: e, reason: collision with root package name */
    public long f415018e;

    /* renamed from: f, reason: collision with root package name */
    public int f415019f;

    /* renamed from: g, reason: collision with root package name */
    public int f415020g;

    /* renamed from: h, reason: collision with root package name */
    public int f415021h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f415022i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y96)) {
            return false;
        }
        y96 y96Var = (y96) fVar;
        return oy0.f.a(this.f415017d, y96Var.f415017d) && oy0.f.a(Long.valueOf(this.f415018e), Long.valueOf(y96Var.f415018e)) && oy0.f.a(Integer.valueOf(this.f415019f), Integer.valueOf(y96Var.f415019f)) && oy0.f.a(Integer.valueOf(this.f415020g), Integer.valueOf(y96Var.f415020g)) && oy0.f.a(Integer.valueOf(this.f415021h), Integer.valueOf(y96Var.f415021h)) && oy0.f.a(this.f415022i, y96Var.f415022i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415017d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f415018e);
            aVar.e(3, this.f415019f);
            aVar.e(4, this.f415020g);
            aVar.e(5, this.f415021h);
            aVar.g(6, 1, this.f415022i);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f415017d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f415018e) + gl5.a.e(3, this.f415019f) + gl5.a.e(4, this.f415020g) + gl5.a.e(5, this.f415021h) + gl5.a.g(6, 1, this.f415022i);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415022i.clear();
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
        y96 y96Var = (y96) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                y96Var.f415017d = aVar3.k(iIntValue);
                return 0;
            case 2:
                y96Var.f415018e = aVar3.i(iIntValue);
                return 0;
            case 3:
                y96Var.f415019f = aVar3.g(iIntValue);
                return 0;
            case 4:
                y96Var.f415020g = aVar3.g(iIntValue);
                return 0;
            case 5:
                y96Var.f415021h = aVar3.g(iIntValue);
                return 0;
            case 6:
                y96Var.f415022i.add(aVar3.k(iIntValue));
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f415017d;
            oy0.e eVar = oy0.f.f323081a;
            eVar.d(jSONObject, "Content", str, false);
            eVar.d(jSONObject, "SaveTs", Long.valueOf(this.f415018e), false);
            eVar.d(jSONObject, "DirectShowTs", Integer.valueOf(this.f415019f), false);
            eVar.d(jSONObject, "ShowAndRefreshTs", Integer.valueOf(this.f415020g), false);
            eVar.d(jSONObject, "Category", Integer.valueOf(this.f415021h), false);
            eVar.d(jSONObject, "DocidList", this.f415022i, false);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
