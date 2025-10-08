package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import java.util.Iterator;
import ll5.a;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class FinderTipsShowDiscoveryExtInfo extends f {
    public String show_ext_info;

    public static final FinderTipsShowDiscoveryExtInfo create() {
        return new FinderTipsShowDiscoveryExtInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof FinderTipsShowDiscoveryExtInfo) && oy0.f.a(this.show_ext_info, ((FinderTipsShowDiscoveryExtInfo) fVar).show_ext_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public f fromJson(String str) {
        if (str != null && "" != str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (((next.hashCode() == -86367474 && next.equals("show_ext_info")) ? (char) 0 : '\uffff') == 0) {
                        this.show_ext_info = (String) jSONObject.opt(next);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.show_ext_info;
            if (str != null) {
                aVar.j(1, str);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.show_ext_info;
            if (str2 != null) {
                return 0 + gl5.a.j(1, str2);
            }
            return 0;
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
        FinderTipsShowDiscoveryExtInfo finderTipsShowDiscoveryExtInfo = (FinderTipsShowDiscoveryExtInfo) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        finderTipsShowDiscoveryExtInfo.show_ext_info = aVar3.k(iIntValue);
        return 0;
    }

    public FinderTipsShowDiscoveryExtInfo setShow_ext_info(String str) {
        this.show_ext_info = str;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public JSONObject toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.f323081a.d(jSONObject, "show_ext_info", this.show_ext_info, true);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
