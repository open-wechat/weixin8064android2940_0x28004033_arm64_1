package nz4;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.autogen.events.LocalCheckResUpdateCacheFileEvent;
import com.tencent.mm.plugin.appbrand.jsapi.i6;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.appbrand.jsapi.mc;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.t6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.xweb.z2;
import dl.ej;
import dl.s2;

/* loaded from: classes6.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f315727d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(s0 s0Var) {
        super(1);
        this.f315727d = s0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        String str;
        oh5.f0 f0Var;
        String str2;
        String str3;
        String str4;
        MenuItem item = (MenuItem) obj;
        kotlin.jvm.internal.o.g(item, "item");
        int itemId = item.getItemId();
        s0 s0Var = this.f315727d;
        s0Var.getClass();
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        boolean z16 = true;
        if (itemId == 215) {
            jy4.e eVarN3 = s0Var.N3();
            str = eVarN3 != null ? eVarN3.E : null;
            LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent = new LocalCheckResUpdateCacheFileEvent();
            ej ejVar = localCheckResUpdateCacheFileEvent.f51827g;
            ejVar.f212721a = 73;
            ejVar.f212722b = 1;
            ejVar.f212723c = str;
            localCheckResUpdateCacheFileEvent.e();
            s0Var.O3("apply success");
        } else if (itemId != 216) {
            switch (itemId) {
                case 25:
                    jy4.e eVarN32 = s0Var.N3();
                    str = eVarN32 != null ? eVarN32.E : null;
                    String str5 = "current template is " + com.tencent.mm.plugin.websearch.o1.a(0);
                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent2 = new LocalCheckResUpdateCacheFileEvent();
                    ej ejVar2 = localCheckResUpdateCacheFileEvent2.f51827g;
                    ejVar2.f212721a = 27;
                    ejVar2.f212722b = 1;
                    ejVar2.f212723c = str;
                    localCheckResUpdateCacheFileEvent2.e();
                    s0Var.O3(str5);
                    com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS");
                    break;
                case 26:
                    jy4.e eVarN33 = s0Var.N3();
                    str = eVarN33 != null ? eVarN33.E : null;
                    String str6 = "current wxa template is " + com.tencent.mm.plugin.websearch.o1.a(3);
                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent3 = new LocalCheckResUpdateCacheFileEvent();
                    ej ejVar3 = localCheckResUpdateCacheFileEvent3.f51827g;
                    ejVar3.f212721a = 40;
                    ejVar3.f212722b = 1;
                    ejVar3.f212723c = str;
                    localCheckResUpdateCacheFileEvent3.e();
                    s0Var.O3(str6);
                    break;
                case 27:
                    jy4.e eVarN34 = s0Var.N3();
                    str = eVarN34 != null ? eVarN34.E : null;
                    CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = new CheckResUpdateCacheFileEvent();
                    s2 s2Var = checkResUpdateCacheFileEvent.f51400g;
                    s2Var.f214046a = 35;
                    s2Var.f214047b = 1;
                    s2Var.f214048c = str;
                    checkResUpdateCacheFileEvent.e();
                    s0Var.O3("apply success");
                    break;
                case 28:
                    jy4.e eVarN35 = s0Var.N3();
                    str = eVarN35 != null ? eVarN35.E : null;
                    String str7 = "current browse template is " + com.tencent.mm.plugin.websearch.o1.a(1);
                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent4 = new LocalCheckResUpdateCacheFileEvent();
                    ej ejVar4 = localCheckResUpdateCacheFileEvent4.f51827g;
                    ejVar4.f212721a = 27;
                    ejVar4.f212722b = 2;
                    ejVar4.f212723c = str;
                    localCheckResUpdateCacheFileEvent4.e();
                    s0Var.O3(str7);
                    break;
                default:
                    switch (itemId) {
                        case 210:
                            jy4.e eVarN36 = s0Var.N3();
                            str = eVarN36 != null ? eVarN36.E : null;
                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent2 = new CheckResUpdateCacheFileEvent();
                            s2 s2Var2 = checkResUpdateCacheFileEvent2.f51400g;
                            s2Var2.f214046a = 62;
                            s2Var2.f214047b = 1;
                            s2Var2.f214048c = str;
                            checkResUpdateCacheFileEvent2.e();
                            s0Var.O3("apply success");
                            break;
                        case 211:
                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent3 = new CheckResUpdateCacheFileEvent();
                            s2 s2Var3 = checkResUpdateCacheFileEvent3.f51400g;
                            s2Var3.f214046a = 62;
                            s2Var3.f214047b = 2;
                            s2Var3.f214048c = null;
                            checkResUpdateCacheFileEvent3.e();
                            s0Var.O3("apply success");
                            break;
                        case 212:
                            jy4.e eVarN37 = s0Var.N3();
                            str = eVarN37 != null ? eVarN37.E : null;
                            String str8 = "current pardus template is " + com.tencent.mm.plugin.websearch.o1.a(5);
                            LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent5 = new LocalCheckResUpdateCacheFileEvent();
                            ej ejVar5 = localCheckResUpdateCacheFileEvent5.f51827g;
                            ejVar5.f212721a = 66;
                            ejVar5.f212722b = 1;
                            ejVar5.f212723c = str;
                            localCheckResUpdateCacheFileEvent5.e();
                            s0Var.O3(str8);
                            break;
                        case 213:
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachApplyToUIC", "applyToScanGoods", null);
                            jy4.e eVarN38 = s0Var.N3();
                            str = eVarN38 != null ? eVarN38.E : null;
                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent4 = new CheckResUpdateCacheFileEvent();
                            s2 s2Var4 = checkResUpdateCacheFileEvent4.f51400g;
                            s2Var4.f214046a = 64;
                            s2Var4.f214047b = 1;
                            s2Var4.f214048c = str;
                            checkResUpdateCacheFileEvent4.e();
                            s0Var.O3("apply success");
                            break;
                        default:
                            String str9 = "";
                            switch (itemId) {
                                case 218:
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachApplyToUIC", "applyToImageOcr", null);
                                    jy4.e eVarN39 = s0Var.N3();
                                    str = eVarN39 != null ? eVarN39.E : null;
                                    CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent5 = new CheckResUpdateCacheFileEvent();
                                    s2 s2Var5 = checkResUpdateCacheFileEvent5.f51400g;
                                    s2Var5.f214046a = 84;
                                    s2Var5.f214047b = 1;
                                    s2Var5.f214048c = str;
                                    checkResUpdateCacheFileEvent5.e();
                                    s0Var.O3("apply success");
                                    break;
                                case 219:
                                    s0Var.K3(87, 1);
                                    break;
                                case 220:
                                    jy4.e eVarN310 = s0Var.N3();
                                    str = eVarN310 != null ? eVarN310.E : null;
                                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent6 = new LocalCheckResUpdateCacheFileEvent();
                                    ej ejVar6 = localCheckResUpdateCacheFileEvent6.f51827g;
                                    ejVar6.f212721a = 86;
                                    ejVar6.f212722b = 2;
                                    ejVar6.f212723c = str;
                                    localCheckResUpdateCacheFileEvent6.e();
                                    s0Var.O3("apply to TextStatus");
                                    break;
                                case TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP /* 221 */:
                                    s0Var.K3(92, 1);
                                    break;
                                case 222:
                                    s0Var.K3(92, 2);
                                    break;
                                case 223:
                                    jy4.e eVarN311 = s0Var.N3();
                                    str = eVarN311 != null ? eVarN311.E : null;
                                    String str10 = "current ftshotsearch template is " + com.tencent.mm.plugin.websearch.o1.a(9);
                                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent7 = new LocalCheckResUpdateCacheFileEvent();
                                    ej ejVar7 = localCheckResUpdateCacheFileEvent7.f51827g;
                                    ejVar7.f212721a = 95;
                                    ejVar7.f212722b = 1;
                                    ejVar7.f212723c = str;
                                    localCheckResUpdateCacheFileEvent7.e();
                                    s0Var.O3(str10);
                                    break;
                                case 224:
                                    s0Var.J3(true);
                                    break;
                                case 225:
                                    s0Var.J3(false);
                                    break;
                                case com.tencent.mm.plugin.appbrand.jsapi.contact.j.CTRL_INDEX /* 226 */:
                                    s0Var.L3("");
                                    break;
                                case 227:
                                    s0Var.L3("wx9e221f7828fa7482");
                                    break;
                                case la.CTRL_INDEX /* 228 */:
                                    jy4.e eVarN312 = s0Var.N3();
                                    str = eVarN312 != null ? eVarN312.E : null;
                                    String str11 = "current emojisearch template is " + com.tencent.mm.plugin.websearch.o1.a(10);
                                    LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent8 = new LocalCheckResUpdateCacheFileEvent();
                                    ej ejVar8 = localCheckResUpdateCacheFileEvent8.f51827g;
                                    ejVar8.f212721a = 79;
                                    ejVar8.f212722b = 2;
                                    ejVar8.f212723c = str;
                                    localCheckResUpdateCacheFileEvent8.e();
                                    s0Var.O3(str11);
                                    break;
                                default:
                                    switch (itemId) {
                                        case x61.a1.CTRL_INDEX /* 230 */:
                                            s0Var.M3();
                                            break;
                                        case x61.z0.CTRL_INDEX /* 231 */:
                                            s0Var.L3("wx2f3fb5db9f226462");
                                            break;
                                        case x61.b0.CTRL_INDEX /* 232 */:
                                            s0Var.L3("wxe208ce76dfa39515");
                                            break;
                                        case 233:
                                            s0Var.I3();
                                            break;
                                        case 234:
                                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachApplyToUIC", "applyToSelectText", null);
                                            jy4.e eVarN313 = s0Var.N3();
                                            str = eVarN313 != null ? eVarN313.E : null;
                                            CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent6 = new CheckResUpdateCacheFileEvent();
                                            s2 s2Var6 = checkResUpdateCacheFileEvent6.f51400g;
                                            s2Var6.f214046a = 84;
                                            s2Var6.f214047b = 2;
                                            s2Var6.f214048c = str;
                                            checkResUpdateCacheFileEvent6.e();
                                            s0Var.O3("apply success");
                                            break;
                                        case 235:
                                            s0Var.L3("wxf337cbaa27790mb2");
                                            break;
                                        case i6.CTRL_INDEX /* 236 */:
                                            s0Var.L3("MagicAdPublicService");
                                            break;
                                        case 237:
                                            s0Var.L3("MagicBrandService");
                                            break;
                                        case 238:
                                            s0Var.L3("MagicAdBrandService");
                                            break;
                                        case 239:
                                            jy4.e eVarN314 = s0Var.N3();
                                            if (eVarN314 == null || (str2 = eVarN314.E) == null) {
                                                f0Var = null;
                                            } else {
                                                String strD = vj0.b.D();
                                                String str12 = strD + "runtime_package.zip";
                                                kotlin.jvm.internal.o.d(strD);
                                                try {
                                                    if (!w6.k(strD)) {
                                                        w6.v(strD);
                                                    }
                                                    String strConcat = strD.concat("runtime_package.zip");
                                                    w6.h(strConcat);
                                                    w6.c(str2, strConcat);
                                                } catch (Exception e16) {
                                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachApplyToUIC", "performFileOperation error: " + e16.getMessage(), null);
                                                    z16 = false;
                                                }
                                                if (z16) {
                                                    z2.o(s0Var.getContext(), str12);
                                                    w6.h(str12);
                                                }
                                                if (z16) {
                                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachApplyToUIC", "applyToXWebRuntime success", null);
                                                } else {
                                                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.File.AppAttachApplyToUIC", "applyToXWebRuntime failed", null);
                                                }
                                                f0Var = f0Var2;
                                            }
                                            if (f0Var == null) {
                                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.File.AppAttachApplyToUIC", "applyToXWebRuntime, no attach info", null);
                                                break;
                                            }
                                            break;
                                        case 240:
                                            s0Var.L3("MagicFinderCard");
                                            break;
                                        case 241:
                                            s0Var.L3("MagicSclNativeDemo");
                                            break;
                                        case 242:
                                            s0Var.L3("MagicAdPlayableBasic");
                                            break;
                                        case 243:
                                            s0Var.L3("MagicGameLoading");
                                            break;
                                        case 244:
                                            s0Var.L3(null);
                                            s0Var.M3();
                                            break;
                                        case 245:
                                            s0Var.L3("MagicEmojiCocos");
                                            break;
                                        case 246:
                                            s0Var.L3("MagicNewAdPlayableBasic");
                                            break;
                                        case 247:
                                            s0Var.L3("MagicEcsKFDynamicCard");
                                            break;
                                        case 248:
                                            s0Var.L3("MagicEcsTimeline");
                                            break;
                                        case mc.CTRL_INDEX /* 249 */:
                                            s0Var.L3("MagicEcsPublicService");
                                            break;
                                        case 250:
                                            s0Var.L3("MagicBrushDemo");
                                            break;
                                        case 251:
                                            StringBuilder sb6 = new StringBuilder();
                                            sb6.append(((t6) ((j4) bv4.n0.c(j4.class))).ga());
                                            sb6.append("mbpkgs/");
                                            jy4.e eVarN315 = s0Var.N3();
                                            if (eVarN315 == null || (str3 = eVarN315.f284747v) == null) {
                                                str3 = "";
                                            }
                                            sb6.append(str3);
                                            if (!w6.h(sb6.toString())) {
                                                s0Var.O3("No debug pkg found");
                                                break;
                                            } else {
                                                jy4.e eVarN316 = s0Var.N3();
                                                if (eVarN316 != null && (str4 = eVarN316.f284747v) != null) {
                                                    str9 = str4;
                                                }
                                                ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).aa(wk5.n0.n0(str9, '.', null, 2, null));
                                                s0Var.O3("Done");
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
            }
        } else {
            jy4.e eVarN317 = s0Var.N3();
            str = eVarN317 != null ? eVarN317.E : null;
            LocalCheckResUpdateCacheFileEvent localCheckResUpdateCacheFileEvent9 = new LocalCheckResUpdateCacheFileEvent();
            ej ejVar9 = localCheckResUpdateCacheFileEvent9.f51827g;
            ejVar9.f212721a = 79;
            ejVar9.f212722b = 1;
            ejVar9.f212723c = str;
            localCheckResUpdateCacheFileEvent9.e();
            s0Var.O3("apply success");
            s0Var.I3();
        }
        return f0Var2;
    }
}
