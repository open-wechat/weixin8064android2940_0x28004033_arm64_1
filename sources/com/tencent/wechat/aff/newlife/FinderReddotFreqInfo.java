package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import java.util.Collection;
import java.util.LinkedList;
import ll5.a;

/* loaded from: classes8.dex */
public class FinderReddotFreqInfo extends f {
    private static final FinderReddotFreqInfo DEFAULT_INSTANCE = new FinderReddotFreqInfo();
    public LinkedList<ExposeInfo> expose_infos = new LinkedList<>();
    public FinderReddotFreqConfig finder_reddot_freq_config = FinderReddotFreqConfig.getDefaultInstance();

    public static class ExposeInfo extends f {
        private static final ExposeInfo DEFAULT_INSTANCE = new ExposeInfo();
        public String path = "";
        public int accum_expose_count = 0;
        public int accum_penalty_count = 0;
        public int business_type = 0;
        public boolean is_penalized = false;
        public boolean is_next_penalized = false;

        public static ExposeInfo create() {
            return new ExposeInfo();
        }

        public static ExposeInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static ExposeInfo newBuilder() {
            return new ExposeInfo();
        }

        public ExposeInfo build() {
            return this;
        }

        @Override // com.tencent.mm.protobuf.f
        public boolean compareContent(f fVar) {
            if (fVar == null || !(fVar instanceof ExposeInfo)) {
                return false;
            }
            ExposeInfo exposeInfo = (ExposeInfo) fVar;
            return oy0.f.a(this.path, exposeInfo.path) && oy0.f.a(Integer.valueOf(this.accum_expose_count), Integer.valueOf(exposeInfo.accum_expose_count)) && oy0.f.a(Integer.valueOf(this.accum_penalty_count), Integer.valueOf(exposeInfo.accum_penalty_count)) && oy0.f.a(Integer.valueOf(this.business_type), Integer.valueOf(exposeInfo.business_type)) && oy0.f.a(Boolean.valueOf(this.is_penalized), Boolean.valueOf(exposeInfo.is_penalized)) && oy0.f.a(Boolean.valueOf(this.is_next_penalized), Boolean.valueOf(exposeInfo.is_next_penalized));
        }

        public int getAccumExposeCount() {
            return this.accum_expose_count;
        }

        public int getAccumPenaltyCount() {
            return this.accum_penalty_count;
        }

        public int getAccum_expose_count() {
            return this.accum_expose_count;
        }

        public int getAccum_penalty_count() {
            return this.accum_penalty_count;
        }

        public int getBusinessType() {
            return this.business_type;
        }

        public int getBusiness_type() {
            return this.business_type;
        }

        public boolean getIsNextPenalized() {
            return this.is_next_penalized;
        }

        public boolean getIsPenalized() {
            return this.is_penalized;
        }

        public boolean getIs_next_penalized() {
            return this.is_next_penalized;
        }

        public boolean getIs_penalized() {
            return this.is_penalized;
        }

        public String getPath() {
            return this.path;
        }

        public ExposeInfo mergeFrom(f fVar) {
            parseFrom(fVar.getData());
            return this;
        }

        @Override // com.tencent.mm.protobuf.f
        public f newInstance() {
            return new ExposeInfo();
        }

        @Override // com.tencent.mm.protobuf.f
        public final int op(int i16, Object... objArr) {
            if (i16 == 0) {
                a aVar = (a) objArr[0];
                String str = this.path;
                if (str != null) {
                    aVar.j(1, str);
                }
                aVar.e(2, this.accum_expose_count);
                aVar.e(3, this.accum_penalty_count);
                aVar.e(4, this.business_type);
                aVar.a(5, this.is_penalized);
                aVar.a(6, this.is_next_penalized);
                return 0;
            }
            if (i16 == 1) {
                String str2 = this.path;
                return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.accum_expose_count) + gl5.a.e(3, this.accum_penalty_count) + gl5.a.e(4, this.business_type) + gl5.a.a(5, this.is_penalized) + gl5.a.a(6, this.is_next_penalized);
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
            switch (iIntValue) {
                case 1:
                    this.path = aVar3.k(iIntValue);
                    return 0;
                case 2:
                    this.accum_expose_count = aVar3.g(iIntValue);
                    return 0;
                case 3:
                    this.accum_penalty_count = aVar3.g(iIntValue);
                    return 0;
                case 4:
                    this.business_type = aVar3.g(iIntValue);
                    return 0;
                case 5:
                    this.is_penalized = aVar3.c(iIntValue);
                    return 0;
                case 6:
                    this.is_next_penalized = aVar3.c(iIntValue);
                    return 0;
                default:
                    return -1;
            }
        }

        public ExposeInfo setAccumExposeCount(int i16) {
            this.accum_expose_count = i16;
            return this;
        }

        public ExposeInfo setAccumPenaltyCount(int i16) {
            this.accum_penalty_count = i16;
            return this;
        }

        public ExposeInfo setAccum_expose_count(int i16) {
            this.accum_expose_count = i16;
            return this;
        }

        public ExposeInfo setAccum_penalty_count(int i16) {
            this.accum_penalty_count = i16;
            return this;
        }

