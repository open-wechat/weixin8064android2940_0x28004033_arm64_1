package jc2;

import com.tencent.mm.plugin.finder.live.multistream.panel.preview.MultiStreamPreviewView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f279099a;

    /* renamed from: b, reason: collision with root package name */
    public final MultiStreamPreviewView f279100b;

    /* renamed from: c, reason: collision with root package name */
    public final c75.c f279101c;

    public d(int i16, MultiStreamPreviewView view, c75.c data) {
        o.g(view, "view");
        o.g(data, "data");
        this.f279099a = i16;
        this.f279100b = view;
        this.f279101c = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f279099a == dVar.f279099a && o.b(this.f279100b, dVar.f279100b) && o.b(this.f279101c, dVar.f279101c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f279099a) * 31) + this.f279100b.hashCode()) * 31) + this.f279101c.hashCode();
    }

    public String toString() {
        return "LivePreviewData(pos=" + this.f279099a + ", view=" + this.f279100b + ", data=" + this.f279101c + ')';
    }
}
