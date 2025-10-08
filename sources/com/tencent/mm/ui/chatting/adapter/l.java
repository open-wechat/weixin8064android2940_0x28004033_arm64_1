package com.tencent.mm.ui.chatting.adapter;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f186794d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Set set = cx4.a.f206760b;
        HashSet hashSet = new HashSet();
        hashSet.addAll(cx4.a.f206760b);
        if (!TextUtils.isEmpty("")) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject("").optJSONArray("noCompareTypes");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        int iOptInt = jSONArrayOptJSONArray.optInt(i16, -1);
                        if (iOptInt != -1) {
                            hashSet.add(Integer.valueOf(iOptInt));
                        }
                    }
                }
            } catch (Throwable th6) {
                m2.n("ChattingViewConfig", th6, "parse err", new Object[0]);
            }
        }
        cx4.a aVar = new cx4.a(hashSet);
        m2.j("MicroMsg.ChattingDataAdapterHelper", "viewConfig init:%s", aVar);
        return aVar;
    }
}
