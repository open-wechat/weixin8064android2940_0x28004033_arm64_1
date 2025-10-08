package com.tencent.mm.plugin.music.player.base;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.AudioPlayerConfigure;
import com.tencent.qqmusic.mediaplayer.NativeLibs;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static j f141835a = new AudioPlayerUtils$DefaultMusicLoadLibrary(null);

    /* renamed from: b, reason: collision with root package name */
    public static boolean f141836b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f141837c = false;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f141838d = new HashSet(Arrays.asList(NativeLibs.nlog.getName(), NativeLibs.audioCommon.getName()));

    public static synchronized boolean a() {
        if (f141836b) {
            return true;
        }
        j jVar = f141835a;
        if (jVar == null) {
            return false;
        }
        NativeLibs nativeLibs = NativeLibs.nlog;
        jVar.load(nativeLibs.getName());
        f141835a.load(NativeLibs.audioCommon.getName());
        if (!f141835a.checkLoaded(nativeLibs.getName())) {
            m2.j("MicroMsg.Audio.AudioPlayerUtils", "enableNativeLog fail", null);
            return false;
        }
        try {
            f141836b = AudioPlayerConfigure.enableNativeLog(null);
        } catch (Throwable th6) {
            m2.n("MicroMsg.Audio.AudioPlayerUtils", th6, "checkNLogLoad", new Object[0]);
            if (!eo.h.a(20)) {
                throw th6;
            }
            f141836b = AudioPlayerConfigure.enableNativeLog(null);
        }
        if (f141836b) {
            m2.j("MicroMsg.Audio.AudioPlayerUtils", "enableNativeLog success", null);
        }
        return f141836b;
    }

    public static void b() {
        m2.j("MicroMsg.Audio.AudioPlayerUtils", "configQQMusicSdkConfig", null);
        AudioPlayerConfigure.setLog(new a());
        AudioPlayerConfigure.setSoLibraryLoader(new b());
        if (f141836b || f141837c) {
            return;
        }
        f141837c = true;
        ot4.d.b(new c(), "audio load NLog");
    }
}
