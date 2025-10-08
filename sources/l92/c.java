package l92;

import android.graphics.Rect;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f296817a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f296818b;

    /* renamed from: c, reason: collision with root package name */
    public int f296819c;

    /* renamed from: d, reason: collision with root package name */
    public final int f296820d;

    /* renamed from: e, reason: collision with root package name */
    public final int f296821e;

    /* renamed from: f, reason: collision with root package name */
    public final int f296822f;

    /* renamed from: g, reason: collision with root package name */
    public final float f296823g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f296824h;

    public c(LinkedList dataList, Rect viewRect, int i16, int i17, int i18, int i19, float f16, LinkedList holeDataList) {
        o.g(dataList, "dataList");
        o.g(viewRect, "viewRect");
        o.g(holeDataList, "holeDataList");
        this.f296817a = dataList;
        this.f296818b = viewRect;
        this.f296819c = i16;
        this.f296820d = i17;
        this.f296821e = i18;
        this.f296822f = i19;
        this.f296823g = f16;
        this.f296824h = holeDataList;
    }

    public final c a() {
        LinkedList linkedList = this.f296817a;
        o.g(linkedList, "<this>");
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList2.add(((a) it.next()).a());
        }
        return new c(linkedList2, this.f296818b, this.f296819c, this.f296820d, this.f296821e, this.f296822f, this.f296823g, this.f296824h);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f296817a, cVar.f296817a) && o.b(this.f296818b, cVar.f296818b) && this.f296819c == cVar.f296819c && this.f296820d == cVar.f296820d && this.f296821e == cVar.f296821e && this.f296822f == cVar.f296822f && Float.compare(this.f296823g, cVar.f296823g) == 0 && o.b(this.f296824h, cVar.f296824h);
    }

    public int hashCode() {
        return (((((((((((((this.f296817a.hashCode() * 31) + this.f296818b.hashCode()) * 31) + Integer.hashCode(this.f296819c)) * 31) + Integer.hashCode(this.f296820d)) * 31) + Integer.hashCode(this.f296821e)) * 31) + Integer.hashCode(this.f296822f)) * 31) + Float.hashCode(this.f296823g)) * 31) + this.f296824h.hashCode();
    }

    public String toString() {
        return "FinderLiveMicNotifyEvent(dataList=" + this.f296817a + ", viewRect=" + this.f296818b + ", mode=" + this.f296819c + ", liveMode=" + this.f296820d + ", liveSubMode=" + this.f296821e + ", voiceMode=" + this.f296822f + ", anchorVideoRate=" + this.f296823g + ", holeDataList=" + this.f296824h + ')';
    }
}
