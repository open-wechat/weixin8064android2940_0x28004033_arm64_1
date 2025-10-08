package com.tencent.qqmusic.mediaplayer.upstream;

/* loaded from: classes14.dex */
public class Chunk {
    public final int bufferSize;
    public final long size;
    public final long start;

    public Chunk(int i16, long j16, long j17) {
        this.bufferSize = i16;
        this.start = j16;
        this.size = j17;
    }

    public boolean contains(long j16) {
        if (isEndless()) {
            return j16 >= this.start;
        }
        long j17 = this.start;
        return j16 >= j17 && j16 <= j17 + this.size;
    }

    public boolean isEndless() {
        return this.size == -1;
    }

    public String toString() {
        return "Chunk{bufferSize=" + this.bufferSize + ", start=" + this.start + ", size=" + this.size + '}';
    }
}
