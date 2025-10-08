package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class WxaRelateWeAppList extends f {
    public LinkedList<WxaRelateWeAppInfo> weapp_info_list = new LinkedList<>();
    public String weapp_register_title;

    public static final WxaRelateWeAppList create() {
        return new WxaRelateWeAppList();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof WxaRelateWeAppList)) {
            return false;
        }
        WxaRelateWeAppList wxaRelateWeAppList = (WxaRelateWeAppList) fVar;
        return oy0.f.a(this.weapp_register_title, wxaRelateWeAppList.weapp_register_title) && oy0.f.a(this.weapp_info_list, wxaRelateWeAppList.weapp_info_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.weapp_register_title;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, this.weapp_info_list);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.weapp_register_title;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 8, this.weapp_info_list);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.weapp_info_list.clear();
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
        WxaRelateWeAppList wxaRelateWeAppList = (WxaRelateWeAppList) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wxaRelateWeAppList.weapp_register_title = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            WxaRelateWeAppInfo wxaRelateWeAppInfo = new WxaRelateWeAppInfo();
            if (bArr2 != null && bArr2.length > 0) {
                wxaRelateWeAppInfo.parseFrom(bArr2);
            }
            wxaRelateWeAppList.weapp_info_list.add(wxaRelateWeAppInfo);
        }
        return 0;
    }

    public WxaRelateWeAppList setWeapp_info_list(LinkedList<WxaRelateWeAppInfo> linkedList) {
        this.weapp_info_list = linkedList;
        return this;
    }

    public WxaRelateWeAppList setWeapp_register_title(String str) {
        this.weapp_register_title = str;
        return this;
    }
}
