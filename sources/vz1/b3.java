package vz1;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.AppBrandData;
import com.tencent.mm.sendtowework.FileData;
import com.tencent.mm.sendtowework.ImgData;
import com.tencent.mm.sendtowework.LinkData;
import com.tencent.mm.sendtowework.LocationData;
import com.tencent.mm.sendtowework.TextData;
import com.tencent.mm.sendtowework.VideoData;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import wq4.il0;
import wq4.lm0;
import wq4.tl0;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class b3 {
    public static final void a(Intent intent, LocationData locationData) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (locationData == null) {
            return;
        }
        intent.putExtra("content_type_forward_to_wework", 6);
        intent.putExtra("Select_Data_Send_To_WeWork", locationData);
    }

    public static final void b(Intent intent, d2 d2Var) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(intent, "intent");
        if ((d2Var != null ? d2Var.field_favProto : null) == null || x8.L0(d2Var.field_favProto.f410838f)) {
            return;
        }
        zk0 zk0VarG = o1.G(d2Var);
        kotlin.jvm.internal.o.f(zk0VarG, "getFirstDataItem(...)");
        String strX = o1.x(zk0VarG);
        if (w6.k(strX)) {
            VideoData videoData = new VideoData(w6.i(strX, false));
            intent.putExtra("content_type_forward_to_wework", 3);
            intent.putExtra("Select_Data_Send_To_WeWork", videoData);
        }
    }

    public static final void c(Intent intent, d2 d2Var) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (d2Var == null) {
            return;
        }
        int i16 = d2Var.field_type;
        if (i16 == 1) {
            String str = d2Var.field_favProto.f410848s;
            if (str == null) {
                return;
            }
            TextData textData = new TextData(str);
            intent.putExtra("content_type_forward_to_wework", 1);
            intent.putExtra("Select_Data_Send_To_WeWork", textData);
            return;
        }
        if (i16 == 2) {
            tl0 tl0Var = d2Var.field_favProto;
            if (tl0Var == null || x8.L0(tl0Var.f410838f)) {
                return;
            }
            zk0 zk0VarG = o1.G(d2Var);
            kotlin.jvm.internal.o.f(zk0VarG, "getFirstDataItem(...)");
            String strX = o1.x(zk0VarG);
            if (w6.k(strX)) {
                ImgData imgData = new ImgData(w6.i(strX, false));
                intent.putExtra("content_type_forward_to_wework", 2);
                intent.putExtra("Select_Data_Send_To_WeWork", imgData);
                return;
            }
            return;
        }
        switch (i16) {
            case 4:
                b(intent, d2Var);
                return;
            case 5:
                lm0 lm0Var = d2Var.field_favProto.f410842m;
                if (lm0Var == null) {
                    return;
                }
                LinkData linkData = new LinkData(TextUtils.isEmpty(lm0Var.f404222h) ? d2Var.field_favProto.f410836d.f395721y : lm0Var.f404222h, lm0Var.f404218d, lm0Var.f404220f, lm0Var.f404224m);
                intent.putExtra("content_type_forward_to_wework", 7);
                intent.putExtra("Select_Data_Send_To_WeWork", linkData);
                return;
            case 6:
                tl0 tl0Var2 = d2Var.field_favProto;
                il0 il0Var = tl0Var2 != null ? tl0Var2.f410840h : null;
                if (il0Var == null) {
                    return;
                }
                a(intent, new LocationData(il0Var.f401695o, il0Var.f401693m, Double.valueOf(il0Var.f401687d), Double.valueOf(il0Var.f401689f), Double.valueOf(il0Var.f401691h)));
                return;
            case 7:
                break;
            case 8:
                tl0 tl0Var3 = d2Var.field_favProto;
                if (tl0Var3 == null) {
                    return;
                }
                zk0 zk0Var = (zk0) tl0Var3.f410838f.get(0);
                FileData fileData = new FileData(w6.i(o1.x(zk0Var), false), Long.valueOf(zk0Var.R), zk0Var.f416077d);
                intent.putExtra("content_type_forward_to_wework", 4);
                intent.putExtra("Select_Data_Send_To_WeWork", fileData);
                return;
            default:
                switch (i16) {
                    case 18:
                        intent.putExtra("content_type_forward_to_wework", 13);
                        break;
                    case 19:
                        tl0 tl0Var4 = d2Var.field_favProto;
                        wk0 wk0Var = tl0Var4 != null ? tl0Var4.I : null;
                        if (wk0Var != null) {
                            AppBrandData appBrandData = new AppBrandData(wk0Var.f413500d, wk0Var.f413505i, wk0Var.f413503g, w6.i(o1.U((zk0) tl0Var4.f410838f.getFirst()), false), wk0Var.f413506m, d2Var.field_favProto.f410846q, Integer.valueOf(wk0Var.f413504h));
                            intent.putExtra("content_type_forward_to_wework", 5);
                            intent.putExtra("Select_Data_Send_To_WeWork", appBrandData);
                            break;
                        }
                        break;
                    case 20:
                        break;
                    case 21:
                        break;
                    default:
                        intent.putExtra("content_type_forward_to_wework", -1);
                        break;
                }
                return;
        }
        intent.putExtra("content_type_forward_to_wework", 11);
    }
}
