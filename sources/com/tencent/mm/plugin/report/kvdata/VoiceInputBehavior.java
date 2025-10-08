package com.tencent.mm.plugin.report.kvdata;

import com.tencent.mm.protobuf.f;
import ll5.a;

/* loaded from: classes13.dex */
public class VoiceInputBehavior extends f {
    public int cancel;
    public int chooseArea;
    public int chooseCantonese;
    public int clear;
    public int click;
    public int fail;
    public int fullScreenVoiceLongClick;
    public long fullScreenVoiceLongClickTime;
    public long initChoose;
    public int longClick;
    public long longClickTime;
    public int send;
    public int setDefaultLanguage;
    public int setSwitchCantonese;
    public int setlanguage;
    public int showInit;
    public int smileIconClick;
    public int textChangeCount;
    public int textChangeReturn;
    public long textChangeTime;
    public int textClick;
    public int voiceIconClick;
    public long voiceInputTime;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof VoiceInputBehavior)) {
            return false;
        }
        VoiceInputBehavior voiceInputBehavior = (VoiceInputBehavior) fVar;
        return oy0.f.a(Integer.valueOf(this.cancel), Integer.valueOf(voiceInputBehavior.cancel)) && oy0.f.a(Integer.valueOf(this.send), Integer.valueOf(voiceInputBehavior.send)) && oy0.f.a(Integer.valueOf(this.click), Integer.valueOf(voiceInputBehavior.click)) && oy0.f.a(Integer.valueOf(this.longClick), Integer.valueOf(voiceInputBehavior.longClick)) && oy0.f.a(Long.valueOf(this.longClickTime), Long.valueOf(voiceInputBehavior.longClickTime)) && oy0.f.a(Integer.valueOf(this.textClick), Integer.valueOf(voiceInputBehavior.textClick)) && oy0.f.a(Integer.valueOf(this.textChangeCount), Integer.valueOf(voiceInputBehavior.textChangeCount)) && oy0.f.a(Long.valueOf(this.textChangeTime), Long.valueOf(voiceInputBehavior.textChangeTime)) && oy0.f.a(Integer.valueOf(this.textChangeReturn), Integer.valueOf(voiceInputBehavior.textChangeReturn)) && oy0.f.a(Long.valueOf(this.voiceInputTime), Long.valueOf(voiceInputBehavior.voiceInputTime)) && oy0.f.a(Integer.valueOf(this.fail), Integer.valueOf(voiceInputBehavior.fail)) && oy0.f.a(Integer.valueOf(this.clear), Integer.valueOf(voiceInputBehavior.clear)) && oy0.f.a(Integer.valueOf(this.smileIconClick), Integer.valueOf(voiceInputBehavior.smileIconClick)) && oy0.f.a(Integer.valueOf(this.voiceIconClick), Integer.valueOf(voiceInputBehavior.voiceIconClick)) && oy0.f.a(Integer.valueOf(this.fullScreenVoiceLongClick), Integer.valueOf(voiceInputBehavior.fullScreenVoiceLongClick)) && oy0.f.a(Long.valueOf(this.fullScreenVoiceLongClickTime), Long.valueOf(voiceInputBehavior.fullScreenVoiceLongClickTime)) && oy0.f.a(Integer.valueOf(this.showInit), Integer.valueOf(voiceInputBehavior.showInit)) && oy0.f.a(Long.valueOf(this.initChoose), Long.valueOf(voiceInputBehavior.initChoose)) && oy0.f.a(Integer.valueOf(this.chooseArea), Integer.valueOf(voiceInputBehavior.chooseArea)) && oy0.f.a(Integer.valueOf(this.chooseCantonese), Integer.valueOf(voiceInputBehavior.chooseCantonese)) && oy0.f.a(Integer.valueOf(this.setlanguage), Integer.valueOf(voiceInputBehavior.setlanguage)) && oy0.f.a(Integer.valueOf(this.setSwitchCantonese), Integer.valueOf(voiceInputBehavior.setSwitchCantonese)) && oy0.f.a(Integer.valueOf(this.setDefaultLanguage), Integer.valueOf(voiceInputBehavior.setDefaultLanguage));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.e(1, this.cancel);
            aVar.e(2, this.send);
            aVar.e(3, this.click);
            aVar.e(4, this.longClick);
            aVar.h(5, this.longClickTime);
            aVar.e(6, this.textClick);
            aVar.e(7, this.textChangeCount);
            aVar.h(8, this.textChangeTime);
            aVar.e(9, this.textChangeReturn);
            aVar.h(10, this.voiceInputTime);
            aVar.e(11, this.fail);
            aVar.e(12, this.clear);
            aVar.e(13, this.smileIconClick);
            aVar.e(14, this.voiceIconClick);
            aVar.e(15, this.fullScreenVoiceLongClick);
            aVar.h(16, this.fullScreenVoiceLongClickTime);
            aVar.e(17, this.showInit);
            aVar.h(18, this.initChoose);
            aVar.e(19, this.chooseArea);
            aVar.e(20, this.chooseCantonese);
            aVar.e(21, this.setlanguage);
            aVar.e(22, this.setSwitchCantonese);
            aVar.e(23, this.setDefaultLanguage);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.cancel) + 0 + gl5.a.e(2, this.send) + gl5.a.e(3, this.click) + gl5.a.e(4, this.longClick) + gl5.a.h(5, this.longClickTime) + gl5.a.e(6, this.textClick) + gl5.a.e(7, this.textChangeCount) + gl5.a.h(8, this.textChangeTime) + gl5.a.e(9, this.textChangeReturn) + gl5.a.h(10, this.voiceInputTime) + gl5.a.e(11, this.fail) + gl5.a.e(12, this.clear) + gl5.a.e(13, this.smileIconClick) + gl5.a.e(14, this.voiceIconClick) + gl5.a.e(15, this.fullScreenVoiceLongClick) + gl5.a.h(16, this.fullScreenVoiceLongClickTime) + gl5.a.e(17, this.showInit) + gl5.a.h(18, this.initChoose) + gl5.a.e(19, this.chooseArea) + gl5.a.e(20, this.chooseCantonese) + gl5.a.e(21, this.setlanguage) + gl5.a.e(22, this.setSwitchCantonese) + gl5.a.e(23, this.setDefaultLanguage);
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
        VoiceInputBehavior voiceInputBehavior = (VoiceInputBehavior) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                voiceInputBehavior.cancel = aVar3.g(iIntValue);
                return 0;
            case 2:
                voiceInputBehavior.send = aVar3.g(iIntValue);
                return 0;
            case 3:
                voiceInputBehavior.click = aVar3.g(iIntValue);
                return 0;
            case 4:
                voiceInputBehavior.longClick = aVar3.g(iIntValue);
                return 0;
            case 5:
                voiceInputBehavior.longClickTime = aVar3.i(iIntValue);
                return 0;
            case 6:
                voiceInputBehavior.textClick = aVar3.g(iIntValue);
                return 0;
            case 7:
                voiceInputBehavior.textChangeCount = aVar3.g(iIntValue);
                return 0;
            case 8:
                voiceInputBehavior.textChangeTime = aVar3.i(iIntValue);
                return 0;
            case 9:
                voiceInputBehavior.textChangeReturn = aVar3.g(iIntValue);
                return 0;
            case 10:
                voiceInputBehavior.voiceInputTime = aVar3.i(iIntValue);
                return 0;
            case 11:
                voiceInputBehavior.fail = aVar3.g(iIntValue);
                return 0;
            case 12:
                voiceInputBehavior.clear = aVar3.g(iIntValue);
                return 0;
            case 13:
                voiceInputBehavior.smileIconClick = aVar3.g(iIntValue);
                return 0;
            case 14:
                voiceInputBehavior.voiceIconClick = aVar3.g(iIntValue);
                return 0;
            case 15:
                voiceInputBehavior.fullScreenVoiceLongClick = aVar3.g(iIntValue);
                return 0;
            case 16:
                voiceInputBehavior.fullScreenVoiceLongClickTime = aVar3.i(iIntValue);
                return 0;
            case 17:
                voiceInputBehavior.showInit = aVar3.g(iIntValue);
                return 0;
            case 18:
                voiceInputBehavior.initChoose = aVar3.i(iIntValue);
                return 0;
            case 19:
                voiceInputBehavior.chooseArea = aVar3.g(iIntValue);
                return 0;
            case 20:
                voiceInputBehavior.chooseCantonese = aVar3.g(iIntValue);
                return 0;
            case 21:
                voiceInputBehavior.setlanguage = aVar3.g(iIntValue);
                return 0;
            case 22:
                voiceInputBehavior.setSwitchCantonese = aVar3.g(iIntValue);
                return 0;
            case 23:
                voiceInputBehavior.setDefaultLanguage = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
