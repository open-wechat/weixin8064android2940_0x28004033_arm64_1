package ms0;

import com.tencent.mm.autogen.mmdata.rpt.MaasSdkResStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class k {
    public static final void a(MaasSdkResStruct maasSdkResStruct, boolean z16) {
        o.g(maasSdkResStruct, "<this>");
        maasSdkResStruct.f56142f = z16 ? 1 : 0;
        m2.j("MicroMsg.MaasSdkResReport", "reportResult: " + maasSdkResStruct.n(), null);
        maasSdkResStruct.k();
    }
}
