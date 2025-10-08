package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes2.dex */
public class WxaEvaluateWording extends f {
    public int star_num;
    public String wording;

    public static final WxaEvaluateWording create() {
        return new WxaEvaluateWording();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof WxaEvaluateWording)) {
            return false;
        }
        WxaEvaluateWording wxaEvaluateWording = (WxaEvaluateWording) fVar;
        return oy0.f.a(Integer.valueOf(this.star_num), Integer.valueOf(wxaEvaluateWording.star_num)) && oy0.f.a(this.wording, wxaEvaluateWording.wording);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.star_num);
            String str = this.wording;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.star_num) + 0;
            String str2 = this.wording;
            return str2 != null ? iE + gl5.a.j(2, str2) : iE;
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
        WxaEvaluateWording wxaEvaluateWording = (WxaEvaluateWording) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wxaEvaluateWording.star_num = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        wxaEvaluateWording.wording = aVar3.k(iIntValue);
        return 0;
    }

    public WxaEvaluateWording setStar_num(int i16) {
        this.star_num = i16;
        return this;
    }

    public WxaEvaluateWording setWording(String str) {
        this.wording = str;
        return this;
    }
}
