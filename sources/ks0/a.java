package ks0;

import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.Map;
import oh5.l;
import ph5.c1;

/* loaded from: classes6.dex */
public final class a implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f293844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f293845b;

    public a(AudioCacheInfo audioCacheInfo, String str) {
        this.f293844a = audioCacheInfo;
        this.f293845b = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        return c1.j(new l("REPORT_KEY_DYNAMIC_PARAM_AUDIOINFO", this.f293844a), new l("REPORT_KEY_DYNAMIC_PARAM_SOURCEPAGE", this.f293845b));
    }
}
