package wt0;

import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final /* synthetic */ class b$$a implements v55.m0 {
    @Override // v55.m0
    public final Object a() {
        String strD = vj0.b.D();
        if (!strD.endsWith("/")) {
            strD = strD.concat("/");
        }
        String str = strD + "wxacache/";
        w6.v(str);
        return str;
    }
}
