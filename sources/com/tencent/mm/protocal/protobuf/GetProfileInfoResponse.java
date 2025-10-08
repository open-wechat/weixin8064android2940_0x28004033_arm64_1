package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.protobuf.f;
import java.util.LinkedList;
import ll5.a;
import wq4.do0;
import wq4.kd;
import wq4.oa0;
import wq4.t15;
import wq4.y1;
import wq4.yf5;

/* loaded from: classes2.dex */
public class GetProfileInfoResponse extends yf5 {
    public y1 activity_info;
    public AppCommentModule comment_info;
    public int customer_type;
    public oa0 developer_service;
    public WxaEvaluateBasicInfo evaluate_basic_info;
    public WxaEvaluateWordingList evaluate_wording_list;
    public FeedBack feed_back;
    public do0 financial_license_info;
    public WxaLikeList friend_like_list;
    public String guarant_url;
    public int name_verify;
    public LinkedList<WxaRelateWeAppList> new_relate_weapp_list = new LinkedList<>();
    public String officical_url;
    public t15 page_info;
    public WxaRelateBrandList relate_brand_list;
    public WxaRelateWeAppList relate_weapp_list;
    public RelievedBuyInfo relieved_buy_info;
    public ServicePreInfo service_pre_info;
    public int use_kf;

