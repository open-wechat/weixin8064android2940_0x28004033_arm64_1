package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.dz4;
import wq4.gw5;
import wq4.hx5;
import wq4.mv5;
import wq4.nh5;
import wq4.oh5;
import wq4.yu5;

/* loaded from: classes4.dex */
public class SnsObject extends f {

    /* renamed from: d */
    public static final /* synthetic */ int f181719d = 0;
    public int BlackContactTagIdListCount;
    public int BlackListCount;
    public int CommentCount;
    public int CommentUserListCount;
    public int CreateTime;
    public int DeleteFlag;
    public int ExtFlag;
    public int FlowerFlag;
    public int FlowerUserListCount;
    public int GroupContactTagIdListCount;
    public int GroupCount;
    public int GroupUserCount;
    public int GuideFinder;
    public int GuideQW;
    public int GuideTop;
    public long Id;
    public int InTopList;
    public int IsNotRichText;
    public int LikeCount;
    public int LikeFlag;
    public int LikeUserListCount;
    public int NewWithTaListCount;
    public String Nickname;
    public int NoChange;
    public nh5 ObjectDesc;
    public nh5 ObjectOperations;
    public int ObjectType;
    public dz4 PreDownloadInfo;
    public long ReferId;
    public String ReferUsername;
    public hx5 SnsRedEnvelops;
    public String Username;
    public yu5 WeAppInfo;
    public int WeiShangFeedType;
    public int WeiShangSellerType;
    public int WeiShangVideoSourceType;
    public int WithChatroomListCount;
    public int WithTaHasOther;
    public int WithTaListCount;
    public int WithUserCount;
    public int WithUserListCount;
    public LinkedList<mv5> LikeUserList = new LinkedList<>();
    public LinkedList<mv5> CommentUserList = new LinkedList<>();
    public LinkedList<mv5> WithUserList = new LinkedList<>();
    public LinkedList<gw5> GroupList = new LinkedList<>();
    public LinkedList<oh5> BlackList = new LinkedList<>();
    public LinkedList<oh5> GroupUser = new LinkedList<>();
    public LinkedList<oh5> WithTaList = new LinkedList<>();
    public LinkedList<mv5> FlowerUserList = new LinkedList<>();
    public LinkedList<mv5> NewWithTaList = new LinkedList<>();
    public LinkedList<Integer> BlackContactTagIdList = new LinkedList<>();
    public LinkedList<Integer> GroupContactTagIdList = new LinkedList<>();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof SnsObject)) {
            return false;
        }
        SnsObject snsObject = (SnsObject) fVar;
        return oy0.f.a(Long.valueOf(this.Id), Long.valueOf(snsObject.Id)) && oy0.f.a(this.Username, snsObject.Username) && oy0.f.a(this.Nickname, snsObject.Nickname) && oy0.f.a(Integer.valueOf(this.CreateTime), Integer.valueOf(snsObject.CreateTime)) && oy0.f.a(this.ObjectDesc, snsObject.ObjectDesc) && oy0.f.a(Integer.valueOf(this.LikeFlag), Integer.valueOf(snsObject.LikeFlag)) && oy0.f.a(Integer.valueOf(this.LikeCount), Integer.valueOf(snsObject.LikeCount)) && oy0.f.a(Integer.valueOf(this.LikeUserListCount), Integer.valueOf(snsObject.LikeUserListCount)) && oy0.f.a(this.LikeUserList, snsObject.LikeUserList) && oy0.f.a(Integer.valueOf(this.CommentCount), Integer.valueOf(snsObject.CommentCount)) && oy0.f.a(Integer.valueOf(this.CommentUserListCount), Integer.valueOf(snsObject.CommentUserListCount)) && oy0.f.a(this.CommentUserList, snsObject.CommentUserList) && oy0.f.a(Integer.valueOf(this.WithUserCount), Integer.valueOf(snsObject.WithUserCount)) && oy0.f.a(Integer.valueOf(this.WithUserListCount), Integer.valueOf(snsObject.WithUserListCount)) && oy0.f.a(this.WithUserList, snsObject.WithUserList) && oy0.f.a(Integer.valueOf(this.ExtFlag), Integer.valueOf(snsObject.ExtFlag)) && oy0.f.a(Integer.valueOf(this.NoChange), Integer.valueOf(snsObject.NoChange)) && oy0.f.a(Integer.valueOf(this.GroupCount), Integer.valueOf(snsObject.GroupCount)) && oy0.f.a(this.GroupList, snsObject.GroupList) && oy0.f.a(Integer.valueOf(this.IsNotRichText), Integer.valueOf(snsObject.IsNotRichText)) && oy0.f.a(this.ReferUsername, snsObject.ReferUsername) && oy0.f.a(Long.valueOf(this.ReferId), Long.valueOf(snsObject.ReferId)) && oy0.f.a(Integer.valueOf(this.BlackListCount), Integer.valueOf(snsObject.BlackListCount)) && oy0.f.a(this.BlackList, snsObject.BlackList) && oy0.f.a(Integer.valueOf(this.DeleteFlag), Integer.valueOf(snsObject.DeleteFlag)) && oy0.f.a(Integer.valueOf(this.GroupUserCount), Integer.valueOf(snsObject.GroupUserCount)) && oy0.f.a(this.GroupUser, snsObject.GroupUser) && oy0.f.a(this.ObjectOperations, snsObject.ObjectOperations) && oy0.f.a(this.SnsRedEnvelops, snsObject.SnsRedEnvelops) && oy0.f.a(this.PreDownloadInfo, snsObject.PreDownloadInfo) && oy0.f.a(this.WeAppInfo, snsObject.WeAppInfo) && oy0.f.a(Integer.valueOf(this.WithChatroomListCount), Integer.valueOf(snsObject.WithChatroomListCount)) && oy0.f.a(Integer.valueOf(this.WithTaListCount), Integer.valueOf(snsObject.WithTaListCount)) && oy0.f.a(this.WithTaList, snsObject.WithTaList) && oy0.f.a(Integer.valueOf(this.WithTaHasOther), Integer.valueOf(snsObject.WithTaHasOther)) && oy0.f.a(Integer.valueOf(this.FlowerUserListCount), Integer.valueOf(snsObject.FlowerUserListCount)) && oy0.f.a(this.FlowerUserList, snsObject.FlowerUserList) && oy0.f.a(Integer.valueOf(this.FlowerFlag), Integer.valueOf(snsObject.FlowerFlag)) && oy0.f.a(this.NewWithTaList, snsObject.NewWithTaList) && oy0.f.a(Integer.valueOf(this.NewWithTaListCount), Integer.valueOf(snsObject.NewWithTaListCount)) && oy0.f.a(Integer.valueOf(this.BlackContactTagIdListCount), Integer.valueOf(snsObject.BlackContactTagIdListCount)) && oy0.f.a(this.BlackContactTagIdList, snsObject.BlackContactTagIdList) && oy0.f.a(Integer.valueOf(this.GroupContactTagIdListCount), Integer.valueOf(snsObject.GroupContactTagIdListCount)) && oy0.f.a(this.GroupContactTagIdList, snsObject.GroupContactTagIdList) && oy0.f.a(Integer.valueOf(this.WeiShangSellerType), Integer.valueOf(snsObject.WeiShangSellerType)) && oy0.f.a(Integer.valueOf(this.WeiShangFeedType), Integer.valueOf(snsObject.WeiShangFeedType)) && oy0.f.a(Integer.valueOf(this.WeiShangVideoSourceType), Integer.valueOf(snsObject.WeiShangVideoSourceType)) && oy0.f.a(Integer.valueOf(this.ObjectType), Integer.valueOf(snsObject.ObjectType)) && oy0.f.a(Integer.valueOf(this.GuideFinder), Integer.valueOf(snsObject.GuideFinder)) && oy0.f.a(Integer.valueOf(this.GuideTop), Integer.valueOf(snsObject.GuideTop)) && oy0.f.a(Integer.valueOf(this.InTopList), Integer.valueOf(snsObject.InTopList)) && oy0.f.a(Integer.valueOf(this.GuideQW), Integer.valueOf(snsObject.GuideQW));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            aVar.h(1, this.Id);
            String str = this.Username;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.Nickname;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.CreateTime);
            nh5 nh5Var = this.ObjectDesc;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.ObjectDesc.writeFields(aVar);
            }
            aVar.e(6, this.LikeFlag);
            aVar.e(7, this.LikeCount);
            aVar.e(8, this.LikeUserListCount);
            aVar.g(9, 8, this.LikeUserList);
            aVar.e(10, this.CommentCount);
            aVar.e(11, this.CommentUserListCount);
            aVar.g(12, 8, this.CommentUserList);
            aVar.e(13, this.WithUserCount);
            aVar.e(14, this.WithUserListCount);
            aVar.g(15, 8, this.WithUserList);
            aVar.e(16, this.ExtFlag);
            aVar.e(17, this.NoChange);
            aVar.e(18, this.GroupCount);
            aVar.g(19, 8, this.GroupList);
            aVar.e(20, this.IsNotRichText);
            String str3 = this.ReferUsername;
            if (str3 != null) {
                aVar.j(21, str3);
            }
            aVar.h(22, this.ReferId);
            aVar.e(23, this.BlackListCount);
            aVar.g(24, 8, this.BlackList);
            aVar.e(25, this.DeleteFlag);
            aVar.e(26, this.GroupUserCount);
            aVar.g(27, 8, this.GroupUser);
            nh5 nh5Var2 = this.ObjectOperations;
            if (nh5Var2 != null) {
                aVar.i(28, nh5Var2.computeSize());
                this.ObjectOperations.writeFields(aVar);
            }
            hx5 hx5Var = this.SnsRedEnvelops;
            if (hx5Var != null) {
                aVar.i(29, hx5Var.computeSize());
                this.SnsRedEnvelops.writeFields(aVar);
            }
            dz4 dz4Var = this.PreDownloadInfo;
            if (dz4Var != null) {
                aVar.i(30, dz4Var.computeSize());
                this.PreDownloadInfo.writeFields(aVar);
            }
            yu5 yu5Var = this.WeAppInfo;
            if (yu5Var != null) {
                aVar.i(31, yu5Var.computeSize());
                this.WeAppInfo.writeFields(aVar);
            }
            aVar.e(32, this.WithChatroomListCount);
            aVar.e(34, this.WithTaListCount);
            aVar.g(35, 8, this.WithTaList);
            aVar.e(36, this.WithTaHasOther);
            aVar.e(37, this.FlowerUserListCount);
            aVar.g(38, 8, this.FlowerUserList);
            aVar.e(39, this.FlowerFlag);
            aVar.g(40, 8, this.NewWithTaList);
            aVar.e(41, this.NewWithTaListCount);
            aVar.e(42, this.BlackContactTagIdListCount);
            aVar.k(43, 2, this.BlackContactTagIdList);
            aVar.e(44, this.GroupContactTagIdListCount);
            aVar.k(45, 2, this.GroupContactTagIdList);
            aVar.e(46, this.WeiShangSellerType);
            aVar.e(47, this.WeiShangFeedType);
            aVar.e(48, this.WeiShangVideoSourceType);
            aVar.e(49, this.ObjectType);
            aVar.e(50, this.GuideFinder);
            aVar.e(51, this.GuideTop);
            aVar.e(52, this.InTopList);
            aVar.e(53, this.GuideQW);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.Id) + 0;
            String str4 = this.Username;
            if (str4 != null) {
                iH += gl5.a.j(2, str4);
            }
            String str5 = this.Nickname;
            if (str5 != null) {
                iH += gl5.a.j(3, str5);
            }
            int iE = iH + gl5.a.e(4, this.CreateTime);
            nh5 nh5Var3 = this.ObjectDesc;
            if (nh5Var3 != null) {
                iE += gl5.a.i(5, nh5Var3.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.LikeFlag) + gl5.a.e(7, this.LikeCount) + gl5.a.e(8, this.LikeUserListCount) + gl5.a.g(9, 8, this.LikeUserList) + gl5.a.e(10, this.CommentCount) + gl5.a.e(11, this.CommentUserListCount) + gl5.a.g(12, 8, this.CommentUserList) + gl5.a.e(13, this.WithUserCount) + gl5.a.e(14, this.WithUserListCount) + gl5.a.g(15, 8, this.WithUserList) + gl5.a.e(16, this.ExtFlag) + gl5.a.e(17, this.NoChange) + gl5.a.e(18, this.GroupCount) + gl5.a.g(19, 8, this.GroupList) + gl5.a.e(20, this.IsNotRichText);
            String str6 = this.ReferUsername;
            if (str6 != null) {
                iE2 += gl5.a.j(21, str6);
            }
            int iH2 = iE2 + gl5.a.h(22, this.ReferId) + gl5.a.e(23, this.BlackListCount) + gl5.a.g(24, 8, this.BlackList) + gl5.a.e(25, this.DeleteFlag) + gl5.a.e(26, this.GroupUserCount) + gl5.a.g(27, 8, this.GroupUser);
            nh5 nh5Var4 = this.ObjectOperations;
            if (nh5Var4 != null) {
                iH2 += gl5.a.i(28, nh5Var4.computeSize());
            }
            hx5 hx5Var2 = this.SnsRedEnvelops;
            if (hx5Var2 != null) {
                iH2 += gl5.a.i(29, hx5Var2.computeSize());
            }
            dz4 dz4Var2 = this.PreDownloadInfo;
            if (dz4Var2 != null) {
                iH2 += gl5.a.i(30, dz4Var2.computeSize());
            }
            yu5 yu5Var2 = this.WeAppInfo;
            if (yu5Var2 != null) {
                iH2 += gl5.a.i(31, yu5Var2.computeSize());
            }
            return iH2 + gl5.a.e(32, this.WithChatroomListCount) + gl5.a.e(34, this.WithTaListCount) + gl5.a.g(35, 8, this.WithTaList) + gl5.a.e(36, this.WithTaHasOther) + gl5.a.e(37, this.FlowerUserListCount) + gl5.a.g(38, 8, this.FlowerUserList) + gl5.a.e(39, this.FlowerFlag) + gl5.a.g(40, 8, this.NewWithTaList) + gl5.a.e(41, this.NewWithTaListCount) + gl5.a.e(42, this.BlackContactTagIdListCount) + gl5.a.k(43, 2, this.BlackContactTagIdList) + gl5.a.e(44, this.GroupContactTagIdListCount) + gl5.a.k(45, 2, this.GroupContactTagIdList) + gl5.a.e(46, this.WeiShangSellerType) + gl5.a.e(47, this.WeiShangFeedType) + gl5.a.e(48, this.WeiShangVideoSourceType) + gl5.a.e(49, this.ObjectType) + gl5.a.e(50, this.GuideFinder) + gl5.a.e(51, this.GuideTop) + gl5.a.e(52, this.InTopList) + gl5.a.e(53, this.GuideQW);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.LikeUserList.clear();
            this.CommentUserList.clear();
            this.WithUserList.clear();
            this.GroupList.clear();
            this.BlackList.clear();
            this.GroupUser.clear();
            this.WithTaList.clear();
            this.FlowerUserList.clear();
            this.NewWithTaList.clear();
            this.BlackContactTagIdList.clear();
            this.GroupContactTagIdList.clear();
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
        SnsObject snsObject = (SnsObject) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                snsObject.Id = aVar3.i(iIntValue);
                return 0;
            case 2:
                snsObject.Username = aVar3.k(iIntValue);
                return 0;
            case 3:
                snsObject.Nickname = aVar3.k(iIntValue);
                return 0;
            case 4:
                snsObject.CreateTime = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    snsObject.ObjectDesc = nh5Var5;
                }
                return 0;
            case 6:
                snsObject.LikeFlag = aVar3.g(iIntValue);
                return 0;
            case 7:
                snsObject.LikeCount = aVar3.g(iIntValue);
                return 0;
            case 8:
                snsObject.LikeUserListCount = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    mv5 mv5Var = new mv5();
                    if (bArr3 != null && bArr3.length > 0) {
                        mv5Var.parseFrom(bArr3);
                    }
                    snsObject.LikeUserList.add(mv5Var);
                }
                return 0;
            case 10:
                snsObject.CommentCount = aVar3.g(iIntValue);
                return 0;
            case 11:
                snsObject.CommentUserListCount = aVar3.g(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    mv5 mv5Var2 = new mv5();
                    if (bArr4 != null && bArr4.length > 0) {
                        mv5Var2.parseFrom(bArr4);
                    }
                    snsObject.CommentUserList.add(mv5Var2);
                }
                return 0;
            case 13:
                snsObject.WithUserCount = aVar3.g(iIntValue);
                return 0;
            case 14:
                snsObject.WithUserListCount = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    mv5 mv5Var3 = new mv5();
                    if (bArr5 != null && bArr5.length > 0) {
                        mv5Var3.parseFrom(bArr5);
                    }
                    snsObject.WithUserList.add(mv5Var3);
                }
                return 0;
            case 16:
                snsObject.ExtFlag = aVar3.g(iIntValue);
                return 0;
            case 17:
                snsObject.NoChange = aVar3.g(iIntValue);
                return 0;
            case 18:
                snsObject.GroupCount = aVar3.g(iIntValue);
                return 0;
            case 19:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    gw5 gw5Var = new gw5();
                    if (bArr6 != null && bArr6.length > 0) {
                        gw5Var.parseFrom(bArr6);
                    }
                    snsObject.GroupList.add(gw5Var);
                }
                return 0;
            case 20:
                snsObject.IsNotRichText = aVar3.g(iIntValue);
                return 0;
            case 21:
                snsObject.ReferUsername = aVar3.k(iIntValue);
                return 0;
            case 22:
                snsObject.ReferId = aVar3.i(iIntValue);
                return 0;
            case 23:
                snsObject.BlackListCount = aVar3.g(iIntValue);
                return 0;
            case 24:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    oh5 oh5Var = new oh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        oh5Var.b(bArr7);
                    }
                    snsObject.BlackList.add(oh5Var);
                }
                return 0;
            case 25:
                snsObject.DeleteFlag = aVar3.g(iIntValue);
                return 0;
            case 26:
                snsObject.GroupUserCount = aVar3.g(iIntValue);
                return 0;
            case 27:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    oh5 oh5Var2 = new oh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        oh5Var2.b(bArr8);
                    }
                    snsObject.GroupUser.add(oh5Var2);
                }
                return 0;
            case 28:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    nh5 nh5Var6 = new nh5();
                    if (bArr9 != null && bArr9.length > 0) {
                        nh5Var6.b(bArr9);
                    }
                    snsObject.ObjectOperations = nh5Var6;
                }
                return 0;
            case 29:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i37);
                    hx5 hx5Var3 = new hx5();
                    if (bArr10 != null && bArr10.length > 0) {
                        hx5Var3.parseFrom(bArr10);
                    }
                    snsObject.SnsRedEnvelops = hx5Var3;
                }
                return 0;
            case 30:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i38);
                    dz4 dz4Var3 = new dz4();
                    if (bArr11 != null && bArr11.length > 0) {
                        dz4Var3.parseFrom(bArr11);
                    }
                    snsObject.PreDownloadInfo = dz4Var3;
                }
                return 0;
            case 31:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i39 = 0; i39 < size11; i39++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i39);
                    yu5 yu5Var3 = new yu5();
                    if (bArr12 != null && bArr12.length > 0) {
                        yu5Var3.parseFrom(bArr12);
                    }
                    snsObject.WeAppInfo = yu5Var3;
                }
                return 0;
            case 32:
                snsObject.WithChatroomListCount = aVar3.g(iIntValue);
                return 0;
            case 33:
            default:
                return -1;
            case 34:
                snsObject.WithTaListCount = aVar3.g(iIntValue);
                return 0;
            case 35:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i46 = 0; i46 < size12; i46++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i46);
                    oh5 oh5Var3 = new oh5();
                    if (bArr13 != null && bArr13.length > 0) {
                        oh5Var3.b(bArr13);
                    }
                    snsObject.WithTaList.add(oh5Var3);
                }
                return 0;
            case 36:
                snsObject.WithTaHasOther = aVar3.g(iIntValue);
                return 0;
            case 37:
                snsObject.FlowerUserListCount = aVar3.g(iIntValue);
                return 0;
            case 38:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i47 = 0; i47 < size13; i47++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i47);
                    mv5 mv5Var4 = new mv5();
                    if (bArr14 != null && bArr14.length > 0) {
                        mv5Var4.parseFrom(bArr14);
                    }
                    snsObject.FlowerUserList.add(mv5Var4);
                }
                return 0;
            case 39:
                snsObject.FlowerFlag = aVar3.g(iIntValue);
                return 0;
            case 40:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i48 = 0; i48 < size14; i48++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i48);
                    mv5 mv5Var5 = new mv5();
                    if (bArr15 != null && bArr15.length > 0) {
                        mv5Var5.parseFrom(bArr15);
                    }
                    snsObject.NewWithTaList.add(mv5Var5);
                }
                return 0;
            case 41:
                snsObject.NewWithTaListCount = aVar3.g(iIntValue);
                return 0;
            case 42:
                snsObject.BlackContactTagIdListCount = aVar3.g(iIntValue);
                return 0;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                byte[] bArr16 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr16, 0, bArr16.length);
                LinkedList<Integer> linkedList = new LinkedList<>();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Integer.valueOf(aVar4.f()));
                }
                snsObject.BlackContactTagIdList = linkedList;
                return 0;
            case 44:
                snsObject.GroupContactTagIdListCount = aVar3.g(iIntValue);
                return 0;
            case 45:
                byte[] bArr17 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr17, 0, bArr17.length);
                LinkedList<Integer> linkedList2 = new LinkedList<>();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList2.add(Integer.valueOf(aVar5.f()));
                }
                snsObject.GroupContactTagIdList = linkedList2;
                return 0;
            case 46:
                snsObject.WeiShangSellerType = aVar3.g(iIntValue);
                return 0;
            case 47:
                snsObject.WeiShangFeedType = aVar3.g(iIntValue);
                return 0;
            case 48:
                snsObject.WeiShangVideoSourceType = aVar3.g(iIntValue);
                return 0;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                snsObject.ObjectType = aVar3.g(iIntValue);
                return 0;
            case 50:
                snsObject.GuideFinder = aVar3.g(iIntValue);
                return 0;
            case 51:
                snsObject.GuideTop = aVar3.g(iIntValue);
                return 0;
            case 52:
                snsObject.InTopList = aVar3.g(iIntValue);
                return 0;
            case 53:
                snsObject.GuideQW = aVar3.g(iIntValue);
                return 0;
        }
    }
}
