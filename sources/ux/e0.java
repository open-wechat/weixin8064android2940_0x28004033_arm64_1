package ux;

import android.content.Context;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.widget.dialog.r3;
import gf5.l60;
import gf5.o60;
import gf5.p60;
import gf5.v60;
import gf5.y40;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes4.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f376537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f376538e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f376539f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f376540g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o0 f376541h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f376542i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f376543m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Map f376544n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f376545o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f376546p;

    public e0(r3 r3Var, int i16, int i17, di5.a aVar, o0 o0Var, String str, com.tencent.mm.modelbase.o oVar, Map map, Context context, String str2) {
        this.f376537d = r3Var;
        this.f376538e = i16;
        this.f376539f = i17;
        this.f376540g = aVar;
        this.f376541h = o0Var;
        this.f376542i = str;
        this.f376543m = oVar;
        this.f376544n = map;
        this.f376545o = context;
        this.f376546p = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r3 r3Var = this.f376537d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        o0 o0Var = this.f376541h;
        int i16 = this.f376538e;
        String str = this.f376542i;
        di5.a aVar = this.f376540g;
        if (i16 != 0 || this.f376539f != 0) {
            if (aVar != null) {
                aVar.invoke();
            }
            o0.da(o0Var, str);
            return;
        }
        com.tencent.mm.protobuf.f fVar = this.f376543m.f66621b.f66604a;
        y40 y40Var = fVar instanceof y40 ? (y40) fVar : null;
        if (y40Var == null) {
            y40Var = new y40();
        }
        if (!o0Var.Pa(y40Var)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EcsGiftMsgService", "openEcsGiftReceivePageWithLoading, cgi response is invalid", null);
            if (aVar != null) {
                aVar.invoke();
            }
            o0.da(o0Var, str);
            return;
        }
        v60 v60VarB = y40Var.b().b();
        p60 p60Var = (p60) v60VarB.c().f243591d.get(0);
        boolean z16 = v60VarB.f245271i == 1;
        boolean[] zArr = v60VarB.R;
        String str2 = zArr[4] ? v60VarB.f245268f : "";
        if (str2 == null) {
            str2 = "";
        }
        Map map = this.f376544n;
        map.put("wishContent", str2);
        String str3 = this.f376546p;
        map.put("orderId", str3 == null ? "" : str3);
        if (str3 == null) {
            str3 = "";
        }
        map.put("giftMsgId", str3);
        map.put("isGiver", Boolean.valueOf(z16));
        map.put("giftStatus", Integer.valueOf(p60Var.f243278m));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean[] zArr2 = p60Var.f243277l1;
        String str4 = zArr2[2] ? p60Var.f243272e : "";
        if (str4 == null) {
            str4 = "";
        }
        linkedHashMap.put("imgUrl", str4);
        String str5 = zArr2[3] ? p60Var.f243273f : "";
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str5);
        String str6 = zArr2[4] ? p60Var.f243274g : "";
        if (str6 == null) {
            str6 = "";
        }
        linkedHashMap.put("saleParamsText", str6);
        map.put("skuCard", linkedHashMap);
        String str7 = zArr2[29] ? p60Var.I : "";
        if (str7 == null) {
            str7 = "";
        }
        map.put("giverNickName", str7);
        String str8 = zArr2[27] ? p60Var.G : "";
        if (str8 == null) {
            str8 = "";
        }
        map.put("giverHeadImgUrl", str8);
        map.put("giftTakeMethod", Long.valueOf(v60VarB.f245285y));
        map.put("sendType", Integer.valueOf(v60VarB.f245275p));
        map.put("isReceiveGiftDisable", Integer.valueOf(v60VarB.D));
        map.put("userType", Integer.valueOf(v60VarB.H));
        o60 o60VarB = v60VarB.b();
        String str9 = o60VarB.f242930h[1] ? o60VarB.f242926d : "";
        if (str9 == null) {
            str9 = "";
        }
        map.put("giftMsgCover", str9);
        o60 o60VarB2 = v60VarB.b();
        String str10 = o60VarB2.f242930h[2] ? o60VarB2.f242927e : "";
        if (str10 == null) {
            str10 = "";
        }
        map.put("giftBoxOuterCover", str10);
        o60 o60VarB3 = v60VarB.b();
        String str11 = o60VarB3.f242930h[3] ? o60VarB3.f242928f : "";
        if (str11 == null) {
            str11 = "";
        }
        map.put("giftBoxInnerCover", str11);
        o60 o60VarB4 = v60VarB.b();
        String str12 = o60VarB4.f242930h[4] ? o60VarB4.f242929g : "";
        if (str12 == null) {
            str12 = "";
        }
        map.put("giftNormalCover", str12);
        map.put("presentStyleType", Integer.valueOf(v60VarB.L));
        map.put("fromProductSet", Integer.valueOf(v60VarB.K));
        LinkedList<p60> linkedList = (zArr[50] ? v60VarB.I : new l60()).f241882d;
        kotlin.jvm.internal.o.f(linkedList, "getSkuitem(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        for (p60 p60Var2 : linkedList) {
            arrayList.add(p60Var2.f243277l1[2] ? p60Var2.f243272e : "");
        }
        map.put("skuImgUrlLists", arrayList);
        String str13 = zArr[55] ? v60VarB.N : "";
        map.put("drawTimeWording", str13 != null ? str13 : "");
        map.put("lotteryMethod", Integer.valueOf(v60VarB.P));
        map.put("forceJumpReceiveFloatPage", Boolean.valueOf(v60VarB.f245277q2 == 1));
        if (!map.containsKey("forceJumpDetail")) {
            map.put("forceJumpDetail", Boolean.valueOf(v60VarB.C == 1));
        }
        Object orDefault = map.getOrDefault("isGroupChatroom", Boolean.FALSE);
        Boolean bool = orDefault instanceof Boolean ? (Boolean) orDefault : null;
        o0Var.Ra(o0.aa(o0Var, this.f376545o), z16, bool != null ? bool.booleanValue() : false, this.f376546p, p60Var.f243278m, this.f376544n, this.f376540g);
    }
}
