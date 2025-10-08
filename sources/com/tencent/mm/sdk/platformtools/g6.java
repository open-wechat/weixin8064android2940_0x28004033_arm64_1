package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.api.TPPlayerFactory;

/* loaded from: classes6.dex */
public final class g6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f182092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f182093e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b6 f182094f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f182095g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f182096h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a6 f182097i;

    public g6(Context context, int i16, b6 b6Var, int i17, boolean z16, a6 a6Var) {
        this.f182092d = context;
        this.f182093e = i16;
        this.f182094f = b6Var;
        this.f182095g = i17;
        this.f182096h = z16;
        this.f182097i = a6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = this.f182096h;
        b6 b6Var = this.f182094f;
        Context context = this.f182092d;
        int i16 = this.f182095g;
        int i17 = this.f182093e;
        try {
            try {
                String string = context.getString(i17);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                h6 h6Var = h6.f182120a;
                if (h6.a(h6Var, i17)) {
                    m2.e("MicroMsg.PlaySoundNew", "play asset path:" + string + " hit rateControl, ignore this play request", null);
                    h6.b(h6Var, i17);
                    return;
                }
                m2.j("MicroMsg.PlaySoundNew", "play asset path:" + string + ", pathId:" + i17 + ", speakeron:" + b6Var + ", stream:" + i16 + ", looping:" + z16, null);
                ITPPlayer iTPPlayerCreateTPPlayer = TPPlayerFactory.createTPPlayer(context);
                if (iTPPlayerCreateTPPlayer == null) {
                    h6.b(h6Var, i17);
                    return;
                }
                iTPPlayerCreateTPPlayer.setDataSource(context.getAssets().openFd(string));
                if (b6Var != b6.f181989d && -1 == i16) {
                    iTPPlayerCreateTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, b6Var == b6.f181990e ? 3 : 8));
                } else if (i16 != -1) {
                    iTPPlayerCreateTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, i16));
                }
                iTPPlayerCreateTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildInt(419, 1));
                iTPPlayerCreateTPPlayer.setLoopback(z16);
                f6 f6Var = new f6(this.f182097i);
                iTPPlayerCreateTPPlayer.setOnPreparedListener(f6Var);
                iTPPlayerCreateTPPlayer.setOnInfoListener(f6Var);
                iTPPlayerCreateTPPlayer.setOnPlayerStateChangeListener(f6Var);
                iTPPlayerCreateTPPlayer.setOnCompletionListener(f6Var);
                iTPPlayerCreateTPPlayer.setOnErrorListener(f6Var);
                iTPPlayerCreateTPPlayer.prepareAsync();
                h6.b(h6Var, i17);
            } catch (Exception e16) {
                m2.n("MicroMsg.PlaySoundNew", e16, "", new Object[0]);
                h6.b(h6.f182120a, i17);
            }
        } catch (Throwable th6) {
            h6.b(h6.f182120a, i17);
            throw th6;
        }
    }
}
