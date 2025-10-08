package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes9.dex */
public class SearchSyncClientCustomInfo extends f {
    private static final SearchSyncClientCustomInfo DEFAULT_INSTANCE = new SearchSyncClientCustomInfo();
    public LinkedList<LiteAppVersionInfo> liteapp_version_list = new LinkedList<>();

    public static class LiteAppVersionInfo extends f {
        private static final LiteAppVersionInfo DEFAULT_INSTANCE = new LiteAppVersionInfo();
        public String appid = "";
        public String version = "";

        public static LiteAppVersionInfo create() {
            return new LiteAppVersionInfo();
        }

        public static LiteAppVersionInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static LiteAppVersionInfo newBuilder() {
            return new LiteAppVersionInfo();
        }

        public LiteAppVersionInfo build() {
            return this;
        }

        @Override // com.tencent.mm.protobuf.f
        public boolean compareContent(f fVar) {
            if (fVar == null || !(fVar instanceof LiteAppVersionInfo)) {
                return false;
            }
            LiteAppVersionInfo liteAppVersionInfo = (LiteAppVersionInfo) fVar;
            return oy0.f.a(this.appid, liteAppVersionInfo.appid) && oy0.f.a(this.version, liteAppVersionInfo.version);
        }

        public String getAppid() {
            return this.appid;
        }

        public String getVersion() {
            return this.version;
        }

        public LiteAppVersionInfo mergeFrom(f fVar) {
            parseFrom(fVar.getData());
            return this;
        }

        @Override // com.tencent.mm.protobuf.f
        public f newInstance() {
            return new LiteAppVersionInfo();
        }

        @Override // com.tencent.mm.protobuf.f
        public final int op(int i16, Object... objArr) {
            if (i16 == 0) {
                a aVar = (a) objArr[0];
                String str = this.appid;
                if (str != null) {
                    aVar.j(1, str);
                }
                String str2 = this.version;
                if (str2 != null) {
                    aVar.j(2, str2);
                }
                return 0;
            }
            if (i16 == 1) {
                String str3 = this.appid;
                int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
                String str4 = this.version;
                return str4 != null ? iJ + gl5.a.j(2, str4) : iJ;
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
            if (iIntValue == 1) {
                this.appid = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 2) {
                return -1;
            }
            this.version = aVar3.k(iIntValue);
            return 0;
        }

        public LiteAppVersionInfo setAppid(String str) {
            this.appid = str;
            return this;
        }

        public LiteAppVersionInfo setVersion(String str) {
            this.version = str;
            return this;
        }

        public LiteAppVersionInfo mergeFrom(byte[] bArr) {
            parseFrom(bArr);
            return this;
        }

        @Override // com.tencent.mm.protobuf.f
        public LiteAppVersionInfo parseFrom(byte[] bArr) {
            return (LiteAppVersionInfo) super.parseFrom(bArr);
        }
    }

    public static SearchSyncClientCustomInfo create() {
        return new SearchSyncClientCustomInfo();
    }

    public static SearchSyncClientCustomInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static SearchSyncClientCustomInfo newBuilder() {
        return new SearchSyncClientCustomInfo();
    }

    public SearchSyncClientCustomInfo addAllElementLiteappVersionList(Collection<LiteAppVersionInfo> collection) {
        this.liteapp_version_list.addAll(collection);
        return this;
    }

    public SearchSyncClientCustomInfo addAllElementLiteapp_version_list(Collection<LiteAppVersionInfo> collection) {
        this.liteapp_version_list.addAll(collection);
        return this;
    }

    public SearchSyncClientCustomInfo addElementLiteappVersionList(LiteAppVersionInfo liteAppVersionInfo) {
        this.liteapp_version_list.add(liteAppVersionInfo);
        return this;
    }

    public SearchSyncClientCustomInfo addElementLiteapp_version_list(LiteAppVersionInfo liteAppVersionInfo) {
        this.liteapp_version_list.add(liteAppVersionInfo);
        return this;
    }

    public SearchSyncClientCustomInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        return fVar != null && (fVar instanceof SearchSyncClientCustomInfo) && oy0.f.a(this.liteapp_version_list, ((SearchSyncClientCustomInfo) fVar).liteapp_version_list);
    }

    public LinkedList<LiteAppVersionInfo> getLiteappVersionList() {
        return this.liteapp_version_list;
    }

    public LinkedList<LiteAppVersionInfo> getLiteapp_version_list() {
        return this.liteapp_version_list;
    }

    public SearchSyncClientCustomInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new SearchSyncClientCustomInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((a) objArr[0]).g(1, 8, this.liteapp_version_list);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.liteapp_version_list) + 0;
        }
        if (i16 == 2) {
            this.liteapp_version_list.clear();
            hl5.a aVar = new hl5.a((byte[]) objArr[0], f.unknownTagHandler);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            LiteAppVersionInfo liteAppVersionInfo = new LiteAppVersionInfo();
            if (bArr != null && bArr.length > 0) {
                liteAppVersionInfo.parseFrom(bArr);
            }
            this.liteapp_version_list.add(liteAppVersionInfo);
        }
        return 0;
    }

    public SearchSyncClientCustomInfo setLiteappVersionList(LinkedList<LiteAppVersionInfo> linkedList) {
        this.liteapp_version_list = linkedList;
        return this;
    }

    public SearchSyncClientCustomInfo setLiteapp_version_list(LinkedList<LiteAppVersionInfo> linkedList) {
        this.liteapp_version_list = linkedList;
        return this;
    }

    public SearchSyncClientCustomInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public SearchSyncClientCustomInfo parseFrom(byte[] bArr) {
        return (SearchSyncClientCustomInfo) super.parseFrom(bArr);
    }
}
