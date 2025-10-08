package gg5;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes6.dex */
public class g3 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        com.tencent.xweb.m mVar;
        String[] strArr;
        String queryParameter = uri.getQueryParameter("set_force_use_office_reader");
        if (TextUtils.isEmpty(queryParameter)) {
            b1.g(context, "\u5f3a\u5236\u8bbe\u7f6eOfficeReader\u5931\u8d25\uff0c\u53c2\u6570\u4e3a\u7a7a", false);
            return wf5.a.a();
        }
        String[] strArrSplit = queryParameter.split("_");
        if (queryParameter.length() < 2) {
            b1.g(context, "\u5f3a\u5236\u8bbe\u7f6eOfficeReader\u5931\u8d25\uff0c\u53c2\u6570\u9519\u8bef", false);
            return wf5.a.a();
        }
        String str = strArrSplit[strArrSplit.length - 1];
        if ("yes".equalsIgnoreCase(str)) {
            mVar = com.tencent.xweb.m.yes;
        } else if ("no".equalsIgnoreCase(str)) {
            mVar = com.tencent.xweb.m.no;
        } else {
            if (!LiteAppCenter.FRAMEWORK_TYPE_NONE.equalsIgnoreCase(str)) {
                b1.g(context, "\u5f3a\u5236\u8bbe\u7f6eOfficeReader\u5931\u8d25\uff0c\u7c7b\u578b\u9519\u8bef", false);
                return wf5.a.a();
            }
            mVar = com.tencent.xweb.m.none;
        }
        if (strArrSplit.length == 2 && FlattProperty.PROC_ALL.equalsIgnoreCase(strArrSplit[0])) {
            strArr = com.tencent.xweb.n.f204329c;
        } else {
            String[] strArr2 = new String[strArrSplit.length - 1];
            for (int i16 = 0; i16 < strArrSplit.length - 1; i16++) {
                strArr2[i16] = strArrSplit[i16];
            }
            strArr = strArr2;
        }
        String strJ = com.tencent.xweb.t0.f204586a.j(strArr, mVar);
        if (strJ.isEmpty()) {
            b1.g(context, "\u5f3a\u5236\u8bbe\u7f6eOfficeReader\u5931\u8d25", false);
            return wf5.a.a();
        }
        b1.g(context, "\u683c\u5f0f:" + strJ + "\u5f3a\u5236OfficeReader\u72b6\u6001:" + mVar, false);
        return wf5.a.b();
    }
}