    public static final GetProfileInfoResponse create() {
        return new GetProfileInfoResponse();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(f fVar) {
        if (fVar == null || !(fVar instanceof GetProfileInfoResponse)) {
            return false;
        }
        GetProfileInfoResponse getProfileInfoResponse = (GetProfileInfoResponse) fVar;
        return oy0.f.a(this.BaseResponse, getProfileInfoResponse.BaseResponse) && oy0.f.a(this.service_pre_info, getProfileInfoResponse.service_pre_info) && oy0.f.a(this.evaluate_basic_info, getProfileInfoResponse.evaluate_basic_info) && oy0.f.a(this.friend_like_list, getProfileInfoResponse.friend_like_list) && oy0.f.a(this.feed_back, getProfileInfoResponse.feed_back) && oy0.f.a(this.evaluate_wording_list, getProfileInfoResponse.evaluate_wording_list) && oy0.f.a(this.relate_brand_list, getProfileInfoResponse.relate_brand_list) && oy0.f.a(this.relate_weapp_list, getProfileInfoResponse.relate_weapp_list) && oy0.f.a(this.officical_url, getProfileInfoResponse.officical_url) && oy0.f.a(this.guarant_url, getProfileInfoResponse.guarant_url) && oy0.f.a(this.new_relate_weapp_list, getProfileInfoResponse.new_relate_weapp_list) && oy0.f.a(this.relieved_buy_info, getProfileInfoResponse.relieved_buy_info) && oy0.f.a(Integer.valueOf(this.use_kf), Integer.valueOf(getProfileInfoResponse.use_kf)) && oy0.f.a(this.comment_info, getProfileInfoResponse.comment_info) && oy0.f.a(this.page_info, getProfileInfoResponse.page_info) && oy0.f.a(Integer.valueOf(this.name_verify), Integer.valueOf(getProfileInfoResponse.name_verify)) && oy0.f.a(Integer.valueOf(this.customer_type), Integer.valueOf(getProfileInfoResponse.customer_type)) && oy0.f.a(this.developer_service, getProfileInfoResponse.developer_service) && oy0.f.a(this.financial_license_info, getProfileInfoResponse.financial_license_info) && oy0.f.a(this.activity_info, getProfileInfoResponse.activity_info);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            a aVar = (a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            ServicePreInfo servicePreInfo = this.service_pre_info;
            if (servicePreInfo != null) {
                aVar.i(2, servicePreInfo.computeSize());
                this.service_pre_info.writeFields(aVar);
            }
            WxaEvaluateBasicInfo wxaEvaluateBasicInfo = this.evaluate_basic_info;
            if (wxaEvaluateBasicInfo != null) {
                aVar.i(3, wxaEvaluateBasicInfo.computeSize());
                this.evaluate_basic_info.writeFields(aVar);
            }
            WxaLikeList wxaLikeList = this.friend_like_list;
            if (wxaLikeList != null) {
                aVar.i(4, wxaLikeList.computeSize());
                this.friend_like_list.writeFields(aVar);
            }
            FeedBack feedBack = this.feed_back;
            if (feedBack != null) {
                aVar.i(5, feedBack.computeSize());
                this.feed_back.writeFields(aVar);
            }
            WxaEvaluateWordingList wxaEvaluateWordingList = this.evaluate_wording_list;
            if (wxaEvaluateWordingList != null) {
                aVar.i(6, wxaEvaluateWordingList.computeSize());
                this.evaluate_wording_list.writeFields(aVar);
            }
            WxaRelateBrandList wxaRelateBrandList = this.relate_brand_list;
            if (wxaRelateBrandList != null) {
                aVar.i(7, wxaRelateBrandList.computeSize());
                this.relate_brand_list.writeFields(aVar);
            }
            WxaRelateWeAppList wxaRelateWeAppList = this.relate_weapp_list;
            if (wxaRelateWeAppList != null) {
                aVar.i(8, wxaRelateWeAppList.computeSize());
                this.relate_weapp_list.writeFields(aVar);
            }
            String str = this.officical_url;
            if (str != null) {
                aVar.j(10, str);
            }
            String str2 = this.guarant_url;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            aVar.g(12, 8, this.new_relate_weapp_list);
            RelievedBuyInfo relievedBuyInfo = this.relieved_buy_info;
            if (relievedBuyInfo != null) {
                aVar.i(13, relievedBuyInfo.computeSize());
                this.relieved_buy_info.writeFields(aVar);
            }
            aVar.e(14, this.use_kf);
            AppCommentModule appCommentModule = this.comment_info;
            if (appCommentModule != null) {
                aVar.i(15, appCommentModule.computeSize());
                this.comment_info.writeFields(aVar);
            }
            t15 t15Var = this.page_info;
            if (t15Var != null) {
                aVar.i(16, t15Var.computeSize());
                this.page_info.writeFields(aVar);
            }
            aVar.e(18, this.name_verify);
            aVar.e(19, this.customer_type);
            oa0 oa0Var = this.developer_service;
            if (oa0Var != null) {
                aVar.i(21, oa0Var.computeSize());
                this.developer_service.writeFields(aVar);
            }
            do0 do0Var = this.financial_license_info;
            if (do0Var != null) {
                aVar.i(22, do0Var.computeSize());
                this.financial_license_info.writeFields(aVar);
            }
            y1 y1Var = this.activity_info;
            if (y1Var != null) {
                aVar.i(20, y1Var.computeSize());
                this.activity_info.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            ServicePreInfo servicePreInfo2 = this.service_pre_info;
            if (servicePreInfo2 != null) {
                i17 += gl5.a.i(2, servicePreInfo2.computeSize());
            }
            WxaEvaluateBasicInfo wxaEvaluateBasicInfo2 = this.evaluate_basic_info;
            if (wxaEvaluateBasicInfo2 != null) {
                i17 += gl5.a.i(3, wxaEvaluateBasicInfo2.computeSize());
            }
            WxaLikeList wxaLikeList2 = this.friend_like_list;
            if (wxaLikeList2 != null) {
                i17 += gl5.a.i(4, wxaLikeList2.computeSize());
            }
            FeedBack feedBack2 = this.feed_back;
            if (feedBack2 != null) {
                i17 += gl5.a.i(5, feedBack2.computeSize());
            }
            WxaEvaluateWordingList wxaEvaluateWordingList2 = this.evaluate_wording_list;
            if (wxaEvaluateWordingList2 != null) {
                i17 += gl5.a.i(6, wxaEvaluateWordingList2.computeSize());
            }
            WxaRelateBrandList wxaRelateBrandList2 = this.relate_brand_list;
            if (wxaRelateBrandList2 != null) {
                i17 += gl5.a.i(7, wxaRelateBrandList2.computeSize());
            }
            WxaRelateWeAppList wxaRelateWeAppList2 = this.relate_weapp_list;
            if (wxaRelateWeAppList2 != null) {
                i17 += gl5.a.i(8, wxaRelateWeAppList2.computeSize());
            }
            String str3 = this.officical_url;
            if (str3 != null) {
                i17 += gl5.a.j(10, str3);
            }
            String str4 = this.guarant_url;
            if (str4 != null) {
                i17 += gl5.a.j(11, str4);
            }
            int iG = i17 + gl5.a.g(12, 8, this.new_relate_weapp_list);
            RelievedBuyInfo relievedBuyInfo2 = this.relieved_buy_info;
            if (relievedBuyInfo2 != null) {
                iG += gl5.a.i(13, relievedBuyInfo2.computeSize());
            }
            int iE = iG + gl5.a.e(14, this.use_kf);
            AppCommentModule appCommentModule2 = this.comment_info;
            if (appCommentModule2 != null) {
                iE += gl5.a.i(15, appCommentModule2.computeSize());
            }
            t15 t15Var2 = this.page_info;
            if (t15Var2 != null) {
                iE += gl5.a.i(16, t15Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(18, this.name_verify) + gl5.a.e(19, this.customer_type);
            oa0 oa0Var2 = this.developer_service;
            if (oa0Var2 != null) {
                iE2 += gl5.a.i(21, oa0Var2.computeSize());
            }
            do0 do0Var2 = this.financial_license_info;
            if (do0Var2 != null) {
                iE2 += gl5.a.i(22, do0Var2.computeSize());
            }
            y1 y1Var2 = this.activity_info;
            return y1Var2 != null ? iE2 + gl5.a.i(20, y1Var2.computeSize()) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.new_relate_weapp_list.clear();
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
        GetProfileInfoResponse getProfileInfoResponse = (GetProfileInfoResponse) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    getProfileInfoResponse.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ServicePreInfo servicePreInfo3 = new ServicePreInfo();
                    if (bArr3 != null && bArr3.length > 0) {
                        servicePreInfo3.parseFrom(bArr3);
                    }
                    getProfileInfoResponse.service_pre_info = servicePreInfo3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    WxaEvaluateBasicInfo wxaEvaluateBasicInfo3 = new WxaEvaluateBasicInfo();
                    if (bArr4 != null && bArr4.length > 0) {
                        wxaEvaluateBasicInfo3.parseFrom(bArr4);
                    }
                    getProfileInfoResponse.evaluate_basic_info = wxaEvaluateBasicInfo3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    WxaLikeList wxaLikeList3 = new WxaLikeList();
                    if (bArr5 != null && bArr5.length > 0) {
                        wxaLikeList3.parseFrom(bArr5);
                    }
                    getProfileInfoResponse.friend_like_list = wxaLikeList3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    FeedBack feedBack3 = new FeedBack();
                    if (bArr6 != null && bArr6.length > 0) {
                        feedBack3.parseFrom(bArr6);
                    }
                    getProfileInfoResponse.feed_back = feedBack3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    WxaEvaluateWordingList wxaEvaluateWordingList3 = new WxaEvaluateWordingList();
                    if (bArr7 != null && bArr7.length > 0) {
                        wxaEvaluateWordingList3.parseFrom(bArr7);
                    }
                    getProfileInfoResponse.evaluate_wording_list = wxaEvaluateWordingList3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    WxaRelateBrandList wxaRelateBrandList3 = new WxaRelateBrandList();
                    if (bArr8 != null && bArr8.length > 0) {
                        wxaRelateBrandList3.parseFrom(bArr8);
                    }
                    getProfileInfoResponse.relate_brand_list = wxaRelateBrandList3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    WxaRelateWeAppList wxaRelateWeAppList3 = new WxaRelateWeAppList();
                    if (bArr9 != null && bArr9.length > 0) {
                        wxaRelateWeAppList3.parseFrom(bArr9);
                    }
                    getProfileInfoResponse.relate_weapp_list = wxaRelateWeAppList3;
                }
                return 0;
            case 9:
            case 17:
            default:
                return -1;
            case 10:
                getProfileInfoResponse.officical_url = aVar3.k(iIntValue);
                return 0;
            case 11:
                getProfileInfoResponse.guarant_url = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    WxaRelateWeAppList wxaRelateWeAppList4 = new WxaRelateWeAppList();
                    if (bArr10 != null && bArr10.length > 0) {
                        wxaRelateWeAppList4.parseFrom(bArr10);
                    }
                    getProfileInfoResponse.new_relate_weapp_list.add(wxaRelateWeAppList4);
                }
                return 0;
            case 13:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    RelievedBuyInfo relievedBuyInfo3 = new RelievedBuyInfo();
                    if (bArr11 != null && bArr11.length > 0) {
                        relievedBuyInfo3.parseFrom(bArr11);
                    }
                    getProfileInfoResponse.relieved_buy_info = relievedBuyInfo3;
                }
                return 0;
            case 14:
                getProfileInfoResponse.use_kf = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    AppCommentModule appCommentModule3 = new AppCommentModule();
                    if (bArr12 != null && bArr12.length > 0) {
                        appCommentModule3.parseFrom(bArr12);
                    }
                    getProfileInfoResponse.comment_info = appCommentModule3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    t15 t15Var3 = new t15();
                    if (bArr13 != null && bArr13.length > 0) {
                        t15Var3.parseFrom(bArr13);
                    }
                    getProfileInfoResponse.page_info = t15Var3;
                }
                return 0;
            case 18:
                getProfileInfoResponse.name_verify = aVar3.g(iIntValue);
                return 0;
            case 19:
                getProfileInfoResponse.customer_type = aVar3.g(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    y1 y1Var3 = new y1();
                    if (bArr14 != null && bArr14.length > 0) {
                        y1Var3.parseFrom(bArr14);
                    }
                    getProfileInfoResponse.activity_info = y1Var3;
                }
                return 0;
            case 21:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    oa0 oa0Var3 = new oa0();
                    if (bArr15 != null && bArr15.length > 0) {
                        oa0Var3.parseFrom(bArr15);
                    }
                    getProfileInfoResponse.developer_service = oa0Var3;
                }
                return 0;
            case 22:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    do0 do0Var3 = new do0();
                    if (bArr16 != null && bArr16.length > 0) {
                        do0Var3.parseFrom(bArr16);
                    }
                    getProfileInfoResponse.financial_license_info = do0Var3;
                }
                return 0;
        }
    }

    public GetProfileInfoResponse setActivity_info(y1 y1Var) {
        this.activity_info = y1Var;
        return this;
    }

    public GetProfileInfoResponse setComment_info(AppCommentModule appCommentModule) {
        this.comment_info = appCommentModule;
        return this;
    }

    public GetProfileInfoResponse setCustomer_type(int i16) {
        this.customer_type = i16;
        return this;
    }

    public GetProfileInfoResponse setDeveloper_service(oa0 oa0Var) {
        this.developer_service = oa0Var;
        return this;
    }

    public GetProfileInfoResponse setEvaluate_basic_info(WxaEvaluateBasicInfo wxaEvaluateBasicInfo) {
        this.evaluate_basic_info = wxaEvaluateBasicInfo;
        return this;
    }

    public GetProfileInfoResponse setEvaluate_wording_list(WxaEvaluateWordingList wxaEvaluateWordingList) {
        this.evaluate_wording_list = wxaEvaluateWordingList;
        return this;
    }

    public GetProfileInfoResponse setFeed_back(FeedBack feedBack) {
        this.feed_back = feedBack;
        return this;
    }

    public GetProfileInfoResponse setFinancial_license_info(do0 do0Var) {
        this.financial_license_info = do0Var;
        return this;
    }

    public GetProfileInfoResponse setFriend_like_list(WxaLikeList wxaLikeList) {
        this.friend_like_list = wxaLikeList;
        return this;
    }

    public GetProfileInfoResponse setGuarant_url(String str) {
        this.guarant_url = str;
        return this;
    }

    public GetProfileInfoResponse setName_verify(int i16) {
        this.name_verify = i16;
        return this;
    }

    public GetProfileInfoResponse setNew_relate_weapp_list(LinkedList<WxaRelateWeAppList> linkedList) {
        this.new_relate_weapp_list = linkedList;
        return this;
    }

    public GetProfileInfoResponse setOfficical_url(String str) {
        this.officical_url = str;
        return this;
    }

    public GetProfileInfoResponse setPage_info(t15 t15Var) {
        this.page_info = t15Var;
        return this;
    }

    public GetProfileInfoResponse setRelate_brand_list(WxaRelateBrandList wxaRelateBrandList) {
        this.relate_brand_list = wxaRelateBrandList;
        return this;
    }

    public GetProfileInfoResponse setRelate_weapp_list(WxaRelateWeAppList wxaRelateWeAppList) {
        this.relate_weapp_list = wxaRelateWeAppList;
        return this;
    }

    public GetProfileInfoResponse setRelieved_buy_info(RelievedBuyInfo relievedBuyInfo) {
        this.relieved_buy_info = relievedBuyInfo;
        return this;
    }

    public GetProfileInfoResponse setService_pre_info(ServicePreInfo servicePreInfo) {
        this.service_pre_info = servicePreInfo;
        return this;
    }

    public GetProfileInfoResponse setUse_kf(int i16) {
        this.use_kf = i16;
        return this;
    }
}
