package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes2.dex */
public class FinderTabTipsInfo extends f {
    private static final FinderTabTipsInfo DEFAULT_INSTANCE = new FinderTabTipsInfo();
    public FinderRedDotCtrlInfo ctrl_info = FinderRedDotCtrlInfo.getDefaultInstance();
    public long object_id = 0;
    public String object_nonce_id = "";
    public int display_tab_type = 0;

    public static FinderTabTipsInfo create() {
        return new FinderTabTipsInfo();
    }

    public static FinderTabTipsInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderTabTipsInfo newBuilder() {
        return new FinderTabTipsInfo();
    }

    public FinderTabTipsInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderTabTipsInfo)) {
            return false;
        }
        FinderTabTipsInfo finderTabTipsInfo = (FinderTabTipsInfo) fVar;
        return oy0.f.a(this.ctrl_info, finderTabTipsInfo.ctrl_info) && oy0.f.a(Long.valueOf(this.object_id), Long.valueOf(finderTabTipsInfo.object_id)) && oy0.f.a(this.object_nonce_id, finderTabTipsInfo.object_nonce_id) && oy0.f.a(Integer.valueOf(this.display_tab_type), Integer.valueOf(finderTabTipsInfo.display_tab_type));
    }

    public FinderRedDotCtrlInfo getCtrlInfo() {
        return this.ctrl_info;
    }

    public FinderRedDotCtrlInfo getCtrl_info() {
        return this.ctrl_info;
    }

    public int getDisplayTabType() {
        return this.display_tab_type;
    }

    public int getDisplay_tab_type() {
        return this.display_tab_type;
    }

    public long getObjectId() {
        return this.object_id;
    }

    public String getObjectNonceId() {
        return this.object_nonce_id;
    }

    public long getObject_id() {
        return this.object_id;
    }

    public String getObject_nonce_id() {
        return this.object_nonce_id;
    }

    public FinderTabTipsInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderTabTipsInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            FinderRedDotCtrlInfo finderRedDotCtrlInfo = this.ctrl_info;
            if (finderRedDotCtrlInfo != null) {
                aVar.i(1, finderRedDotCtrlInfo.computeSize());
                this.ctrl_info.writeFields(aVar);
            }
            aVar.h(2, this.object_id);
            String str = this.object_nonce_id;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.display_tab_type);
            return 0;
        }
        if (i16 == 1) {
            FinderRedDotCtrlInfo finderRedDotCtrlInfo2 = this.ctrl_info;
            int i17 = (finderRedDotCtrlInfo2 != null ? 0 + gl5.a.i(1, finderRedDotCtrlInfo2.computeSize()) : 0) + gl5.a.h(2, this.object_id);
            String str2 = this.object_nonce_id;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.display_tab_type);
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.object_id = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                this.object_nonce_id = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.display_tab_type = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            FinderRedDotCtrlInfo finderRedDotCtrlInfo3 = new FinderRedDotCtrlInfo();
            if (bArr != null && bArr.length > 0) {
                finderRedDotCtrlInfo3.parseFrom(bArr);
            }
            this.ctrl_info = finderRedDotCtrlInfo3;
        }
        return 0;
    }

    public FinderTabTipsInfo setCtrlInfo(FinderRedDotCtrlInfo finderRedDotCtrlInfo) {
        this.ctrl_info = finderRedDotCtrlInfo;
        return this;
    }

    public FinderTabTipsInfo setCtrl_info(FinderRedDotCtrlInfo finderRedDotCtrlInfo) {
        this.ctrl_info = finderRedDotCtrlInfo;
        return this;
    }

    public FinderTabTipsInfo setDisplayTabType(int i16) {
        this.display_tab_type = i16;
        return this;
    }

    public FinderTabTipsInfo setDisplay_tab_type(int i16) {
        this.display_tab_type = i16;
        return this;
    }

    public FinderTabTipsInfo setObjectId(long j16) {
        this.object_id = j16;
        return this;
    }

    public FinderTabTipsInfo setObjectNonceId(String str) {
        this.object_nonce_id = str;
        return this;
    }

    public FinderTabTipsInfo setObject_id(long j16) {
        this.object_id = j16;
        return this;
    }

    public FinderTabTipsInfo setObject_nonce_id(String str) {
        this.object_nonce_id = str;
        return this;
    }

    public FinderTabTipsInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderTabTipsInfo parseFrom(byte[] bArr) {
        return (FinderTabTipsInfo) super.parseFrom(bArr);
    }
}
