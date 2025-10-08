package dq2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import cq2.d2;

/* loaded from: classes10.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    public c f215473c;

    /* renamed from: a, reason: collision with root package name */
    public int f215471a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f215472b = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f215474d = false;

    public static e a(c cVar) {
        e eVar = new e();
        eVar.f215473c = cVar;
        int i16 = cVar.f215465a;
        if (i16 == 0) {
            eVar.f215471a = 0;
        } else if (i16 == 2002) {
            eVar.f215471a = 1;
        } else if (i16 == 2007 || i16 == 10308 || i16 == 2004 || i16 == 2005 || i16 == 2009 || i16 == 2010) {
            eVar.f215471a = 2;
            a3.f181960a.getString(R.string.jiv);
            int i17 = cVar.f215465a;
            if (i17 == 10308) {
                a3.f181960a.getString(R.string.jiw);
            } else if (i17 == 2007) {
                d2.IML.f205294f = true;
                eVar.f215474d = true;
            } else if (i17 == 2005) {
                a3.f181960a.getString(R.string.jiz);
            }
        }
        return eVar;
    }
}
