package vk2;

import android.content.Context;
import android.widget.EditText;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f383862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f383863b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f383864c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f383865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f383866e;

    public p(Context context, r rVar, long j16, EditText editText, String str) {
        this.f383862a = context;
        this.f383863b = rVar;
        this.f383864c = j16;
        this.f383865d = editText;
        this.f383866e = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) throws JSONException {
        Context context = this.f383862a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context).hideVKB();
        String str2 = this.f383866e;
        long j16 = this.f383864c;
        if (!z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "5");
            jSONObject.put("product", ah0.v.t(j16));
            jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str2);
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            h0Var.xd(wk5.i0.r(string, ",", ";", false));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "4");
        jSONObject2.put("product", ah0.v.t(j16));
        jSONObject2.put(FFmpegMetadataRetriever.METADATA_KEY_COMMENT, str2);
        yc2.h0 h0Var2 = (yc2.h0) bv4.n0.c(yc2.h0.class);
        String string2 = jSONObject2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        h0Var2.xd(wk5.i0.r(string2, ",", ";", false));
        di5.p pVar = this.f383863b.f383884p;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), this.f383865d.getText().toString());
        }
    }
}
