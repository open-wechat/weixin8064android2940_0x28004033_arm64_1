package com.tencent.wechat.aff.newlife;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes8.dex */
public class FinderOriginalInfo extends f {
    private static final FinderOriginalInfo DEFAULT_INSTANCE = new FinderOriginalInfo();
    public int rest_repost_count = 0;
    public int rest_apply_original_count = 0;
    public int rest_punish_day = 0;
    public int punish_year_flag = 0;
    public int post_need_check_flag = 0;

    public static FinderOriginalInfo create() {
        return new FinderOriginalInfo();
    }

    public static FinderOriginalInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static FinderOriginalInfo newBuilder() {
        return new FinderOriginalInfo();
    }

    public FinderOriginalInfo build() {
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof FinderOriginalInfo)) {
            return false;
        }
        FinderOriginalInfo finderOriginalInfo = (FinderOriginalInfo) fVar;
        return oy0.f.a(Integer.valueOf(this.rest_repost_count), Integer.valueOf(finderOriginalInfo.rest_repost_count)) && oy0.f.a(Integer.valueOf(this.rest_apply_original_count), Integer.valueOf(finderOriginalInfo.rest_apply_original_count)) && oy0.f.a(Integer.valueOf(this.rest_punish_day), Integer.valueOf(finderOriginalInfo.rest_punish_day)) && oy0.f.a(Integer.valueOf(this.punish_year_flag), Integer.valueOf(finderOriginalInfo.punish_year_flag)) && oy0.f.a(Integer.valueOf(this.post_need_check_flag), Integer.valueOf(finderOriginalInfo.post_need_check_flag));
    }

    public int getPostNeedCheckFlag() {
        return this.post_need_check_flag;
    }

    public int getPost_need_check_flag() {
        return this.post_need_check_flag;
    }

    public int getPunishYearFlag() {
        return this.punish_year_flag;
    }

    public int getPunish_year_flag() {
        return this.punish_year_flag;
    }

    public int getRestApplyOriginalCount() {
        return this.rest_apply_original_count;
    }

    public int getRestPunishDay() {
        return this.rest_punish_day;
    }

    public int getRestRepostCount() {
        return this.rest_repost_count;
    }

    public int getRest_apply_original_count() {
        return this.rest_apply_original_count;
    }

    public int getRest_punish_day() {
        return this.rest_punish_day;
    }

    public int getRest_repost_count() {
        return this.rest_repost_count;
    }

    public FinderOriginalInfo mergeFrom(f fVar) {
        parseFrom(fVar.getData());
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public f newInstance() {
        return new FinderOriginalInfo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.rest_repost_count);
            aVar.e(2, this.rest_apply_original_count);
            aVar.e(3, this.rest_punish_day);
            aVar.e(4, this.punish_year_flag);
            aVar.e(5, this.post_need_check_flag);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.rest_repost_count) + 0 + gl5.a.e(2, this.rest_apply_original_count) + gl5.a.e(3, this.rest_punish_day) + gl5.a.e(4, this.punish_year_flag) + gl5.a.e(5, this.post_need_check_flag);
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
            this.rest_repost_count = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.rest_apply_original_count = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.rest_punish_day = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.punish_year_flag = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.post_need_check_flag = aVar3.g(iIntValue);
        return 0;
    }

    public FinderOriginalInfo setPostNeedCheckFlag(int i16) {
        this.post_need_check_flag = i16;
        return this;
    }

    public FinderOriginalInfo setPost_need_check_flag(int i16) {
        this.post_need_check_flag = i16;
        return this;
    }

    public FinderOriginalInfo setPunishYearFlag(int i16) {
        this.punish_year_flag = i16;
        return this;
    }

    public FinderOriginalInfo setPunish_year_flag(int i16) {
        this.punish_year_flag = i16;
        return this;
    }

    public FinderOriginalInfo setRestApplyOriginalCount(int i16) {
        this.rest_apply_original_count = i16;
        return this;
    }

    public FinderOriginalInfo setRestPunishDay(int i16) {
        this.rest_punish_day = i16;
        return this;
    }

    public FinderOriginalInfo setRestRepostCount(int i16) {
        this.rest_repost_count = i16;
        return this;
    }

    public FinderOriginalInfo setRest_apply_original_count(int i16) {
        this.rest_apply_original_count = i16;
        return this;
    }

    public FinderOriginalInfo setRest_punish_day(int i16) {
        this.rest_punish_day = i16;
        return this;
    }

    public FinderOriginalInfo setRest_repost_count(int i16) {
        this.rest_repost_count = i16;
        return this;
    }

    public FinderOriginalInfo mergeFrom(byte[] bArr) {
        parseFrom(bArr);
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public FinderOriginalInfo parseFrom(byte[] bArr) {
        return (FinderOriginalInfo) super.parseFrom(bArr);
    }
}
