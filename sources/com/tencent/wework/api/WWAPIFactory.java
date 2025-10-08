package com.tencent.wework.api;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashSet;

/* loaded from: classes11.dex */
public abstract class WWAPIFactory {
    static {
        new HashSet<String>() { // from class: com.tencent.wework.api.WWAPIFactory.1
            {
                add("com.tencent.mm");
                add("com.tencent.wemeet.app");
            }
        };
    }

    public static IWWAPI a(Context context) {
        return TextUtils.equals(context.getPackageName(), "com.tencent.mm") ? new WWAPIImplLocal(context) : (TextUtils.equals(context.getPackageName(), "com.tencent.wemeet.app") || TextUtils.equals(context.getPackageName(), "com.tencent.voov")) ? new WWAPIImplMeeting(context) : new WWAPIImpl(context);
    }
}
