package rl2;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import lf0.d;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f346849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VideoTransPara f346850e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, VideoTransPara videoTransPara) {
        super(1);
        this.f346849d = i16;
        this.f346850e = videoTransPara;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d it = (d) obj;
        o.g(it, "it");
        JSONObject jSONObject = it.f298018a;
        if (jSONObject.optInt("count", -1) == this.f346849d) {
            int iOptInt = jSONObject.optInt("width", 0);
            int iOptInt2 = jSONObject.optInt("height", 0);
            int iOptInt3 = jSONObject.optInt(V2TXJSAdapterConstants.PUSHER_KEY_FPS, 0);
            if (iOptInt > 0 && iOptInt2 > 0 && iOptInt3 > 0) {
                m2.j("Finder.FinderVideoEditorConfig", "change width:" + iOptInt + " height:" + iOptInt2 + " fps:" + iOptInt3, null);
                VideoTransPara videoTransPara = this.f346850e;
                videoTransPara.f66753d = iOptInt;
                videoTransPara.f66754e = iOptInt2;
                videoTransPara.f66755f = iOptInt3;
            }
        }
        return f0.f319900a;
    }
}
