package d84;

import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPAudioMixTts;
import com.tencent.mm.plugin.ting.platform.player.tts.extension.TingTPHearingAid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import y64.f0;

/* loaded from: classes9.dex */
public final class j implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f209033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f209034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f209035f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f209036g;

    public j(q qVar, long j16, float f16, long j17) {
        this.f209033d = qVar;
        this.f209034e = j16;
        this.f209035f = f16;
        this.f209036g = j17;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public final void onPrepared(ITPPlayer iTPPlayer) {
        q qVar = this.f209033d;
        qVar.f209063l = true;
        if (qVar.f209061j || qVar.f209062k) {
            m2.j(qVar.f209070s, "has call stop " + qVar.f209061j + ", has call pause " + qVar.f209062k, null);
            return;
        }
        if (!qVar.f209058g) {
            long j16 = this.f209034e;
            if (j16 > 0 && j16 < ((f0) qVar.f209053b).getDurationMs()) {
                qVar.seek(j16);
            }
            qVar.d(this.f209035f);
            qVar.f209058g = true;
        }
        int propertyLong = (int) ((f0) qVar.f209053b).getPropertyLong(103);
        int propertyLong2 = (int) ((f0) qVar.f209053b).getPropertyLong(105);
        if (qVar.f209074w != null || qVar.f209073v != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            TingTPAudioMixTts tingTPAudioMixTts = qVar.f209073v;
            boolean zBooleanValue = tingTPAudioMixTts != null ? Boolean.valueOf(tingTPAudioMixTts.setupMetaInfo(propertyLong, propertyLong2)).booleanValue() : false;
            TingTPHearingAid tingTPHearingAid = qVar.f209074w;
            if (tingTPHearingAid != null) {
                zBooleanValue = Boolean.valueOf(tingTPHearingAid.setupMetaInfo(propertyLong, propertyLong2)).booleanValue();
            }
            if (zBooleanValue) {
                ((f0) qVar.f209053b).setOnAudioProcessFrameOutputListener(qVar.f209075x);
            }
            m2.j(qVar.f209070s, "initPostProcess ret: " + zBooleanValue + ", cost " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        }
        di5.l lVar = qVar.f209071t;
        if (lVar != null) {
            lVar.invoke(qVar);
        }
        m2.j(qVar.f209070s, "Ting-Trace-Time-Native, onPrepared callback isPreload " + qVar.f209067p + ", hasCallPlay " + qVar.f209064m + ", cost: " + (System.currentTimeMillis() - this.f209036g), null);
        if (!qVar.f209067p || qVar.f209064m) {
            ((f0) qVar.f209053b).start();
        }
    }
}
