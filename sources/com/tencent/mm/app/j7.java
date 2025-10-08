package com.tencent.mm.app;

import android.content.Context;
import android.text.SpannableString;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class j7 implements com.tencent.mm.contact.j {

    /* renamed from: a, reason: collision with root package name */
    public final Map f50889a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Map f50890b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f50891c;

    public j7(Context context) {
        this.f50891c = context;
    }

    public String a(String str) {
        Map map = this.f50889a;
        if (!((HashMap) map).containsKey(str)) {
            return null;
        }
        int iIntValue = ((Integer) ((HashMap) map).get(str)).intValue();
        Context context = this.f50891c;
        String string = context.getString(iIntValue);
        return com.tencent.mm.storage.d3.z4(str) ? com.tencent.mm.plugin.profile.w0.c(context, "weixin", new SpannableString(string)).toString() : string;
    }
}
