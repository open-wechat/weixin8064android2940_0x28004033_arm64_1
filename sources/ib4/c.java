package ib4;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.c40;
import wq4.wa6;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f269216a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f269217b = r4.H("MicroMsg.VideoCompositionExportConfig");

    /* JADX WARN: Removed duplicated region for block: B:52:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l a(wq4.c40 r15) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ib4.c.a(wq4.c40):oh5.l");
    }

    public final JSONArray b() {
        String strT = f269217b.t("PARALLEL_COUNT_HISTORY_DATA_V2", "");
        if (TextUtils.isEmpty(strT)) {
            return new JSONArray();
        }
        try {
            return new JSONArray(strT);
        } catch (Exception unused) {
            return new JSONArray();
        }
    }

    public final boolean c(c40 compositionInfo) {
        o.g(compositionInfo, "compositionInfo");
        LinkedList linkedList = compositionInfo.f396126d;
        return (linkedList.size() == 1 && ((wa6) linkedList.get(0)).f413247g - ((wa6) linkedList.get(0)).f413246f >= 30000 && compositionInfo.f396133n.f395297e.size() == 0) ? false : true;
    }

    public final JSONObject d(JSONObject jSONObject, int i16) throws JSONException {
        JSONObject jSONObjectPut = jSONObject.put("hit", i16);
        o.f(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
