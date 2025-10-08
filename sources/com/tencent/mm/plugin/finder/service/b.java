package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.plugin.finder.extension.reddot.h9;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import com.tencent.mm.plugin.finder.extension.reddot.r7;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.wechat.aff.finder.AffFinderProviderBase;
import dz0.pa;
import dz0.w6;
import fk2.s5;
import gf5.a8;
import gf5.be;
import gf5.f9;
import gf5.md0;
import gf5.po;
import gf5.sl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import pp2.a9;
import pp2.c9;
import wq4.cd2;
import wq4.kr2;
import wq4.rq0;

/* loaded from: classes9.dex */
public final class b implements AffFinderProviderBase {

    /* renamed from: a, reason: collision with root package name */
    public float f118561a;

    /* renamed from: b, reason: collision with root package name */
    public float f118562b;

    /* renamed from: c, reason: collision with root package name */
    public final ru0.c f118563c = new a(this);

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public String curContextID() {
        return "";
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public String curTabSessionID() {
        return "";
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public a8 finderGetCGIBaseRequest(int i16, int i17) {
        rq0 rq0VarA = g32.i4.f235504a.a(i16);
        rq0VarA.set(1, Integer.valueOf(i17));
        a8 a8Var = new a8();
        a8Var.parseFrom(rq0VarA.toByteArray());
        return a8Var;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public String finderGetCurrentUsername() {
        return k12.b.f285577e.m0();
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void finderRedDotDataChangedActionAsync(long j16, int i16, int i17, gf5.o oVar, gf5.o oVar2, String str) {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotDataChangedActionAsync--- taskId:" + j16 + ",actionType:" + i16 + ",subReasonType:" + i17 + ",fromCtrlInfoData:" + j42.a.a(oVar) + ",toCtrlInfoData:" + j42.a.a(oVar2) + ",disposePath:" + str, null);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void finderRedDotDataChangedWithPathKey(String path) {
        a9 a9VarE0 = ((w6) bv4.n0.c(w6.class)).ke().e0();
        if (a9VarE0 != null) {
            r7 r7Var = (r7) a9VarE0;
            oh5.f0 f0Var = null;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotDataChangedWithPathKey--- " + path, null);
            if (path == null || path.length() == 0) {
                return;
            }
            h9 h9Var = r7Var.f100066a;
            h9Var.getClass();
            kotlin.jvm.internal.o.g(path, "path");
            ra raVarR = c9.r(h9Var, path, k12.b.f285577e.m0(), false, false, 12, null);
            kr2 kr2VarP0 = raVarR != null ? raVarR.P0(path) : null;
            StringBuilder sb6 = new StringBuilder("[notifyRedDotChange] ");
            sb6.append(raVarR != null ? raVarR.field_tipsId : null);
            sb6.append(" ,path:");
            sb6.append(kr2VarP0 != null ? kr2VarP0.f403377i : null);
            sb6.append('(');
            sb6.append(path);
            sb6.append(") businessType=");
            sb6.append(raVarR != null ? Integer.valueOf(raVarR.field_businessType) : null);
            sb6.append(" count:");
            sb6.append(kr2VarP0 != null ? Integer.valueOf(kr2VarP0.f403373e) : null);
            sb6.append(" clearType:");
            sb6.append(kr2VarP0 != null ? Integer.valueOf(kr2VarP0.f403376h) : null);
            sb6.append(" parent:");
            sb6.append(kr2VarP0 != null ? kr2VarP0.f403378m : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerV1", sb6.toString(), null);
            if (raVarR != null && kr2VarP0 != null) {
                k9.b(k9.f99846a, "notifyRedDotChange", true, path, kr2VarP0, raVarR, null, h9Var.s(path, raVarR), 32, null);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                k9.b(k9.f99846a, "notifyRedDotChange", false, path, kr2VarP0, raVarR, null, h9Var.s(path, raVarR), 32, null);
            }
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void finderRedDotDataReceiveRedDotBindObjectPathKey(String str) {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotDataReceiveRedDotBindObjectPathKey--- " + str, null);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void finderRedDotDataReceiveWithPathKey(String str, boolean z16) {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotDataReceiveWithPathKey--- path=" + str + " isAlreadExistRedDot=" + z16 + '!', null);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void finderRedDotDataRevokedWithPathKey(String str) {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotDataRevokedWithPathKey--- " + str, null);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public boolean finderRedDotEnableUseCtrlInfoInNMStrategy(String str, boolean z16, gf5.o oVar) {
        a9 a9VarE0 = ((w6) bv4.n0.c(w6.class)).ke().e0();
        if (a9VarE0 == null) {
            return true;
        }
        r7 r7Var = (r7) a9VarE0;
        if (!z16) {
            if (!(str == null || str.length() == 0) && oVar != null) {
                ra raVarB = j42.a.b(oVar);
                if (raVarB == null) {
                    return true;
                }
                com.tencent.mm.plugin.finder.extension.reddot.r4 r4Var = (com.tencent.mm.plugin.finder.extension.reddot.r4) r7Var.f100067b;
                boolean z17 = !r4Var.C(str, raVarB);
                if (z17) {
                    z17 = !r4Var.E("finderRedDotEnableUseCtrlInfoInNMStrategy", str, raVarB, r7Var.y(ph5.b0.c(str)));
                }
                if (z17) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotEnableUseCtrlInfoInNMStrategy--- redDotPath=" + str + " enableUse=" + z17 + '!', null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotEnableUseCtrlInfoInNMStrategy--- redDotPath=" + str + " enableUse=" + z17 + '!', null);
                }
                return z17;
            }
        }
        StringBuilder sb6 = new StringBuilder("---finderRedDotEnableUseCtrlInfoInNMStrategy--- redDotPath=");
        sb6.append(str);
        sb6.append(" ignoreNMFrequency=");
        sb6.append(z16);
        sb6.append(",maxPriorityCtrlInfoData=");
        sb6.append(oVar != null ? j42.a.a(oVar) : null);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
        return true;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void finderRedDotHasAddActionAsync(long j16, gf5.o oVar) {
        po poVarB;
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            StringBuilder sb6 = new StringBuilder("---finderRedDotHasAddActionAsync--- ");
            sb6.append((oVar == null || (poVarB = oVar.b()) == null) ? null : poVarB.getTipsUuid());
            sb6.append(",taskId=");
            sb6.append(j16);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void finderRedDotHasDisposeActionAsync(long j16, String str, gf5.o oVar) {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            StringBuilder sb6 = new StringBuilder("---finderRedDotHasDisposeActionAsync--- taskId=");
            sb6.append(j16);
            sb6.append(",path=");
            sb6.append(str);
            sb6.append(",ctrlInfoData=");
            sb6.append(oVar != null ? j42.a.a(oVar) : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public boolean finderRedDotWillAddAction(gf5.o oVar) {
        po poVarB;
        if (((w6) bv4.n0.c(w6.class)).ke().e0() == null) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("---finderRedDotWillAddAction--- ");
        sb6.append((oVar == null || (poVarB = oVar.b()) == null) ? null : poVarB.getTipsUuid());
        sb6.append(",forbidAction=false");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
        return false;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public boolean finderRedDotWillDisposeAction(String str) {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() == null) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---finderRedDotWillDisposeAction--- " + str + ", forbidAction=false", null);
        return false;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public be getCacheLocation() {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().e(this.f118563c);
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        long j16 = ru0.p.d().f349611h;
        be beVar = new be();
        beVar.f238596d = this.f118561a;
        boolean[] zArr = beVar.f238599g;
        zArr[1] = true;
        beVar.f238597e = this.f118562b;
        zArr[2] = true;
        beVar.f238598f = (int) (j16 / 1000);
        zArr[3] = true;
        return beVar;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public ArrayList getContact(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        b32.s1 s1VarSa = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).sa(username);
        FinderContact finderContactI = s1VarSa != null ? b32.d.i(s1VarSa) : null;
        ArrayList arrayList = new ArrayList();
        if (finderContactI != null) {
            f9 f9Var = new f9();
            f9Var.parseFrom(finderContactI.initialProtobufBytes());
            arrayList.add(f9Var);
        }
        return arrayList;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public int getCurFinderUnreadCountByUsername(String str, boolean z16, int i16, int i17) throws Throwable {
        String strM0;
        a9 a9VarE0 = ((w6) bv4.n0.c(w6.class)).ke().e0();
        if (a9VarE0 == null) {
            return 0;
        }
        r7 r7Var = (r7) a9VarE0;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---getCurFinderUnreadCountByUsername--- finderUsername:" + str, null);
            strM0 = k12.b.f285577e.m0();
        } else {
            strM0 = str;
        }
        int iA = r7Var.A("---getCurFinderUnreadCountByUsername---", strM0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---getCurFinderUnreadCountByUsername--- finderUsername:" + str + " fromRedDotPath:" + z16 + ",finderMsgCount=" + i16 + ",finderMembershipCount=" + i17 + ",privateMsgUnreadCount=" + iA, null);
        return iA + i16 + i17;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public String getFeedSessionBuffer(String str, md0 md0Var, String str2) {
        String strConcat;
        cd2 cd2Var;
        String string;
        if (str == null) {
            return "";
        }
        if (str2 == null || (strConcat = "_".concat(str2)) == null) {
            strConcat = "";
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long jY = ah0.v.Y(str);
        int i16 = md0Var != null ? md0Var.f242467d : 0;
        f3Var.getClass();
        s5 s5Var = (s5) f3Var.f230316g.get(jY + '_' + i16 + strConcat);
        return (s5Var == null || (cd2Var = s5Var.f230623a) == null || (string = cd2Var.getString(1)) == null) ? "" : string;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public ArrayList getLocalFinderObject(ArrayList arrayList) {
        FinderObject feedObject;
        if (arrayList == null) {
            return new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FinderItem finderItemH = cl2.k.f24702a.h(ah0.v.Y((String) it.next()));
            byte[] bArrInitialProtobufBytes = (finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null) ? null : feedObject.initialProtobufBytes();
            if (bArrInitialProtobufBytes != null) {
                arrayList2.add(new sl().parseFrom(bArrInitialProtobufBytes));
            }
        }
        return arrayList2;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public int getPrivateMsgTotalUnreadCountByUsername(String str) {
        a9 a9VarE0 = ((w6) bv4.n0.c(w6.class)).ke().e0();
        if (a9VarE0 == null) {
            return 0;
        }
        r7 r7Var = (r7) a9VarE0;
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---getPrivateMsgTotalUnreadCountByUsername--- finderUsername:" + str, null);
            str = k12.b.f285577e.m0();
        }
        return r7Var.A("---getPrivateMsgTotalUnreadCountByUsername---", str);
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public boolean isRedDotMeetWithCondition(String str, gf5.o oVar) {
        ra raVarB;
        WeakReference weakReference;
        di5.l lVar;
        a9 a9VarE0 = ((w6) bv4.n0.c(w6.class)).ke().e0();
        if (a9VarE0 == null) {
            return true;
        }
        r7 r7Var = (r7) a9VarE0;
        StringBuilder sb6 = new StringBuilder("---isRedDotMeetWithCondition--- conditionUniqueId:" + str + ",ctrlInfo:" + j42.a.a(oVar) + ",contain uniqueId:" + r7Var.C().containsKey(str));
        if (oVar == null || (raVarB = j42.a.b(oVar)) == null || (weakReference = (WeakReference) r7Var.C().get(str)) == null || (lVar = (di5.l) weakReference.get()) == null) {
            sb6.append(" checkResult fail!");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
            return false;
        }
        boolean zBooleanValue = ((Boolean) lVar.invoke(raVarB)).booleanValue();
        sb6.append(" checkResult=" + zBooleanValue);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
        return zBooleanValue;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public boolean reddotPersonalExposeClearSwitch() {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            z = oc0.f120146a.n() == 1;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---reddotPersonalExposeClearSwitch--- switchOn:" + z, null);
        }
        return z;
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void reddotWillRevokeTipsUuidArray(ArrayList arrayList) {
        if (((w6) bv4.n0.c(w6.class)).ke().e0() != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "---reddotWillRevokeTipsUuidArray--- willRevokeTipsUuid:" + arrayList, null);
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void saveFinderObject(ArrayList arrayList, md0 md0Var, String str) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrInitialProtobufBytes = ((sl) it.next()).initialProtobufBytes();
                if (bArrInitialProtobufBytes != null) {
                    com.tencent.mm.protobuf.f from = FinderObject.create().parseFrom(bArrInitialProtobufBytes);
                    FinderObject finderObject = from instanceof FinderObject ? (FinderObject) from : null;
                    if (finderObject != null) {
                        ((fk2.f3) bv4.n0.c(fk2.f3.class)).se(finderObject, md0Var != null ? md0Var.f242467d : 0, str);
                    }
                }
            }
        }
    }

    @Override // com.tencent.wechat.aff.finder.AffFinderProviderBase
    public void setCallback(AffFinderProviderBase.Callback callback) {
    }
}
