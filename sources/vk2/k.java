package vk2;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f383794a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f383795b;

    public k(String str, long j16) {
        this.f383794a = str;
        this.f383795b = j16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() throws JSONException {
        String str = this.f383794a;
        boolean z16 = str.length() == 0;
        long j16 = this.f383795b;
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "3");
            jSONObject.put("product", ah0.v.t(j16));
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            h0Var.xd(wk5.i0.r(string, ",", ";", false));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "7");
        jSONObject2.put("product", ah0.v.t(j16));
        jSONObject2.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str);
        yc2.h0 h0Var2 = (yc2.h0) bv4.n0.c(yc2.h0.class);
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        h0Var2.xd(wk5.i0.r(string2, ",", ";", false));
    }
}
