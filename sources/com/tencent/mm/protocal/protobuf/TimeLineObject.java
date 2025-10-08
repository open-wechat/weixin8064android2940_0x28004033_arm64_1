package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.bx3;
import wq4.d8;
import wq4.ev6;
import wq4.ey2;
import wq4.i24;
import wq4.ky5;
import wq4.q1;
import wq4.r50;
import wq4.t26;
import wq4.ux6;

/* loaded from: classes4.dex */
public class TimeLineObject extends f {

    /* renamed from: d */
    public static final /* synthetic */ int f181720d = 0;
    public d8 AppInfo;
    public String ContentDesc;
    public r50 ContentObj;
    public int CreateTime;
    public String Id;
    public i24 Location;
    public int Privated;
    public String UserName;
    public q1 actionInfo;
    public String canvasInfo;
    public int contentDescScene;
    public int contentDescShowType;
    public int contentattr;
    public ey2 gameShareCardObject;
    public boolean isExcerpt;
    public bx3 liteappInfo;
    public int publicBrandContactType;
    public String publicUserName;
    public int showFlag;
    public int sightFolded;
    public String snsExcerptUrl;
    public String sourceNickName;
    public String sourceUserName;
    public String statExtStr;
    public String statisticsData;
    public t26 streamvideo;
    public ky5 videoTemplate;
    public ev6 weappInfo;
    public ux6 webSearchInfo;

