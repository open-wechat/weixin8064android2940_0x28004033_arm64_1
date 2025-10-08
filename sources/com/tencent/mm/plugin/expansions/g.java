package com.tencent.mm.plugin.expansions;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareReflectUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class g {
    public static List a(ClassLoader classLoader) throws IllegalAccessException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        Object obj = ShareReflectUtil.findField(classLoader, "pathList").get(classLoader);
        if (obj != null) {
            List list = (List) ShareReflectUtil.findField(obj, "nativeLibraryDirectories").get(obj);
            m2.j("MicroMsg.exp.Delivery", "dumpV23: nativeLibraryDirectories", null);
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        return arrayList;
    }
}