        public ExposeInfo setBusinessType(int i16) {
            this.business_type = i16;
            return this;
        }

        public ExposeInfo setBusiness_type(int i16) {
            this.business_type = i16;
            return this;
        }

        public ExposeInfo setIsNextPenalized(boolean z16) {
            this.is_next_penalized = z16;
            return this;
        }

        public ExposeInfo setIsPenalized(boolean z16) {
            this.is_penalized = z16;
            return this;
        }

        public ExposeInfo setIs_next_penalized(boolean z16) {
            this.is_next_penalized = z16;
            return this;
        }

        public ExposeInfo setIs_penalized(boolean z16) {
            this.is_penalized = z16;
            return this;
        }

        public ExposeInfo setPath(String str) {
            this.path = str;
            return this;
        }

        public ExposeInfo mergeFrom(byte[] bArr) {
            parseFrom(bArr);
            return this;
        }

        @Override // com.tencent.mm.protobuf.f
        public ExposeInfo parseFrom(byte[] bArr) {
            return (ExposeInfo) super.parseFrom(bArr);
        }
    }

    public static FinderReddotFreqInfo create() {
        return new FinderReddotFreqInfo();
    }

    public static FinderReddotFreqInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderReddotFreqInfo newBuilder() {
        return new FinderReddotFreqInfo();
    }

    public FinderReddotFreqInfo addAllElementExposeInfos(Collection<ExposeInfo> collection) {
        this.expose_infos.addAll(collection);
        return this;
    }

    public FinderReddotFreqInfo addAllElementExpose_infos(Collection<ExposeInfo> collection) {
        this.expose_infos.addAll(collection);
        return this;
    }

    public FinderReddotFreqInfo addElementExposeInfos(ExposeInfo exposeInfo) {
        this.expose_infos.add(exposeInfo);
        return this;
    }

    public FinderReddotFreqInfo addElementExpose_infos(ExposeInfo exposeInfo) {
        this.expose_infos.add(exposeInfo);
        return this;
    }

    public FinderReddotFreqInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderReddotFreqInfo)) {
            return false;
        }
        FinderReddotFreqInfo finderReddotFreqInfo = (FinderReddotFreqInfo) fVar;
        return oy0.f.a(this.expose_infos, finderReddotFreqInfo.expose_infos) && oy0.f.a(this.finder_reddot_freq_config, finderReddotFreqInfo.finder_reddot_freq_config);
    }

    public LinkedList<ExposeInfo> getExposeInfos() {
        return this.expose_infos;
    }

    public LinkedList<ExposeInfo> getExpose_infos() {
        return this.expose_infos;
    }

    public FinderReddotFreqConfig getFinderReddotFreqConfig() {
        return this.finder_reddot_freq_config;
    }

    public FinderReddotFreqConfig getFinder_reddot_freq_config() {
        return this.finder_reddot_freq_config;
    }

    public FinderReddotFreqInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderReddotFreqInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.g(1, 8, this.expose_infos);
            FinderReddotFreqConfig finderReddotFreqConfig = this.finder_reddot_freq_config;
            if (finderReddotFreqConfig != null) {
                aVar.i(2, finderReddotFreqConfig.computeSize());
                this.finder_reddot_freq_config.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, this.expose_infos) + 0;
            FinderReddotFreqConfig finderReddotFreqConfig2 = this.finder_reddot_freq_config;
            return finderReddotFreqConfig2 != null ? iG + gl5.a.i(2, finderReddotFreqConfig2.computeSize()) : iG;
        }
        if (i16 == 2) {
            this.expose_infos.clear();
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ExposeInfo exposeInfo = new ExposeInfo();
                if (bArr != null && bArr.length > 0) {
                    exposeInfo.parseFrom(bArr);
                }
                this.expose_infos.add(exposeInfo);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            FinderReddotFreqConfig finderReddotFreqConfig3 = new FinderReddotFreqConfig();
            if (bArr2 != null && bArr2.length > 0) {
                finderReddotFreqConfig3.parseFrom(bArr2);
            }
            this.finder_reddot_freq_config = finderReddotFreqConfig3;
        }
        return 0;
    }

    public FinderReddotFreqInfo setExposeInfos(LinkedList<ExposeInfo> linkedList) {
        this.expose_infos = linkedList;
        return this;
    }

    public FinderReddotFreqInfo setExpose_infos(LinkedList<ExposeInfo> linkedList) {
        this.expose_infos = linkedList;
        return this;
    }

    public FinderReddotFreqInfo setFinderReddotFreqConfig(FinderReddotFreqConfig finderReddotFreqConfig) {
        this.finder_reddot_freq_config = finderReddotFreqConfig;
        return this;
    }

    public FinderReddotFreqInfo setFinder_reddot_freq_config(FinderReddotFreqConfig finderReddotFreqConfig) {
        this.finder_reddot_freq_config = finderReddotFreqConfig;
        return this;
    }

    public FinderReddotFreqInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderReddotFreqInfo parseFrom(byte[] bArr) {
        return (FinderReddotFreqInfo) super.parseFrom(bArr);
    }
}
