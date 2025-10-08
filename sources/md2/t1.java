package md2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;

/* loaded from: classes.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f304198d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f304199e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(BaseFinderFeed baseFinderFeed, String str) {
        super(1);
        this.f304198d = baseFinderFeed;
        this.f304199e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        List list = (List) obj;
        JSONObject jSONObject = new JSONObject();
        String strSubstring = "";
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                strSubstring = strSubstring + ((String) it.next()) + ';';
            }
        }
        if (wk5.i0.m(strSubstring, ";", false, 2, null)) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        }
        jSONObject.put("share_username", strSubstring);
        cc5.a aVar = cc5.a.f22923a;
        BaseFinderFeed baseFinderFeed = this.f304198d;
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        aVar.a(String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null), String.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId()), baseFinderFeed.getFeedObject().getFeedObject().getUsername(), this.f304199e, "1", "0", (128 & 64) != 0 ? null : jSONObject, (128 & 128) != 0 ? "" : null);
        return oh5.f0.f319900a;
    }
}
