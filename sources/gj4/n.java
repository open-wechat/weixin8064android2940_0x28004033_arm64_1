package gj4;

import android.os.Bundle;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f247468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f247469e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f247470f;

    public n(m mVar, Bundle bundle, String str) {
        this.f247470f = mVar;
        this.f247468d = bundle;
        this.f247469e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        y2 y2Var = new y2();
        HashMap map = new HashMap();
        y2Var.f247333a = map;
        Bundle bundle = this.f247468d;
        map.put("link", bundle.getString("link"));
        y2Var.f247333a.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        y2Var.f247333a.put("desc", bundle.getString("desc"));
        y2Var.f247333a.put("appid", bundle.getString("appid"));
        y2Var.f247559d = new JSONObject();
        y2Var.f247333a.put("img_url", bundle.getString("img_url"));
        y2Var.f247333a.put("use_update_jsapi_data", Boolean.valueOf(bundle.getBoolean("use_update_jsapi_data")));
        y2Var.f247557b = "call";
        y2Var.f247558c = "";
        y2Var.f247564i = this.f247469e;
        m mVar = this.f247470f;
        mVar.f247427e.add(y2Var);
        mVar.k();
    }
}
