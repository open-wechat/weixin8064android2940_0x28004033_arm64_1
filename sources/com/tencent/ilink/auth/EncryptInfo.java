package com.tencent.ilink.auth;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class EncryptInfo extends f {
    private static final EncryptInfo DEFAULT_INSTANCE = new EncryptInfo();
    private String checkstr;
    private String deviceid;
    private String randstr;
    private int tmstamp;
    private LinkedList<LiveActionType> actions = new LinkedList<>();
    private final boolean[] hasSetFields = new boolean[6];

    public static EncryptInfo create() {
        return new EncryptInfo();
    }

    public static EncryptInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static EncryptInfo newBuilder() {
        return new EncryptInfo();
    }

    public EncryptInfo addAllElementActions(Collection<LiveActionType> collection) {
        this.actions.addAll(collection);
        this.hasSetFields[2] = true;
        return this;
    }

    public EncryptInfo addElementActions(LiveActionType liveActionType) {
        this.actions.add(liveActionType);
        this.hasSetFields[2] = true;
        return this;
    }

    public EncryptInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof EncryptInfo)) {
            return false;
        }
        EncryptInfo encryptInfo = (EncryptInfo) fVar;
        return oy0.f.a(this.deviceid, encryptInfo.deviceid) && oy0.f.a(this.actions, encryptInfo.actions) && oy0.f.a(Integer.valueOf(this.tmstamp), Integer.valueOf(encryptInfo.tmstamp)) && oy0.f.a(this.randstr, encryptInfo.randstr) && oy0.f.a(this.checkstr, encryptInfo.checkstr);
    }

    public LinkedList<LiveActionType> getActions() {
        return this.actions;
    }

    public String getCheckstr() {
        return this.hasSetFields[5] ? this.checkstr : "";
    }

    public String getDeviceid() {
        return this.hasSetFields[1] ? this.deviceid : "";
    }

    public String getRandstr() {
        return this.hasSetFields[4] ? this.randstr : "";
    }

    public int getTmstamp() {
        return this.tmstamp;
    }

    public boolean hasActions() {
        return hasFieldNumber(2);
    }

    public boolean hasCheckstr() {
        return hasFieldNumber(5);
    }

    public boolean hasDeviceid() {
        return hasFieldNumber(1);
    }

    public boolean hasFieldNumber(int i16) {
        return this.hasSetFields[i16];
    }

    public boolean hasRandstr() {
        return hasFieldNumber(4);
    }

    public boolean hasTmstamp() {
        return hasFieldNumber(3);
    }

    public EncryptInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new EncryptInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.deviceid;
            if (str != null && this.hasSetFields[1]) {
                aVar.j(1, str);
            }
            LinkedList linkedList = new LinkedList();
            Iterator<LiveActionType> it = this.actions.iterator();
            while (it.hasNext()) {
                linkedList.add(Integer.valueOf(it.next().value));
            }
            aVar.g(2, 2, linkedList);
            if (this.hasSetFields[3]) {
                aVar.e(3, this.tmstamp);
            }
            String str2 = this.randstr;
            if (str2 != null && this.hasSetFields[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.checkstr;
            if (str3 != null && this.hasSetFields[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.deviceid;
            if (str4 != null && this.hasSetFields[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            LinkedList linkedList2 = new LinkedList();
            Iterator<LiveActionType> it5 = this.actions.iterator();
            while (it5.hasNext()) {
                linkedList2.add(Integer.valueOf(it5.next().value));
            }
            int iG = iJ + gl5.a.g(2, 2, linkedList2);
            if (this.hasSetFields[3]) {
                iG += gl5.a.e(3, this.tmstamp);
            }
            String str5 = this.randstr;
            if (str5 != null && this.hasSetFields[4]) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.checkstr;
            return (str6 == null || !this.hasSetFields[5]) ? iG : iG + gl5.a.j(5, str6);
        }
        if (i16 == 2) {
            this.actions.clear();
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
        if (iIntValue == 1) {
            this.deviceid = aVar3.k(iIntValue);
            this.hasSetFields[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.actions.add(LiveActionType.forNumber(aVar3.g(iIntValue)));
            this.hasSetFields[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.tmstamp = aVar3.g(iIntValue);
            this.hasSetFields[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.randstr = aVar3.k(iIntValue);
            this.hasSetFields[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.checkstr = aVar3.k(iIntValue);
        this.hasSetFields[5] = true;
        return 0;
    }

    public EncryptInfo setActions(LinkedList<LiveActionType> linkedList) {
        this.actions = linkedList;
        this.hasSetFields[2] = true;
        return this;
    }

    public EncryptInfo setCheckstr(String str) {
        this.checkstr = str;
        this.hasSetFields[5] = true;
        return this;
    }

    public EncryptInfo setDeviceid(String str) {
        this.deviceid = str;
        this.hasSetFields[1] = true;
        return this;
    }

    public EncryptInfo setRandstr(String str) {
        this.randstr = str;
        this.hasSetFields[4] = true;
        return this;
    }

    public EncryptInfo setTmstamp(int i16) {
        this.tmstamp = i16;
        this.hasSetFields[3] = true;
        return this;
    }

    public EncryptInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public EncryptInfo parseFrom(byte[] bArr) {
        return (EncryptInfo) super.parseFrom(bArr);
    }
}
