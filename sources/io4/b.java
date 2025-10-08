package io4;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.f;
import ho4.i0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f271769d;

    public b(i0 i0Var) {
        this.f271769d = i0Var;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i16) {
        boolean z16 = d.f271780o;
        i0 i0Var = this.f271769d;
        if (z16) {
            o.g(i0Var, "<this>");
            if (!((i0Var.f263801b & 2) == 2) && i16 == -3) {
                m2.s("MicroMsg.AFS.AudioFocusManagerImpl", "genAudioFocusRequest: intercept AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK call", null);
                return;
            }
        }
        if (d.f271779n) {
            d dVar = d.f271772d;
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChangeOld: " + i0Var + ", " + i16, null);
            ConcurrentHashMap concurrentHashMap = d.f271776h;
            e eVar = (e) concurrentHashMap.get(i0Var);
            if (eVar == null) {
                m2.s("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChangeOld: " + i0Var + " not contains in sessionMap", null);
                return;
            }
            f fVar = eVar.f271787f;
            if (i16 == -3) {
                m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChangeOld: " + eVar + " dispatch onPause can duck", null);
                if (fVar != null) {
                    fVar.k(true);
                }
                dVar.l(eVar, false, false);
                return;
            }
            if (i16 == -2) {
                m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChangeOld: " + eVar + " dispatch onPause", null);
                if (fVar != null) {
                    fVar.k(false);
                }
                dVar.l(eVar, false, false);
                return;
            }
            if (i16 == -1) {
                m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChangeOld: " + eVar + " dispatch onStop", null);
                if (fVar != null) {
                    fVar.onStop();
                }
                concurrentHashMap.remove(i0Var);
                dVar.b(i0Var);
                dVar.l(eVar, false, false);
                return;
            }
            if (i16 != 1) {
                m2.s("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChangeOld: un expected focusChange value " + i16, null);
                return;
            }
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChangeOld: " + eVar + " dispatch onResume", null);
            if (fVar != null) {
                fVar.onResume();
            }
            dVar.l(eVar, true, true);
            return;
        }
        d dVar2 = d.f271772d;
        m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChange: " + i0Var + ", " + i16, null);
        ConcurrentHashMap concurrentHashMap2 = d.f271776h;
        e eVar2 = (e) concurrentHashMap2.get(i0Var);
        if (eVar2 == null) {
            m2.s("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChange: " + i0Var + " not contains in sessionMap", null);
            return;
        }
        f fVar2 = eVar2.f271787f;
        if (i16 == -3) {
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChange: " + eVar2 + " dispatch onPause can duck", null);
            dVar2.l(eVar2, false, false);
            if (fVar2 != null) {
                fVar2.k(true);
                return;
            }
            return;
        }
        if (i16 == -2) {
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChange: " + eVar2 + " dispatch onPause", null);
            dVar2.l(eVar2, false, false);
            if (fVar2 != null) {
                fVar2.k(false);
                return;
            }
            return;
        }
        if (i16 == -1) {
            m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChange: " + eVar2 + " dispatch onStop", null);
            concurrentHashMap2.remove(i0Var);
            dVar2.b(i0Var);
            dVar2.l(eVar2, false, false);
            if (fVar2 != null) {
                fVar2.onStop();
                return;
            }
            return;
        }
        if (i16 != 1) {
            m2.s("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChange: un expected focusChange value " + i16, null);
            return;
        }
        m2.j("MicroMsg.AFS.AudioFocusManagerImpl", "onAudioFocusChange: " + eVar2 + " dispatch onResume", null);
        dVar2.l(eVar2, true, true);
        if (fVar2 != null) {
            fVar2.onResume();
        }
    }
}
