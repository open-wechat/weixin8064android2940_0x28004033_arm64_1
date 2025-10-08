package com.tme.karaoke.lib_singscore;

import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u00c6\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\""}, d2 = {"Lcom/tme/karaoke/lib_singscore/ScoreResult;", "Ljava/io/Serializable;", "sentenceIndex", "", "pYinScoreResult", "Lcom/tme/karaoke/lib_singscore/MIDIScoreResult;", "acfScoreResult", "multiScoreResult", "Lcom/tme/karaoke/lib_singscore/MultiScoreResult;", "newScores", "", "(ILcom/tme/karaoke/lib_singscore/MIDIScoreResult;Lcom/tme/karaoke/lib_singscore/MIDIScoreResult;Lcom/tme/karaoke/lib_singscore/MultiScoreResult;[B)V", "getAcfScoreResult", "()Lcom/tme/karaoke/lib_singscore/MIDIScoreResult;", "getMultiScoreResult", "()Lcom/tme/karaoke/lib_singscore/MultiScoreResult;", "getNewScores", "()[B", "getPYinScoreResult", "getSentenceIndex", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "", "lib_singscore_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class ScoreResult implements Serializable {
    private final MIDIScoreResult acfScoreResult;
    private final MultiScoreResult multiScoreResult;
    private final byte[] newScores;
    private final MIDIScoreResult pYinScoreResult;
    private final int sentenceIndex;

    public ScoreResult(int i16, MIDIScoreResult mIDIScoreResult, MIDIScoreResult mIDIScoreResult2, MultiScoreResult multiScoreResult, byte[] bArr) {
        this.sentenceIndex = i16;
        this.pYinScoreResult = mIDIScoreResult;
        this.acfScoreResult = mIDIScoreResult2;
        this.multiScoreResult = multiScoreResult;
        this.newScores = bArr;
    }

    public static /* synthetic */ ScoreResult copy$default(ScoreResult scoreResult, int i16, MIDIScoreResult mIDIScoreResult, MIDIScoreResult mIDIScoreResult2, MultiScoreResult multiScoreResult, byte[] bArr, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = scoreResult.sentenceIndex;
        }
        if ((i17 & 2) != 0) {
            mIDIScoreResult = scoreResult.pYinScoreResult;
        }
        MIDIScoreResult mIDIScoreResult3 = mIDIScoreResult;
        if ((i17 & 4) != 0) {
            mIDIScoreResult2 = scoreResult.acfScoreResult;
        }
        MIDIScoreResult mIDIScoreResult4 = mIDIScoreResult2;
        if ((i17 & 8) != 0) {
            multiScoreResult = scoreResult.multiScoreResult;
        }
        MultiScoreResult multiScoreResult2 = multiScoreResult;
        if ((i17 & 16) != 0) {
            bArr = scoreResult.newScores;
        }
        return scoreResult.copy(i16, mIDIScoreResult3, mIDIScoreResult4, multiScoreResult2, bArr);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSentenceIndex() {
        return this.sentenceIndex;
    }

    /* renamed from: component2, reason: from getter */
    public final MIDIScoreResult getPYinScoreResult() {
        return this.pYinScoreResult;
    }

    /* renamed from: component3, reason: from getter */
    public final MIDIScoreResult getAcfScoreResult() {
        return this.acfScoreResult;
    }

    /* renamed from: component4, reason: from getter */
    public final MultiScoreResult getMultiScoreResult() {
        return this.multiScoreResult;
    }

    /* renamed from: component5, reason: from getter */
    public final byte[] getNewScores() {
        return this.newScores;
    }

    public final ScoreResult copy(int sentenceIndex, MIDIScoreResult pYinScoreResult, MIDIScoreResult acfScoreResult, MultiScoreResult multiScoreResult, byte[] newScores) {
        return new ScoreResult(sentenceIndex, pYinScoreResult, acfScoreResult, multiScoreResult, newScores);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScoreResult)) {
            return false;
        }
        ScoreResult scoreResult = (ScoreResult) other;
        return this.sentenceIndex == scoreResult.sentenceIndex && o.b(this.pYinScoreResult, scoreResult.pYinScoreResult) && o.b(this.acfScoreResult, scoreResult.acfScoreResult) && o.b(this.multiScoreResult, scoreResult.multiScoreResult) && o.b(this.newScores, scoreResult.newScores);
    }

    public final MIDIScoreResult getAcfScoreResult() {
        return this.acfScoreResult;
    }

    public final MultiScoreResult getMultiScoreResult() {
        return this.multiScoreResult;
    }

    public final byte[] getNewScores() {
        return this.newScores;
    }

    public final MIDIScoreResult getPYinScoreResult() {
        return this.pYinScoreResult;
    }

    public final int getSentenceIndex() {
        return this.sentenceIndex;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.sentenceIndex) * 31;
        MIDIScoreResult mIDIScoreResult = this.pYinScoreResult;
        int iHashCode2 = (iHashCode + (mIDIScoreResult == null ? 0 : mIDIScoreResult.hashCode())) * 31;
        MIDIScoreResult mIDIScoreResult2 = this.acfScoreResult;
        int iHashCode3 = (iHashCode2 + (mIDIScoreResult2 == null ? 0 : mIDIScoreResult2.hashCode())) * 31;
        MultiScoreResult multiScoreResult = this.multiScoreResult;
        int iHashCode4 = (iHashCode3 + (multiScoreResult == null ? 0 : multiScoreResult.hashCode())) * 31;
        byte[] bArr = this.newScores;
        return iHashCode4 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        return "ScoreResult(sentenceIndex=" + this.sentenceIndex + ", pYinScoreResult=" + this.pYinScoreResult + ", acfScoreResult=" + this.acfScoreResult + ", multiScoreResult=" + this.multiScoreResult + ", newScores=" + Arrays.toString(this.newScores) + ")";
    }

    public /* synthetic */ ScoreResult(int i16, MIDIScoreResult mIDIScoreResult, MIDIScoreResult mIDIScoreResult2, MultiScoreResult multiScoreResult, byte[] bArr, int i17, i iVar) {
        this(i16, (i17 & 2) != 0 ? null : mIDIScoreResult, (i17 & 4) != 0 ? null : mIDIScoreResult2, (i17 & 8) != 0 ? null : multiScoreResult, (i17 & 16) != 0 ? null : bArr);
    }
}
