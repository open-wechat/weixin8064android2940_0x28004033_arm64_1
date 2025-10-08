package pz4;

/* loaded from: classes7.dex */
public abstract class m {
    public static final ju0.r a(qn4.c cVar) {
        String string;
        String version;
        String appName;
        kotlin.jvm.internal.o.g(cVar, "<this>");
        ju0.r rVar = new ju0.r();
        bn4.b bVarM = cVar.m();
        String str = "";
        if (bVarM == null || (string = bVarM.getString(bVarM.f437858d + 0)) == null) {
            string = "";
        }
        rVar.f284259a = string;
        qn4.b bVarK = cVar.k();
        if (bVarK == null || (version = bVarK.getVersion()) == null) {
            version = "";
        }
        rVar.f284260b = version;
        qn4.b bVarK2 = cVar.k();
        if (bVarK2 != null && (appName = bVarK2.getAppName()) != null) {
            str = appName;
        }
        rVar.f284261c = str;
        return rVar;
    }

    public static final ju0.s b(qn4.c cVar) {
        String string;
        ym4.f fVar;
        String string2;
        kotlin.jvm.internal.o.g(cVar, "<this>");
        ju0.s sVar = new ju0.s();
        bn4.b bVarM = cVar.m();
        String str = "";
        if (bVarM == null || (string = bVarM.getString(bVarM.f17155e + 11)) == null) {
            string = "";
        }
        sVar.f284264c = string;
        bn4.b bVarM2 = cVar.m();
        if (bVarM2 != null && (string2 = bVarM2.getString(bVarM2.f437858d + 9)) != null) {
            str = string2;
        }
        sVar.f284262a = str;
        bn4.b bVarM3 = cVar.m();
        sVar.f284263b = (bVarM3 == null || (fVar = (ym4.f) bVarM3.getCustom(bVarM3.f17155e + 25)) == null) ? -1 : fVar.r();
        return sVar;
    }
}
