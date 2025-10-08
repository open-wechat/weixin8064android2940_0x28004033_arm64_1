package df4;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import wq4.yw3;

/* loaded from: classes6.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final String a(FinderJumpInfo finderJumpInfo) {
        kotlin.jvm.internal.o.g(finderJumpInfo, "<this>");
        StringBuilder sb6 = new StringBuilder("appid:");
        yw3 lite_app_info = finderJumpInfo.getLite_app_info();
        sb6.append(lite_app_info != null ? lite_app_info.getString(0) : null);
        sb6.append(", query:");
        yw3 lite_app_info2 = finderJumpInfo.getLite_app_info();
        sb6.append(lite_app_info2 != null ? lite_app_info2.getString(2) : null);
        sb6.append(", path:");
        yw3 lite_app_info3 = finderJumpInfo.getLite_app_info();
        sb6.append(lite_app_info3 != null ? lite_app_info3.getString(1) : null);
        sb6.append(", default_url:");
        yw3 lite_app_info4 = finderJumpInfo.getLite_app_info();
        sb6.append(lite_app_info4 != null ? lite_app_info4.getString(3) : null);
        sb6.append(", ");
        return sb6.toString();
    }
}
