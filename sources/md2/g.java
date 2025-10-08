package md2;

import android.os.SystemClock;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import sf2.j5;
import wq4.a04;
import wq4.b12;
import wq4.bj1;
import wq4.c22;
import wq4.ct0;
import wq4.jp1;
import wq4.jx3;
import wq4.mx3;
import wq4.tz3;
import wq4.xz3;
import wq4.y71;
import wq4.zg0;

/* loaded from: classes9.dex */
public final class g {

    /* renamed from: a */
    public static final g f304041a = new g();

    public static /* synthetic */ LiveConfig b(g gVar, FinderObject finderObject, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 1;
        }
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        return gVar.a(finderObject, i16, z16);
    }

    public final LiveConfig a(FinderObject obj, int i16, boolean z16) {
        String string;
        int integer;
        String strConcat;
        LinkedList<FinderMedia> media;
        jp1 liveInfo;
        tz3 tz3Var;
        b12 b12Var;
        jp1 liveInfo2;
        kotlin.jvm.internal.o.g(obj, "obj");
        jp1 liveInfo3 = obj.getLiveInfo();
        boolean z17 = liveInfo3 != null && liveInfo3.getInteger(2) == 1;
        if (!z17 || (liveInfo2 = obj.getLiveInfo()) == null || (string = liveInfo2.getString(3)) == null) {
            string = "";
        }
        if (z17) {
            jp1 liveInfo4 = obj.getLiveInfo();
            integer = (liveInfo4 == null || (b12Var = (b12) liveInfo4.getCustom(9)) == null) ? 1 : b12Var.getInteger(0);
        } else {
            integer = 0;
        }
        byte[] byteArray = (!z17 || (liveInfo = obj.getLiveInfo()) == null || (tz3Var = (tz3) liveInfo.getCustom(23)) == null) ? null : tz3Var.toByteArray();
        if (!z17) {
            StringBuilder sb6 = new StringBuilder("convertToLiveConfig liveId:");
            jp1 liveInfo5 = obj.getLiveInfo();
            sb6.append(liveInfo5 != null ? Long.valueOf(liveInfo5.getLong(0)) : null);
            sb6.append(",liveStatus:");
            FinderContact contact = obj.getContact();
            sb6.append(contact != null ? Integer.valueOf(contact.getLiveStatus()) : null);
            sb6.append(" nickname:");
            sb6.append(obj.getNickname());
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDataTransferUtil", sb6.toString(), null);
        }
        ph0.g gVar = new ph0.g();
        com.tencent.mm.plugin.finder.assist.x0 x0Var = com.tencent.mm.plugin.finder.assist.x0.f97168a;
        gVar.f327125a = i16;
        jp1 liveInfo6 = obj.getLiveInfo();
        gVar.f327127c = liveInfo6 != null ? liveInfo6.getLong(0) : 0L;
        gVar.f327140p = obj.getObjectNonceId();
        gVar.f327135k = obj.getId();
        gVar.f327130f = obj.getUsername();
        j4 j4Var = j4.f304079a;
        FinderObjectDesc objectDesc = obj.getObjectDesc();
        FinderMedia finderMedia = (objectDesc == null || (media = objectDesc.getMedia()) == null) ? null : (FinderMedia) ph5.n0.X(media);
        if (finderMedia != null) {
            String thumbUrl = finderMedia.getThumbUrl();
            boolean z18 = x8.f182599a;
            if (thumbUrl == null) {
                thumbUrl = "";
            }
            String thumb_url_token = finderMedia.getThumb_url_token();
            if (thumb_url_token == null) {
                thumb_url_token = "";
            }
            strConcat = thumbUrl.concat(thumb_url_token);
        } else {
            strConcat = "";
        }
        gVar.f327129e = strConcat;
        FinderObjectDesc objectDesc2 = obj.getObjectDesc();
        gVar.f327136l = objectDesc2 != null ? objectDesc2.getDescription() : null;
        gVar.f327146v = obj.getSessionBuffer();
        gVar.f327133i = string;
        gVar.f327134j = integer;
        gVar.f327148x = Boolean.valueOf(z16).booleanValue();
        gVar.f327150z = obj.getNickname();
        jp1 liveInfo7 = obj.getLiveInfo();
        gVar.A = liveInfo7 != null ? liveInfo7.getLong(32) : 0L;
        gVar.B = byteArray;
        jp1 liveInfo8 = obj.getLiveInfo();
        gVar.D = liveInfo8 != null ? liveInfo8.getInteger(42) : 0;
        jp1 liveInfo9 = obj.getLiveInfo();
        gVar.I = liveInfo9 != null ? qd2.a.i(qd2.a.f335566a, liveInfo9, "convertToLiveConfig", false, 2, null) : "";
        jp1 liveInfo10 = obj.getLiveInfo();
        x0Var.a(gVar, "convertToLiveConfig", liveInfo10 != null ? (bj1) liveInfo10.getCustom(45) : null);
        LiveConfig liveConfigA = gVar.a();
        jx3 jx3Var = new jx3();
        jx3Var.set(0, obj);
        jx3Var.set(1, obj.getLiveInfo());
        liveConfigA.V = jx3Var;
        aq2.b.f8722a.d("Finder.FinderLiveDataTransferUtil", "convertToLiveConfig " + liveConfigA);
        return liveConfigA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    public final oh5.l c(ArrayList data, j5 clickFeed, boolean z16) {
        jp1 liveInfo;
        jp1 liveInfo2;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(clickFeed, "clickFeed");
        ?? arrayList = new ArrayList();
        Iterator it = data.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            j5 j5Var = (j5) it.next();
            if (j5Var instanceof BaseFinderFeed) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                if (j4.f304079a.C(baseFinderFeed)) {
                    FinderItem feedObject = baseFinderFeed.getFeedObject();
                    if ((feedObject == null || (liveInfo2 = feedObject.getLiveInfo()) == null || liveInfo2.getInteger(2) != 2) ? false : true) {
                        StringBuilder sb6 = new StringBuilder("convertToVisitorLiveData feed:");
                        sb6.append(j5Var.getItemId());
                        sb6.append(",is click feed:");
                        sb6.append(j5Var.getItemId() == clickFeed.getItemId());
                        sb6.append(",nickname:");
                        BaseFinderFeed baseFinderFeed2 = (BaseFinderFeed) j5Var;
                        b32.s1 contact = baseFinderFeed2.getContact();
                        sb6.append(contact != null ? contact.G0() : null);
                        sb6.append(",live status:");
                        FinderItem feedObject2 = baseFinderFeed2.getFeedObject();
                        sb6.append((feedObject2 == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? null : Integer.valueOf(liveInfo.getInteger(2)));
                        sb6.append('!');
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDataTransferUtil", sb6.toString(), null);
                        if (j5Var.getItemId() == clickFeed.getItemId()) {
                            arrayList.add(j5Var);
                        }
                    } else {
                        arrayList.add(j5Var);
                    }
                }
            }
        }
        int iIndexOf = arrayList.indexOf(clickFeed);
        int i16 = iIndexOf >= 0 ? iIndexOf : 0;
        if (z16 && iIndexOf >= 0) {
            arrayList = arrayList.subList(0, iIndexOf + 1);
        }
        kotlin.jvm.internal.o.d(arrayList);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((BaseFinderFeed) it5.next()).getFeedObject().getFeedObject());
        }
        return new oh5.l(arrayList2, Integer.valueOf(i16));
    }

    public final void d(zg0 zg0Var) {
        LinkedList list;
        kotlin.jvm.internal.o.g(zg0Var, "<this>");
        a04 a04Var = (a04) zg0Var.getCustom(7);
        if (a04Var == null || (list = a04Var.getList(20)) == null) {
            return;
        }
        xz3 xz3Var = new xz3();
        xz3Var.set(0, "EnterLive");
        xz3Var.set(1, Long.valueOf(SystemClock.elapsedRealtime()));
        list.add(xz3Var);
    }

    public final void e(zg0 zg0Var, String tag) {
        ct0 ct0Var;
        FinderObject finderObject;
        kotlin.jvm.internal.o.g(zg0Var, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDataTransferUtil", "EnterLiveParams.logInfo " + tag + ", contextId:" + zg0Var.getString(0) + ", clickTabContextId:" + zg0Var.getString(1) + ", needAnim:" + zg0Var.getBoolean(2) + ", tabType:" + zg0Var.getInteger(3) + ", secondaryDeviceFlag:" + zg0Var.getInteger(4) + ", pullMoreType:" + zg0Var.getInteger(5), null);
        StringBuilder sb6 = new StringBuilder("EnterLiveParams.logInfo ");
        sb6.append(tag);
        sb6.append(", bundleParams enterScene:");
        mx3 mx3Var = (mx3) zg0Var.getCustom(6);
        sb6.append(mx3Var != null ? Integer.valueOf(mx3Var.getInteger(0)) : null);
        sb6.append(",commentScene:");
        mx3 mx3Var2 = (mx3) zg0Var.getCustom(6);
        sb6.append(mx3Var2 != null ? Integer.valueOf(mx3Var2.getInteger(1)) : null);
        sb6.append(",nicknameOption:");
        mx3 mx3Var3 = (mx3) zg0Var.getCustom(6);
        sb6.append(mx3Var3 != null ? mx3Var3.getString(2) : null);
        sb6.append(",lbsTabTipsInfo:");
        mx3 mx3Var4 = (mx3) zg0Var.getCustom(6);
        sb6.append(mx3Var4 != null ? (y71) mx3Var4.getCustom(4) : null);
        sb6.append(",targetFeedObject:");
        mx3 mx3Var5 = (mx3) zg0Var.getCustom(6);
        sb6.append(ah0.v.t((mx3Var5 == null || (finderObject = (FinderObject) mx3Var5.getCustom(5)) == null) ? 0L : finderObject.getId()));
        sb6.append(",byPassInfo:");
        mx3 mx3Var6 = (mx3) zg0Var.getCustom(6);
        sb6.append((mx3Var6 == null || (ct0Var = (ct0) mx3Var6.getCustom(6)) == null) ? null : Integer.valueOf(ct0Var.getInteger(0)));
        sb6.append(", squareExtraInfo:");
        mx3 mx3Var7 = (mx3) zg0Var.getCustom(6);
        sb6.append(mx3Var7 != null ? (c22) mx3Var7.getCustom(7) : null);
        sb6.append(", redPacketId:");
        mx3 mx3Var8 = (mx3) zg0Var.getCustom(6);
        sb6.append(mx3Var8 != null ? mx3Var8.getString(8) : null);
        sb6.append(", ");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDataTransferUtil", sb6.toString(), null);
    }
}
