package gu0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import mn0.i;
import on0.f;
import rj.j;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    public static final j f256093f = new i(100);

    /* renamed from: a, reason: collision with root package name */
    public String f256094a;

    /* renamed from: b, reason: collision with root package name */
    public String f256095b;

    /* renamed from: c, reason: collision with root package name */
    public String f256096c;

    /* renamed from: d, reason: collision with root package name */
    public String f256097d;

    /* renamed from: e, reason: collision with root package name */
    public String f256098e;

    public static final a a(String str) {
        if (x8.K0(str)) {
            m2.e("MicroMsg.BrandQALogic", "empty xml to parse", null);
            return null;
        }
        int iIndexOf = str.indexOf("<qamsg");
        if (iIndexOf > 0) {
            str = str.substring(iIndexOf);
        }
        int iHashCode = str.hashCode();
        j jVar = f256093f;
        a aVar = (a) ((f) jVar).get(Integer.valueOf(iHashCode));
        if (aVar != null) {
            return aVar;
        }
        Map mapC = da.c(str, "qamsg", null);
        if (mapC == null) {
            m2.e("MicroMsg.BrandQALogic", "parse msg failed", null);
            return null;
        }
        try {
            a aVar2 = new a();
            aVar2.f256094a = (String) mapC.get(".qamsg.$fromUser");
            aVar2.f256095b = (String) mapC.get(".qamsg.$fromNickname");
            aVar2.f256096c = (String) mapC.get(".qamsg.question.content");
            aVar2.f256097d = (String) mapC.get(".qamsg.answer.content");
            aVar2.f256098e = (String) mapC.get(".qamsg.answer1.content");
            ((f) jVar).j(Integer.valueOf(iHashCode), aVar2);
            return aVar2;
        } catch (Exception e16) {
            m2.e("MicroMsg.BrandQALogic", "parse qamessage xml failed", null);
            m2.n("MicroMsg.BrandQALogic", e16, "", new Object[0]);
            return null;
        }
    }
}
