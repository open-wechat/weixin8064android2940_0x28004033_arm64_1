package com.eclipsesource.mmv8.snapshot;

import java.util.Objects;

/* loaded from: classes6.dex */
public final class SnapshotScriptInfo {
    public static final int INVALID_FD = -1;
    public final String content;

    /* renamed from: fd, reason: collision with root package name */
    public final int f25626fd;
    public long length;
    public final String name;
    public final long startOffset;

    public SnapshotScriptInfo(String str, int i16, long j16, long j17) {
        if (Utils.isNullOrEmpty(str)) {
            throw new IllegalArgumentException("name is empty");
        }
        if (Utils.isInvalidFd(i16)) {
            throw new IllegalArgumentException("fd is illegal");
        }
        this.name = str;
        this.f25626fd = i16;
        this.startOffset = j16;
        this.length = j17;
        this.content = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SnapshotScriptInfo.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.name, ((SnapshotScriptInfo) obj).name);
    }

    public int hashCode() {
        return Objects.hash(this.name);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("SnapshotScriptInfo{name='");
        sb6.append(this.name);
        sb6.append("', fd=");
        sb6.append(this.f25626fd);
        sb6.append(", startOffset=");
        sb6.append(this.startOffset);
        sb6.append(", length=");
        sb6.append(this.length);
        sb6.append(", content='");
        String str = this.content;
        sb6.append(str != null ? str.substring(0, Math.min(str.length(), 1024)) : null);
        sb6.append("'}");
        return sb6.toString();
    }

    public SnapshotScriptInfo(String str, String str2) {
        if (!Utils.isNullOrEmpty(str)) {
            if (!Utils.isNullOrEmpty(str2)) {
                this.name = str;
                this.f25626fd = -1;
                this.startOffset = 0L;
                this.length = 0L;
                this.content = str2;
                return;
            }
            throw new IllegalArgumentException("content is empty");
        }
        throw new IllegalArgumentException("name is empty");
    }
}
