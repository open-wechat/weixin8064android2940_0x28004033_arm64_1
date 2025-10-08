package fi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import java.util.LinkedHashMap;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229526e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f229527f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView, String str, int i16) {
        super(0);
        this.f229525d = playTogetherVoiceRoomLinkMicView;
        this.f229526e = str;
        this.f229527f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = this.f229525d;
        LinkedHashMap linkedHashMap = playTogetherVoiceRoomLinkMicView.f115207f;
        String str = this.f229526e;
        xd2.p pVar = (xd2.p) linkedHashMap.get(str);
        if (pVar != null) {
            int i16 = pVar.f422740v;
            int i17 = this.f229527f;
            if (i16 != i17) {
                pVar.f422740v = i17;
                playTogetherVoiceRoomLinkMicView.w();
                PlayTogetherVoiceRoomLinkMicView.m(playTogetherVoiceRoomLinkMicView, str, i17);
            }
        }
        return oh5.f0.f319900a;
    }
}
