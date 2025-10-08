package com.tencent.mm.xwebutil;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.api.TPOptionalParam;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static r f201492a;

    public static void a(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || !b(str) || !str2.equals(f201492a.f201498d)) {
            return;
        }
        try {
            r rVar = f201492a;
            eo.e eVar = rVar.f201504j;
            eo.c cVar = rVar.f201505k;
            if (eVar != null && cVar != null) {
                m2.j("XFilesAudioPlayerLogic", "finishPlay removeFocusListener", null);
                eo.d dVar = eVar.f222288b;
                if (dVar != null) {
                    eo.g gVar = (eo.g) dVar;
                    if (gVar.f222309c == cVar) {
                        gVar.f222309c = null;
                    }
                }
                eVar.a();
            }
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "finishPlay removeFocusListener error: " + th6.getMessage(), null);
            d("finishPlay error ", th6);
        }
        try {
            MMActivity mMActivityA = f201492a.a();
            WeakReference weakReference = f201492a.f201506l;
            BroadcastReceiver broadcastReceiver = weakReference == null ? null : (BroadcastReceiver) weakReference.get();
            if (mMActivityA != null && broadcastReceiver != null) {
                m2.j("XFilesAudioPlayerLogic", "finishPlay unregisterReceiver", null);
                mMActivityA.unregisterReceiver(broadcastReceiver);
            }
        } catch (Throwable th7) {
            m2.e("XFilesAudioPlayerLogic", "finishPlay unregisterReceiver error: " + th7.getMessage(), null);
            d("finishPlay error ", th7);
        }
        try {
            XWebAudioPlayerProgress xWebAudioPlayerProgressB = f201492a.b();
            if (xWebAudioPlayerProgressB != null) {
                m2.j("XFilesAudioPlayerLogic", "finishPlay releaseProgressBar", null);
                if (xWebAudioPlayerProgressB.f201437n != null) {
                    m2.j("XFilesAudioPlayerProgress", "stopTimer", null);
                    xWebAudioPlayerProgressB.f201437n.cancel(false);
                    xWebAudioPlayerProgressB.f201437n = null;
                }
                xWebAudioPlayerProgressB.f201436m = null;
                XWebAudioPlayerProgressBall xWebAudioPlayerProgressBall = xWebAudioPlayerProgressB.f201435i;
                if (xWebAudioPlayerProgressBall != null) {
                    xWebAudioPlayerProgressBall.setOperationCallback(null);
                }
            }
        } catch (Throwable th8) {
            m2.e("XFilesAudioPlayerLogic", "finishPlay releaseProgressBar error: " + th8.getMessage(), null);
            d("finishPlay error ", th8);
        }
        try {
            ITPPlayer iTPPlayer = f201492a.f201502h;
            if (iTPPlayer != null && iTPPlayer.getCurrentState() != 11) {
                m2.j("XFilesAudioPlayerLogic", "finishPlay releasePlayer", null);
                iTPPlayer.release();
            }
        } catch (Throwable th9) {
            m2.e("XFilesAudioPlayerLogic", "finishPlay releasePlayer error: " + th9.getMessage(), null);
            d("finishPlay error ", th9);
        }
        f201492a = null;
        m2.j("XFilesAudioPlayerLogic", "finishPlay complete, token = ".concat(str), null);
    }

    public static boolean b(String str) {
        r rVar;
        if (str == null || str.isEmpty() || (rVar = f201492a) == null) {
            return false;
        }
        if (str.equals(rVar.f201500f)) {
            return true;
        }
        m2.j("XFilesAudioPlayerLogic", "isCurrentParamsValid, token invalid, token in param = " + f201492a.f201500f + ", token = " + str, null);
        return false;
    }

    public static void c(String str, ValueCallback valueCallback, int i16, Context context, com.tencent.xweb.j jVar) {
        r rVar = f201492a;
        if (rVar != null) {
            if (rVar.f201508n) {
                m2.e("XFilesAudioPlayerLogic", "onReceiveValueProcess already reported ret, ignore", null);
                return;
            }
            rVar.f201508n = true;
        }
        com.tencent.xweb.n.r(str, -1, i16, context, jVar);
        if (valueCallback != null) {
            if (i16 != 0) {
                valueCallback.onReceiveValue(-102);
            } else {
                valueCallback.onReceiveValue(Integer.valueOf(i16));
            }
        }
    }

    public static void d(String str, Throwable th6) {
        r rVar = f201492a;
        if (rVar != null) {
            String str2 = rVar.f201499e;
            if (str2 == null) {
                str2 = "";
            }
            com.tencent.xweb.n.l("XFilesAudioPlayer_".concat(str2), -1, str, th6);
        }
    }

    public static boolean e(ITPPlayer iTPPlayer, String str, String str2, p pVar, com.tencent.xweb.i iVar, int i16) {
        try {
            if (pVar == null) {
                m2.e("XFilesAudioPlayerLogic", "tryPlayInner, playerListener invalid", null);
                return false;
            }
            pVar.f201490g = -1;
            if (iTPPlayer == null) {
                m2.e("XFilesAudioPlayerLogic", "tryPlayInner, tpPlayer is null", null);
                return false;
            }
            if (str != null && !str.isEmpty() && str2 != null && !str2.isEmpty()) {
                int currentState = iTPPlayer.getCurrentState();
                if (currentState == 1 || currentState == 2 || currentState == 9) {
                    m2.j("XFilesAudioPlayerLogic", "tryPlayInner need prepare, currentState = " + currentState + ", needSeekToMs = " + i16, null);
                    int iOrdinal = iVar.ordinal();
                    if (iOrdinal == 1) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner set tponly", null);
                        iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(202, 1L));
                    } else if (iOrdinal == 2) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner set tpfirst", null);
                        iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(202, 2L));
                    } else if (iOrdinal == 3) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner set sysonly", null);
                        iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(202, 3L));
                    } else if (iOrdinal == 4) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner set sysfirst", null);
                        iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(202, 4L));
                    }
                    if ("aac".equalsIgnoreCase(str2)) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner is aac, enable accurate duration", null);
                        iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildBoolean(144, true));
                    }
                    iTPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(TPOptionalID.OPTION_ID_BEFORE_INT_AUDIO_STREAM_TYPE, 3L));
                    iTPPlayer.setDataSource(str);
                    iTPPlayer.setLoopback(false);
                    iTPPlayer.setOnPreparedListener(pVar);
                    iTPPlayer.setOnInfoListener(pVar);
                    iTPPlayer.setOnPlayerStateChangeListener(pVar);
                    iTPPlayer.setOnCompletionListener(pVar);
                    iTPPlayer.setOnErrorListener(pVar);
                    pVar.f201490g = i16;
                    iTPPlayer.prepareAsync();
                } else {
                    if (i16 >= 0) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner, need seek to " + i16, null);
                        iTPPlayer.seekTo(i16);
                    } else if (currentState == 7) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner, now is complete, need seek to 0", null);
                        iTPPlayer.seekTo(0);
                    }
                    if (currentState != 5) {
                        m2.j("XFilesAudioPlayerLogic", "tryPlayInner, try start", null);
                        iTPPlayer.start();
                    }
                }
                return true;
            }
            m2.e("XFilesAudioPlayerLogic", "tryPlayInner, filePath is empty", null);
            return false;
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "tryPlayInner error: " + th6.getMessage(), null);
            d("tryPlayInner error ", th6);
            return false;
        }
    }
}
