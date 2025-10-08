package t24;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public abstract class k {
    public static void a(String str, int i16, int i17, int i18, int i19) {
        m2.j("MicroMsg.VoiceTransformTextReporter", "reportTransformTextResult voiceId: %s, wordCount: %d, waitTime: %d, animationTime: %d, result: %d", str, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19));
        g0.INSTANCE.c(14220, 0, 0, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i17 + i18), Integer.valueOf(i19), str);
    }
}
