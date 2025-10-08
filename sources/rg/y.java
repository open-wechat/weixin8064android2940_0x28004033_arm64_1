package rg;

import android.media.AudioManager;
import android.media.AudioPlaybackConfiguration;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final y f345428d = new y();

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f345429e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f345430f;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f345429e = oh5.h.b(iVar, v.f345413d);
        f345430f = oh5.h.b(iVar, u.f345404d);
    }

    public final Object a(String str, String str2) {
        try {
            if (wk5.n0.A(str, str2, false, 2, null)) {
                String strSubstring = str.substring(wk5.n0.I(str, str2, 0, false, 6, null) + str2.length());
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                if (wk5.n0.y(strSubstring, " ", false)) {
                    String strSubstring2 = strSubstring.substring(0, wk5.n0.I(strSubstring, " ", 0, false, 6, null));
                    kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                    return strSubstring2;
                }
            }
        } catch (Throwable unused) {
        }
        throw new IllegalArgumentException();
    }

    public final boolean b() {
        if (!((Boolean) f345429e.getValue()).booleanValue()) {
            return false;
        }
        try {
            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("audio");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            return ((AudioManager) systemService).isMusicActive();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.battery.AudioPower", "isMusicActive err: " + e16.getMessage(), null);
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        oh5.g gVar = f345430f;
        Iterator it = ((List) gVar.getValue()).iterator();
        while (true) {
            String string = null;
            if (!it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.battery.AudioPower", "onPlaybackConfigChanged: " + ((List) gVar.getValue()).size() + ", isAudioActive=" + b() + ", playerIds=" + ph5.n0.e0(arrayList, ",", null, null, 0, null, null, 62, null) + ", playerStates=" + ph5.n0.e0(arrayList2, ",", null, null, 0, null, null, 62, null), null);
                ((List) gVar.getValue()).clear();
                return;
            }
            AudioPlaybackConfiguration audioPlaybackConfiguration = (AudioPlaybackConfiguration) it.next();
            y yVar = f345428d;
            try {
                try {
                    Field declaredField = audioPlaybackConfiguration.getClass().getDeclaredField("mPlayerIId");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(audioPlaybackConfiguration);
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Int");
                    iIntValue = ((Integer) obj).intValue();
                } catch (Throwable unused) {
                    iIntValue = -1;
                }
            } catch (Throwable unused2) {
                String string2 = audioPlaybackConfiguration.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                iIntValue = ((Number) yVar.a(string2, "piid:")).intValue();
            }
            arrayList.add(Integer.valueOf(iIntValue));
            try {
                try {
                    Field declaredField2 = audioPlaybackConfiguration.getClass().getDeclaredField("mPlayerState");
                    declaredField2.setAccessible(true);
                    Object obj2 = declaredField2.get(audioPlaybackConfiguration);
                    if (obj2 != null) {
                        string = obj2.toString();
                    }
                } catch (Throwable unused3) {
                }
            } catch (Throwable unused4) {
                String string3 = audioPlaybackConfiguration.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                string = (String) yVar.a(string3, "state:");
            }
            arrayList2.add(string);
        }
    }
}
