package xq0;

import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ n[] f426569d;

    static {
        n[] nVarArr = {new n("kFinderAiTaskRetCodeNormal", 0, 0), new n("kFinderAiTaskRetCodeCancel", 1, CodecError.DEQUEUEINPUTBUFFER_ILLEGAL), new n("kFinderAiTaskRetCodeBan", 2, 40001), new n("kFinderAiTaskRetCodeFailed", 3, CodecError.DEQUEUEINPUTBUFFER_ALWAYS_RETURN_TRY_AGAIN), new n("kFinderAiTaskRetCodeTimeout", 4, 40003), new n("kFinderAiTaskRetCodeSpam", 5, 40004), new n("kFinderAiTaskRetCodeNoFace", 6, 40005)};
        f426569d = nVarArr;
        wh5.b.a(nVarArr);
    }

    public n(String str, int i16, int i17) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f426569d.clone();
    }
}
