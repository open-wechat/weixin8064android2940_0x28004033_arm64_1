package m04;

import android.app.Activity;
import b45.u5;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import wq4.q84;

/* loaded from: classes4.dex */
public final class z0 {
    public z0(kotlin.jvm.internal.i iVar) {
    }

    public final int[] a(List items) {
        SnsMethodCalculate.markStartTimeMs("array2int", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$Companion");
        kotlin.jvm.internal.o.g(items, "items");
        int[] iArr = new int[items.size()];
        int size = items.size();
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = ((Number) items.get(i16)).intValue();
        }
        SnsMethodCalculate.markEndTimeMs("array2int", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$Companion");
        return iArr;
    }

    public final oh5.l b(q84 media, String snsLoacalId) {
        String strO;
        String str;
        SnsMethodCalculate.markStartTimeMs("getVideoQuickSharedPath", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$Companion");
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(snsLoacalId, "snsLoacalId");
        String strD = f6.d(l4.ga(), media.f408099d);
        kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
        if (w6.k(strD + pw3.x0.a0(media))) {
            strO = strD + pw3.x0.a0(media);
            str = strD + pw3.x0.c0(media);
        } else {
            String strQ = d7.q(media);
            strO = d7.o(snsLoacalId, media);
            str = strQ;
        }
        if (!w6.k(strO)) {
            strO = d7.m(snsLoacalId);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ShareSheet", "shareSendVideo get relocated video path: " + strO, null);
        }
        oh5.l lVar = new oh5.l(str, strO);
        SnsMethodCalculate.markEndTimeMs("getVideoQuickSharedPath", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$Companion");
        return lVar;
    }

    public final void c(Activity activity, String toUsers, String str, q84 media, String snsLoacalId) {
        SnsMethodCalculate.markStartTimeMs("shareSendVideo", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$Companion");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(toUsers, "toUsers");
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(snsLoacalId, "snsLoacalId");
        oh5.l lVarB = b(media, snsLoacalId);
        String str2 = (String) lVarB.f319908e;
        String str3 = (String) lVarB.f319907d;
        String str4 = "MicroMsg.ShareSheet";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareSheet", "shareSendVideo >> " + snsLoacalId + " fullPath: " + str2 + ", imagePath: " + str3, null);
        boolean z16 = true;
        if (!(str2 == null || str2.length() == 0)) {
            if (str3 != null && str3.length() != 0) {
                z16 = false;
            }
            if (!z16 && w6.k(str2) && w6.k(str3)) {
                ArrayList<String> arrayListP1 = x8.P1((String[]) new wk5.t(",").e(toUsers, 0).toArray(new String[0]));
                kotlin.jvm.internal.o.f(arrayListP1, "stringsToList(...)");
                int iU = pw3.x0.U(str2);
                for (String str5 : arrayListP1) {
                    com.tencent.mm.sdk.platformtools.m2.j(str4, "send sight to %s, videopath %s, thumbpath %s duration %d", str5, str2, str3, Integer.valueOf(iU));
                    ((u5) p53.s1.a()).Na(activity, str5, str2, str3, 62, iU, false, false, "", null);
                    ((u5) p53.s1.a()).ma(str, str5);
                    str2 = str2;
                    str4 = str4;
                    str3 = str3;
                }
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).da(snsLoacalId);
                com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
                SnsMethodCalculate.markEndTimeMs("shareSendVideo", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$Companion");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareSheet", "shareSendVideo file is error >> " + str2 + ", " + str3, null);
        if (j4.e()) {
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.ihu), null, activity, null, null);
        }
        SnsMethodCalculate.markEndTimeMs("shareSendVideo", "com.tencent.mm.plugin.sns.ui.sheet.ShareSheet$Companion");
    }
}
