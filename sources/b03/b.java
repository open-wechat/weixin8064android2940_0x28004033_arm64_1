package b03;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import wq4.ad2;
import wq4.jp1;
import wq4.ls1;
import wq4.ns1;
import wq4.ps1;
import wq4.th1;
import wq4.vq0;

/* loaded from: classes.dex */
public class b implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ Map f10563d;

    /* renamed from: e */
    public final /* synthetic */ String f10564e;

    /* renamed from: f */
    public final /* synthetic */ c f10565f;

    public b(c cVar, Map map, String str) {
        this.f10565f = cVar;
        this.f10563d = map;
        this.f10564e = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [b03.b] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.mm.plugin.lite.api.p] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws JSONException {
        c cVar;
        ad2 ad2Var;
        int i16;
        ?? r16 = this;
        Integer num = (Integer) obj;
        Integer num2 = (Integer) obj2;
        vq0 vq0Var = (vq0) obj4;
        c cVar2 = r16.f10565f;
        try {
            vq0Var.getList(1).size();
            try {
                if (num.intValue() == 0 && num2.intValue() == 0 && !vq0Var.getList(1).isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    ad2 ad2Var2 = (ad2) vq0Var.getList(1).get(0);
                    boolean zL0 = x8.L0(((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getList(6));
                    String str = r16.f10564e;
                    Map map = r16.f10563d;
                    if (zL0 && ((ps1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getCustom(7)) == null) {
                        map.put("ret", 0);
                        map.put("err_msg", "live mic info is empty");
                        map.put("requestId", str);
                    } else if (x8.L0(((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getList(6))) {
                        lf0.d dVar = new lf0.d();
                        dVar.e("headurl", ((FinderContact) ((th1) ((ps1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getCustom(7)).getCustom(3)).getCustom(0)).getHeadUrl());
                        dVar.e("nickname", ((FinderContact) ((th1) ((ps1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getCustom(7)).getCustom(3)).getCustom(0)).getNickname());
                        dVar.e("mictype", 2);
                        jSONArray.put(dVar);
                        map.put("micInfos", jSONArray);
                        map.put("ret", 0);
                        map.put("err_msg", "");
                        map.put("requestId", str);
                    } else {
                        int i17 = 0;
                        int i18 = 1;
                        while (i17 < ((ns1) ((jp1) ad2Var2.getCustom(i18)).getCustom(30)).getList(6).size()) {
                            try {
                                ls1 ls1Var = (ls1) ((ns1) ((jp1) ad2Var2.getCustom(1)).getCustom(30)).getList(6).get(i17);
                                if (ls1Var == null || ((th1) ls1Var.getCustom(0)) == null) {
                                    ad2Var = ad2Var2;
                                } else {
                                    ad2Var = ad2Var2;
                                    if (((FinderContact) ((th1) ls1Var.getCustom(0)).getCustom(0)) != null) {
                                        lf0.d dVar2 = new lf0.d();
                                        cVar = cVar2;
                                        try {
                                            dVar2.e("headurl", ((FinderContact) ((th1) ls1Var.getCustom(0)).getCustom(0)).getHeadUrl());
                                            dVar2.e("nickname", ((FinderContact) ((th1) ls1Var.getCustom(0)).getCustom(0)).getNickname());
                                            i16 = 1;
                                            dVar2.e("mictype", Integer.valueOf(ls1Var.getInteger(1)));
                                            jSONArray.put(dVar2);
                                        } catch (Exception e16) {
                                            e = e16;
                                            r16 = cVar;
                                            m2.n("LiteAppJsApiGetFinderLivePreviewMicCover", e, "getFinderLivePreviewMicCover fail", new Object[0]);
                                            r16.f134947f.a("Invalid input parameters");
                                            return null;
                                        }
                                    }
                                    i17++;
                                    i18 = i16;
                                    cVar2 = cVar;
                                    ad2Var2 = ad2Var;
                                }
                                cVar = cVar2;
                                i16 = 1;
                                i17++;
                                i18 = i16;
                                cVar2 = cVar;
                                ad2Var2 = ad2Var;
                            } catch (Exception e17) {
                                e = e17;
                                cVar = cVar2;
                                r16 = cVar;
                                m2.n("LiteAppJsApiGetFinderLivePreviewMicCover", e, "getFinderLivePreviewMicCover fail", new Object[0]);
                                r16.f134947f.a("Invalid input parameters");
                                return null;
                            }
                        }
                        cVar = cVar2;
                        map.put("micInfos", jSONArray);
                        map.put("ret", 0);
                        map.put("err_msg", "");
                        map.put("requestId", str);
                        c cVar3 = cVar;
                        cVar3.f134947f.c(map);
                        r16 = cVar3;
                    }
                    cVar = cVar2;
                    c cVar32 = cVar;
                    cVar32.f134947f.c(map);
                    r16 = cVar32;
                } else {
                    c cVar4 = cVar2;
                    cVar4.f134947f.a("Invalid input parameters Or live mic info is empty!");
                    r16 = cVar4;
                }
                return null;
            } catch (Exception e18) {
                e = e18;
            }
        } catch (Exception e19) {
            e = e19;
            r16 = cVar2;
        }
    }
}
