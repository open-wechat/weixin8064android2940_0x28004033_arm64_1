package fi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;
import wq4.jp1;
import wq4.tz3;

/* loaded from: classes13.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229519e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f229520f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f229521g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f229522h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f229523i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, String str, int i16, JSONObject jSONObject, int i17, float f16) {
        super(0);
        this.f229518d = playTogetherVoiceRoomLinkMicView;
        this.f229519e = str;
        this.f229520f = i16;
        this.f229521g = jSONObject;
        this.f229522h = i17;
        this.f229523i = f16;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        FinderItem feedObject;
        jp1 liveInfo;
        tz3 tz3Var;
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229518d;
        xd2.p pVar = (xd2.p) playTogetherVoiceRoomLinkMicView.f115207f.get(this.f229519e);
        if (pVar != null) {
            pVar.f422740v = this.f229520f;
        }
        qa2.r rVar = qa2.r.f334077a;
        LinkedHashMap linkedHashMap = playTogetherVoiceRoomLinkMicView.f115207f;
        ug2.g0 g0Var = playTogetherVoiceRoomLinkMicView.f115210i;
        if (g0Var == null || (feedObject = g0Var.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (tz3Var = (tz3) liveInfo.getCustom(23)) == null || (str = tz3Var.f411178n) == null) {
            str = "";
        }
        LinkedList linkedListH = rVar.h(this.f229521g, (xd2.p) linkedHashMap.get(str), new d0(playTogetherVoiceRoomLinkMicView));
        playTogetherVoiceRoomLinkMicView.w();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = ((xd2.p) entry.getValue()).f422719a;
            if (str2 == null) {
                str2 = "";
            }
            PlayTogetherVoiceRoomLinkMicView.m(playTogetherVoiceRoomLinkMicView, str2, ((xd2.p) entry.getValue()).f422740v);
        }
        playTogetherVoiceRoomLinkMicView.f115216r = new l92.d(linkedListH, this.f229522h, this.f229523i);
        return oh5.f0.f319900a;
    }
}
