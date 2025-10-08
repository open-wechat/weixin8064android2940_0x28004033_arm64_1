package com.tme.karaoke.lib_singscore;

import com.tencent.midas.data.APMidasPluginInfo;
import di5.q;
import io.flutter.plugin.editing.SpellCheckPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import vg5.e;
import vg5.f;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0001\u0018\u0000 42\u00020\u0001:\u00015B\u0007\u00a2\u0006\u0004\b2\u00103J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 J:\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0086 \u00a2\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u000fH\u0086 \u00a2\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0001H\u0086 J\u0011\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0001H\u0086 J\u0011\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0001H\u0086 J\u0011\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0001H\u0086 J\u0011\u0010\u001e\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u001dH\u0086 J\t\u0010\u001f\u001a\u00020\bH\u0086 J\u0011\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\bH\u0086 J\u0011\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u001dH\u0086 J\t\u0010$\u001a\u00020\u0012H\u0086 J\t\u0010%\u001a\u00020\u0012H\u0086 J\"\u0010(\u001a\u00020\u00122\u0010\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010\u000fH\u0086 \u00a2\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\bH\u0086 J\u000b\u0010.\u001a\u0004\u0018\u00010-H\u0086 R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b0\u00101\u00a8\u00066"}, d2 = {"Lcom/tme/karaoke/lib_singscore/ScorerNativeBridge;", "", "Lcom/tme/karaoke/lib_singscore/ScoreInfo;", "info", "Lcom/tme/karaoke/lib_singscore/ScoreOption;", "option", "Lcom/tme/karaoke/lib_singscore/ScoreConfig;", "config", "", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "", "pcmData", "", "timeStamp", "dataLen", "", "", "pitchs", "Loh5/f0;", "processWithBuffer", "([BFI[[F)V", "Lcom/tme/karaoke/lib_singscore/NoteItem;", "getAllGrove", "()[Lcom/tme/karaoke/lib_singscore/NoteItem;", "callback", "setGroveAndHitCallback", "setScoreUpdateCallback", "setMultiScoreTmpCallback", "setMultiTotalScoreTmpCallback", "", "seek", "getStcCount", "keyShift", "setKeyShift", "reduceRatio", "setReduceRatio", "finish", "unInit", "Lcom/tme/karaoke/lib_singscore/MultiScoreResult;", "multiScoreResults", "updateMultiStcResults", "([Lcom/tme/karaoke/lib_singscore/MultiScoreResult;)V", SpellCheckPlugin.START_INDEX_KEY, SpellCheckPlugin.END_INDEX_KEY, "calculateMultiScore", "", "getValidScoreArray", "", "nativeHandle", "J", "<init>", "()V", "Companion", "vg5/e", "lib_singscore_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes14.dex */
public final class ScorerNativeBridge {
    public static final e Companion = new e(null);
    private static boolean loadRet;
    private static q log;
    private long nativeHandle;

    static {
        if (loadRet) {
            return;
        }
        loadRet = f.f381542a.a();
    }

    public static final void log(int i16, String tag, String msg) {
        Companion.getClass();
        o.g(tag, "tag");
        o.g(msg, "msg");
        q qVar = log;
        if (qVar != null) {
            qVar.invoke(Integer.valueOf(i16), tag, msg);
        }
    }

    public static final native int[] native_process(byte[] bArr, int i16);

    public static final native int native_processForTotal(byte[] bArr, int i16, int[] iArr, int i17, int i18);

    public static final void registerLog(q log2) {
        Companion.getClass();
        o.g(log2, "log");
        log = log2;
    }

    public static final void unregisterLog() {
        Companion.getClass();
        log = null;
    }

    public final native void calculateMultiScore(int i16, int i17);

    public final native void finish();

    public final native NoteItem[] getAllGrove();

    public final native int getStcCount();

    public final native boolean[] getValidScoreArray();

    public final native int init(ScoreInfo scoreInfo, ScoreOption scoreOption, ScoreConfig scoreConfig);

    public final native void processWithBuffer(byte[] pcmData, float timeStamp, int dataLen, float[][] pitchs);

    public final native void seek(double d16);

    public final native void setGroveAndHitCallback(Object obj);

    public final native void setKeyShift(int i16);

    public final native void setMultiScoreTmpCallback(Object obj);

    public final native void setMultiTotalScoreTmpCallback(Object obj);

    public final native void setReduceRatio(double d16);

    public final native void setScoreUpdateCallback(Object obj);

    public final native void unInit();

    public final native void updateMultiStcResults(MultiScoreResult[] multiScoreResults);
}
