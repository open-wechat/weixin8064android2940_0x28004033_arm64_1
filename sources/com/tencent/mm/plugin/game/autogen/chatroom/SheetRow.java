package com.tencent.mm.plugin.game.autogen.chatroom;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes4.dex */
public class SheetRow extends f {
    public LinkedList<String> sheet_col_list = new LinkedList<>();

    public static final SheetRow create() {
        return new SheetRow();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SheetRow) && oy0.f.a(this.sheet_col_list, ((SheetRow) fVar).sheet_col_list);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 1, this.sheet_col_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, this.sheet_col_list) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.sheet_col_list.clear();
            hl5.a aVar = new hl5.a(bArr, f.unknownTagHandler);
            for (int nextFieldNumber = f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        SheetRow sheetRow = (SheetRow) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        sheetRow.sheet_col_list.add(aVar2.k(iIntValue));
        return 0;
    }

    public SheetRow setSheet_col_list(LinkedList<String> linkedList) {
        this.sheet_col_list = linkedList;
        return this;
    }
}
