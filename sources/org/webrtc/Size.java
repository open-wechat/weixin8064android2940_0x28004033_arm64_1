package org.webrtc;

/* loaded from: classes13.dex */
public class Size {
    public int height;
    public int width;

    public Size(int i16, int i17) {
        this.width = i16;
        this.height = i17;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.width == size.width && this.height == size.height;
    }

    public int hashCode() {
        return (this.width * 65537) + 1 + this.height;
    }

    public String toString() {
        return this.width + "x" + this.height;
    }
}
