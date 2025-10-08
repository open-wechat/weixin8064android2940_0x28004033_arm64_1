package dv0;

import com.tencent.mm.modelmulti.SourceImgInfo;

/* loaded from: classes3.dex */
public final class w1 {
    public w1(kotlin.jvm.internal.i iVar) {
    }

    public final SourceImgInfo a(un4.j jVar) {
        if (jVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceImgInfo", "from, msgSourceImgInfo is null", null);
            return null;
        }
        String strM = jVar.m();
        if (strM != null) {
            return new SourceImgInfo(strM, jVar.k());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceImgInfo", "from, ImgSourceUrl is null", null);
        return null;
    }
}
