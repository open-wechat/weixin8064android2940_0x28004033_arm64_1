package rg0;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class x implements CronetLogic.IGetHostIps {

    /* renamed from: a, reason: collision with root package name */
    public static x f345589a;

    @Override // com.tencent.mars.cdn.CronetLogic.IGetHostIps
    public String[] getNewDnsIps(String str) {
        if (!a3.q()) {
            m2.s("MMKernel.CoreNetwork", "current not it MM proc", null);
            return null;
        }
        m2.j("MMKernel.CoreNetwork", "try resolve host %s", str);
        ArrayList arrayList = new ArrayList();
        int iF = com.tencent.mm.network.n.f(str, false, arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        m2.j("MMKernel.CoreNetwork", "resolved dnstype %d iplist %s", Integer.valueOf(iF), Arrays.toString(strArr));
        return strArr;
    }
}
