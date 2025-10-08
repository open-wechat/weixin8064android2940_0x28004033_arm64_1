package com.tencent.pigeon.ting;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B-\u0012\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0013\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u00c6\u0003J1\u0010\f\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003J\t\u0010\u0013\u001a\u00020\u0004H\u00d6\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/pigeon/ting/VoiceRecognitionResult;", "", "texts", "", "", "voiceIdSet", "(Ljava/util/List;Ljava/util/List;)V", "getTexts", "()Ljava/util/List;", "getVoiceIdSet", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class VoiceRecognitionResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<String> texts;
    private final List<String> voiceIdSet;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/VoiceRecognitionResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/VoiceRecognitionResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final VoiceRecognitionResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new VoiceRecognitionResult((List) list.get(0), (List) list.get(1));
        }
    }

    public VoiceRecognitionResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoiceRecognitionResult copy$default(VoiceRecognitionResult voiceRecognitionResult, List list, List list2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            list = voiceRecognitionResult.texts;
        }
        if ((i16 & 2) != 0) {
            list2 = voiceRecognitionResult.voiceIdSet;
        }
        return voiceRecognitionResult.copy(list, list2);
    }

    public final List<String> component1() {
        return this.texts;
    }

    public final List<String> component2() {
        return this.voiceIdSet;
    }

    public final VoiceRecognitionResult copy(List<String> texts, List<String> voiceIdSet) {
        return new VoiceRecognitionResult(texts, voiceIdSet);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceRecognitionResult)) {
            return false;
        }
        VoiceRecognitionResult voiceRecognitionResult = (VoiceRecognitionResult) other;
        return o.b(this.texts, voiceRecognitionResult.texts) && o.b(this.voiceIdSet, voiceRecognitionResult.voiceIdSet);
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public final List<String> getVoiceIdSet() {
        return this.voiceIdSet;
    }

    public int hashCode() {
        List<String> list = this.texts;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.voiceIdSet;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.texts, this.voiceIdSet);
    }

    public String toString() {
        return "VoiceRecognitionResult(texts=" + this.texts + ", voiceIdSet=" + this.voiceIdSet + ')';
    }

    public VoiceRecognitionResult(List<String> list, List<String> list2) {
        this.texts = list;
        this.voiceIdSet = list2;
    }

    public /* synthetic */ VoiceRecognitionResult(List list, List list2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : list, (i16 & 2) != 0 ? null : list2);
    }
}