    public static final TimeLineObject create() {
        return new TimeLineObject();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof TimeLineObject)) {
            return false;
        }
        TimeLineObject timeLineObject = (TimeLineObject) fVar;
        return oy0.f.a(this.Id, timeLineObject.Id) && oy0.f.a(this.UserName, timeLineObject.UserName) && oy0.f.a(Integer.valueOf(this.Privated), Integer.valueOf(timeLineObject.Privated)) && oy0.f.a(Integer.valueOf(this.CreateTime), Integer.valueOf(timeLineObject.CreateTime)) && oy0.f.a(this.ContentDesc, timeLineObject.ContentDesc) && oy0.f.a(this.Location, timeLineObject.Location) && oy0.f.a(this.AppInfo, timeLineObject.AppInfo) && oy0.f.a(this.ContentObj, timeLineObject.ContentObj) && oy0.f.a(this.sourceUserName, timeLineObject.sourceUserName) && oy0.f.a(this.sourceNickName, timeLineObject.sourceNickName) && oy0.f.a(this.publicUserName, timeLineObject.publicUserName) && oy0.f.a(Integer.valueOf(this.contentDescShowType), Integer.valueOf(timeLineObject.contentDescShowType)) && oy0.f.a(Integer.valueOf(this.contentDescScene), Integer.valueOf(timeLineObject.contentDescScene)) && oy0.f.a(this.statisticsData, timeLineObject.statisticsData) && oy0.f.a(this.actionInfo, timeLineObject.actionInfo) && oy0.f.a(Integer.valueOf(this.contentattr), Integer.valueOf(timeLineObject.contentattr)) && oy0.f.a(this.streamvideo, timeLineObject.streamvideo) && oy0.f.a(this.statExtStr, timeLineObject.statExtStr) && oy0.f.a(this.canvasInfo, timeLineObject.canvasInfo) && oy0.f.a(this.weappInfo, timeLineObject.weappInfo) && oy0.f.a(Integer.valueOf(this.sightFolded), Integer.valueOf(timeLineObject.sightFolded)) && oy0.f.a(this.webSearchInfo, timeLineObject.webSearchInfo) && oy0.f.a(Integer.valueOf(this.showFlag), Integer.valueOf(timeLineObject.showFlag)) && oy0.f.a(this.liteappInfo, timeLineObject.liteappInfo) && oy0.f.a(this.videoTemplate, timeLineObject.videoTemplate) && oy0.f.a(this.snsExcerptUrl, timeLineObject.snsExcerptUrl) && oy0.f.a(Boolean.valueOf(this.isExcerpt), Boolean.valueOf(timeLineObject.isExcerpt)) && oy0.f.a(this.gameShareCardObject, timeLineObject.gameShareCardObject) && oy0.f.a(Integer.valueOf(this.publicBrandContactType), Integer.valueOf(timeLineObject.publicBrandContactType));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            String str = this.Id;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.UserName;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.Privated);
            aVar.e(4, this.CreateTime);
            String str3 = this.ContentDesc;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            i24 i24Var = this.Location;
            if (i24Var != null) {
                aVar.i(6, i24Var.computeSize());
                this.Location.writeFields(aVar);
            }
            d8 d8Var = this.AppInfo;
            if (d8Var != null) {
                aVar.i(7, d8Var.computeSize());
                this.AppInfo.writeFields(aVar);
            }
            r50 r50Var = this.ContentObj;
            if (r50Var != null) {
                aVar.i(8, r50Var.computeSize());
                this.ContentObj.writeFields(aVar);
            }
            String str4 = this.sourceUserName;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            String str5 = this.sourceNickName;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.publicUserName;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.e(12, this.contentDescShowType);
            aVar.e(13, this.contentDescScene);
            String str7 = this.statisticsData;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            q1 q1Var = this.actionInfo;
            if (q1Var != null) {
                aVar.i(15, q1Var.computeSize());
                this.actionInfo.writeFields(aVar);
            }
            aVar.e(16, this.contentattr);
            t26 t26Var = this.streamvideo;
            if (t26Var != null) {
                aVar.i(17, t26Var.computeSize());
                this.streamvideo.writeFields(aVar);
            }
            String str8 = this.statExtStr;
            if (str8 != null) {
                aVar.j(18, str8);
            }
            String str9 = this.canvasInfo;
            if (str9 != null) {
                aVar.j(19, str9);
            }
            ev6 ev6Var = this.weappInfo;
            if (ev6Var != null) {
                aVar.i(20, ev6Var.computeSize());
                this.weappInfo.writeFields(aVar);
            }
            aVar.e(21, this.sightFolded);
            ux6 ux6Var = this.webSearchInfo;
            if (ux6Var != null) {
                aVar.i(22, ux6Var.computeSize());
                this.webSearchInfo.writeFields(aVar);
            }
            aVar.e(23, this.showFlag);
            bx3 bx3Var = this.liteappInfo;
            if (bx3Var != null) {
                aVar.i(24, bx3Var.computeSize());
                this.liteappInfo.writeFields(aVar);
            }
            ky5 ky5Var = this.videoTemplate;
            if (ky5Var != null) {
                aVar.i(25, ky5Var.computeSize());
                this.videoTemplate.writeFields(aVar);
            }
            String str10 = this.snsExcerptUrl;
            if (str10 != null) {
                aVar.j(26, str10);
            }
            aVar.a(27, this.isExcerpt);
            ey2 ey2Var = this.gameShareCardObject;
            if (ey2Var != null) {
                aVar.i(28, ey2Var.computeSize());
                this.gameShareCardObject.writeFields(aVar);
            }
            aVar.e(29, this.publicBrandContactType);
            return 0;
        }
        if (i16 == 1) {
            String str11 = this.Id;
            int iJ = str11 != null ? gl5.a.j(1, str11) + 0 : 0;
            String str12 = this.UserName;
            if (str12 != null) {
                iJ += gl5.a.j(2, str12);
            }
            int iE = iJ + gl5.a.e(3, this.Privated) + gl5.a.e(4, this.CreateTime);
            String str13 = this.ContentDesc;
            if (str13 != null) {
                iE += gl5.a.j(5, str13);
            }
            i24 i24Var2 = this.Location;
            if (i24Var2 != null) {
                iE += gl5.a.i(6, i24Var2.computeSize());
            }
            d8 d8Var2 = this.AppInfo;
            if (d8Var2 != null) {
                iE += gl5.a.i(7, d8Var2.computeSize());
            }
            r50 r50Var2 = this.ContentObj;
            if (r50Var2 != null) {
                iE += gl5.a.i(8, r50Var2.computeSize());
            }
            String str14 = this.sourceUserName;
            if (str14 != null) {
                iE += gl5.a.j(9, str14);
            }
            String str15 = this.sourceNickName;
            if (str15 != null) {
                iE += gl5.a.j(10, str15);
            }
            String str16 = this.publicUserName;
            if (str16 != null) {
                iE += gl5.a.j(11, str16);
            }
            int iE2 = iE + gl5.a.e(12, this.contentDescShowType) + gl5.a.e(13, this.contentDescScene);
            String str17 = this.statisticsData;
            if (str17 != null) {
                iE2 += gl5.a.j(14, str17);
            }
            q1 q1Var2 = this.actionInfo;
            if (q1Var2 != null) {
                iE2 += gl5.a.i(15, q1Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(16, this.contentattr);
            t26 t26Var2 = this.streamvideo;
            if (t26Var2 != null) {
                iE3 += gl5.a.i(17, t26Var2.computeSize());
            }
            String str18 = this.statExtStr;
            if (str18 != null) {
                iE3 += gl5.a.j(18, str18);
            }
            String str19 = this.canvasInfo;
            if (str19 != null) {
                iE3 += gl5.a.j(19, str19);
            }
            ev6 ev6Var2 = this.weappInfo;
            if (ev6Var2 != null) {
                iE3 += gl5.a.i(20, ev6Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(21, this.sightFolded);
            ux6 ux6Var2 = this.webSearchInfo;
            if (ux6Var2 != null) {
                iE4 += gl5.a.i(22, ux6Var2.computeSize());
            }
            int iE5 = iE4 + gl5.a.e(23, this.showFlag);
            bx3 bx3Var2 = this.liteappInfo;
            if (bx3Var2 != null) {
                iE5 += gl5.a.i(24, bx3Var2.computeSize());
            }
            ky5 ky5Var2 = this.videoTemplate;
            if (ky5Var2 != null) {
                iE5 += gl5.a.i(25, ky5Var2.computeSize());
            }
            String str20 = this.snsExcerptUrl;
            if (str20 != null) {
                iE5 += gl5.a.j(26, str20);
            }
            int iA = iE5 + gl5.a.a(27, this.isExcerpt);
            ey2 ey2Var2 = this.gameShareCardObject;
            if (ey2Var2 != null) {
                iA += gl5.a.i(28, ey2Var2.computeSize());
            }
            return iA + gl5.a.e(29, this.publicBrandContactType);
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
        TimeLineObject timeLineObject = (TimeLineObject) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                timeLineObject.Id = aVar3.k(iIntValue);
                return 0;
            case 2:
                timeLineObject.UserName = aVar3.k(iIntValue);
                return 0;
            case 3:
                timeLineObject.Privated = aVar3.g(iIntValue);
                return 0;
            case 4:
                timeLineObject.CreateTime = aVar3.g(iIntValue);
                return 0;
            case 5:
                timeLineObject.ContentDesc = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    i24 i24Var3 = new i24();
                    if (bArr != null && bArr.length > 0) {
                        i24Var3.parseFrom(bArr);
                    }
                    timeLineObject.Location = i24Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    d8 d8Var3 = new d8();
                    if (bArr2 != null && bArr2.length > 0) {
                        d8Var3.parseFrom(bArr2);
                    }
                    timeLineObject.AppInfo = d8Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    r50 r50Var3 = new r50();
                    if (bArr3 != null && bArr3.length > 0) {
                        r50Var3.parseFrom(bArr3);
                    }
                    timeLineObject.ContentObj = r50Var3;
                }
                return 0;
            case 9:
                timeLineObject.sourceUserName = aVar3.k(iIntValue);
                return 0;
            case 10:
                timeLineObject.sourceNickName = aVar3.k(iIntValue);
                return 0;
            case 11:
                timeLineObject.publicUserName = aVar3.k(iIntValue);
                return 0;
            case 12:
                timeLineObject.contentDescShowType = aVar3.g(iIntValue);
                return 0;
            case 13:
                timeLineObject.contentDescScene = aVar3.g(iIntValue);
                return 0;
            case 14:
                timeLineObject.statisticsData = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    q1 q1Var3 = new q1();
                    if (bArr4 != null && bArr4.length > 0) {
                        q1Var3.parseFrom(bArr4);
                    }
                    timeLineObject.actionInfo = q1Var3;
                }
                return 0;
            case 16:
                timeLineObject.contentattr = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    t26 t26Var3 = new t26();
                    if (bArr5 != null && bArr5.length > 0) {
                        t26Var3.parseFrom(bArr5);
                    }
                    timeLineObject.streamvideo = t26Var3;
                }
                return 0;
            case 18:
                timeLineObject.statExtStr = aVar3.k(iIntValue);
                return 0;
            case 19:
                timeLineObject.canvasInfo = aVar3.k(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    ev6 ev6Var3 = new ev6();
                    if (bArr6 != null && bArr6.length > 0) {
                        ev6Var3.parseFrom(bArr6);
                    }
                    timeLineObject.weappInfo = ev6Var3;
                }
                return 0;
            case 21:
                timeLineObject.sightFolded = aVar3.g(iIntValue);
                return 0;
            case 22:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    ux6 ux6Var3 = new ux6();
                    if (bArr7 != null && bArr7.length > 0) {
                        ux6Var3.parseFrom(bArr7);
                    }
                    timeLineObject.webSearchInfo = ux6Var3;
                }
                return 0;
            case 23:
                timeLineObject.showFlag = aVar3.g(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i36);
                    bx3 bx3Var3 = new bx3();
                    if (bArr8 != null && bArr8.length > 0) {
                        bx3Var3.parseFrom(bArr8);
                    }
                    timeLineObject.liteappInfo = bx3Var3;
                }
                return 0;
            case 25:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i37);
                    ky5 ky5Var3 = new ky5();
                    if (bArr9 != null && bArr9.length > 0) {
                        ky5Var3.parseFrom(bArr9);
                    }
                    timeLineObject.videoTemplate = ky5Var3;
                }
                return 0;
            case 26:
                timeLineObject.snsExcerptUrl = aVar3.k(iIntValue);
                return 0;
            case 27:
                timeLineObject.isExcerpt = aVar3.c(iIntValue);
                return 0;
            case 28:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i38);
                    ey2 ey2Var3 = new ey2();
                    if (bArr10 != null && bArr10.length > 0) {
                        ey2Var3.parseFrom(bArr10);
                    }
                    timeLineObject.gameShareCardObject = ey2Var3;
                }
                return 0;
            case 29:
                timeLineObject.publicBrandContactType = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    public TimeLineObject setActionInfo(q1 q1Var) {
        this.actionInfo = q1Var;
        return this;
    }

    public TimeLineObject setAppInfo(d8 d8Var) {
        this.AppInfo = d8Var;
        return this;
    }

    public TimeLineObject setCanvasInfo(String str) {
        this.canvasInfo = str;
        return this;
    }

    public TimeLineObject setContentDesc(String str) {
        this.ContentDesc = str;
        return this;
    }

    public TimeLineObject setContentDescScene(int i16) {
        this.contentDescScene = i16;
        return this;
    }

    public TimeLineObject setContentDescShowType(int i16) {
        this.contentDescShowType = i16;
        return this;
    }

    public TimeLineObject setContentObj(r50 r50Var) {
        this.ContentObj = r50Var;
        return this;
    }

    public TimeLineObject setContentattr(int i16) {
        this.contentattr = i16;
        return this;
    }

    public TimeLineObject setCreateTime(int i16) {
        this.CreateTime = i16;
        return this;
    }

    public TimeLineObject setGameShareCardObject(ey2 ey2Var) {
        this.gameShareCardObject = ey2Var;
        return this;
    }

    public TimeLineObject setId(String str) {
        this.Id = str;
        return this;
    }

    public TimeLineObject setIsExcerpt(boolean z16) {
        this.isExcerpt = z16;
        return this;
    }

    public TimeLineObject setLiteappInfo(bx3 bx3Var) {
        this.liteappInfo = bx3Var;
        return this;
    }

    public TimeLineObject setLocation(i24 i24Var) {
        this.Location = i24Var;
        return this;
    }

    public TimeLineObject setPrivated(int i16) {
        this.Privated = i16;
        return this;
    }

    public TimeLineObject setPublicBrandContactType(int i16) {
        this.publicBrandContactType = i16;
        return this;
    }

    public TimeLineObject setPublicUserName(String str) {
        this.publicUserName = str;
        return this;
    }

    public TimeLineObject setShowFlag(int i16) {
        this.showFlag = i16;
        return this;
    }

    public TimeLineObject setSightFolded(int i16) {
        this.sightFolded = i16;
        return this;
    }

    public TimeLineObject setSnsExcerptUrl(String str) {
        this.snsExcerptUrl = str;
        return this;
    }

    public TimeLineObject setSourceNickName(String str) {
        this.sourceNickName = str;
        return this;
    }

    public TimeLineObject setSourceUserName(String str) {
        this.sourceUserName = str;
        return this;
    }

    public TimeLineObject setStatExtStr(String str) {
        this.statExtStr = str;
        return this;
    }

    public TimeLineObject setStatisticsData(String str) {
        this.statisticsData = str;
        return this;
    }

    public TimeLineObject setStreamvideo(t26 t26Var) {
        this.streamvideo = t26Var;
        return this;
    }

    public TimeLineObject setUserName(String str) {
        this.UserName = str;
        return this;
    }

    public TimeLineObject setVideoTemplate(ky5 ky5Var) {
        this.videoTemplate = ky5Var;
        return this;
    }

    public TimeLineObject setWeappInfo(ev6 ev6Var) {
        this.weappInfo = ev6Var;
        return this;
    }

    public TimeLineObject setWebSearchInfo(ux6 ux6Var) {
        this.webSearchInfo = ux6Var;
        return this;
    }
}
