package com.tencent.wechat.aff.finder;

import gf5.a8;
import gf5.be;
import gf5.f9;
import gf5.md0;
import gf5.o;
import gf5.sl;
import java.util.ArrayList;

/* loaded from: classes15.dex */
public interface AffFinderProviderBase {

    /* loaded from: classes9.dex */
    public interface Callback {
        void onfinderRedDotDataChangedActionComplete(long j16);

        void onfinderRedDotHasAddActionComplete(long j16);

        void onfinderRedDotHasDisposeActionComplete(long j16);
    }

    String curContextID();

    String curTabSessionID();

    a8 finderGetCGIBaseRequest(int i16, int i17);

    String finderGetCurrentUsername();

    void finderRedDotDataChangedActionAsync(long j16, int i16, int i17, o oVar, o oVar2, String str);

    void finderRedDotDataChangedWithPathKey(String str);

    void finderRedDotDataReceiveRedDotBindObjectPathKey(String str);

    void finderRedDotDataReceiveWithPathKey(String str, boolean z16);

    void finderRedDotDataRevokedWithPathKey(String str);

    boolean finderRedDotEnableUseCtrlInfoInNMStrategy(String str, boolean z16, o oVar);

    void finderRedDotHasAddActionAsync(long j16, o oVar);

    void finderRedDotHasDisposeActionAsync(long j16, String str, o oVar);

    boolean finderRedDotWillAddAction(o oVar);

    boolean finderRedDotWillDisposeAction(String str);

    be getCacheLocation();

    ArrayList<f9> getContact(String str);

    int getCurFinderUnreadCountByUsername(String str, boolean z16, int i16, int i17);

    String getFeedSessionBuffer(String str, md0 md0Var, String str2);

    ArrayList<sl> getLocalFinderObject(ArrayList<String> arrayList);

    int getPrivateMsgTotalUnreadCountByUsername(String str);

    boolean isRedDotMeetWithCondition(String str, o oVar);

    boolean reddotPersonalExposeClearSwitch();

    void reddotWillRevokeTipsUuidArray(ArrayList<String> arrayList);

    void saveFinderObject(ArrayList<sl> arrayList, md0 md0Var, String str);

    void setCallback(Callback callback);
}
