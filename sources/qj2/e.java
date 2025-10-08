package qj2;

import android.util.Base64;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.view.dk;
import com.tencent.mm.plugin.finder.view.wj;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e64.j0;
import e64.s1;
import e64.t;
import kotlin.jvm.internal.o;
import s44.o0;
import s44.r0;
import y45.r;

/* loaded from: classes9.dex */
public class e implements r0 {
    @Override // s44.r0
    public o0 N6(String str) {
        return new d(str, "Finder.TextStatusProvider");
    }

    @Override // s44.r0
    public r Td(String str, FrameLayout container, j0 jumpInfo, t pullDownParam) {
        o.g(container, "container");
        o.g(jumpInfo, "jumpInfo");
        o.g(pullDownParam, "pullDownParam");
        FinderObject finderObject = new FinderObject();
        m2.j("Finder.TextStatusProvider", "createPullDownView() called with: sourceId = " + str + ", container = " + container + ", jumpInfo = " + jumpInfo + ", pullDownParam = " + pullDownParam + " busiBuf.isNullOrNil::" + x8.K0(jumpInfo.f219191f), null);
        boolean z16 = false;
        if (x8.K0(jumpInfo.f219191f)) {
            finderObject = b(Base64.decode(jumpInfo.f219192g, 0));
        } else {
            finderObject.parseFrom(Base64.decode(jumpInfo.f219191f, 0));
        }
        FinderObject finderObject2 = finderObject;
        FinderObjectDesc objectDesc = finderObject2.getObjectDesc();
        if (objectDesc != null && objectDesc.getMediaType() == 2) {
            z16 = true;
        }
        return z16 ? new wj(str, container, jumpInfo, pullDownParam, finderObject2) : new dk(str, container, jumpInfo, pullDownParam, finderObject2);
    }

    public FinderObject b(byte[] bArr) {
        FinderObject finderObject = new FinderObject();
        if (bArr != null) {
            s1 s1Var = new s1();
            s1Var.parseFrom(bArr);
            finderObject.setId(s1Var.f219336d);
            finderObject.setObjectNonceId(s1Var.f219337e);
        }
        return finderObject;
    }

    @Override // s44.r0
    public void release() {
    }
}
