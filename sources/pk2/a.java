package pk2;

import com.tencent.mm.protobuf.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f327983a;

    /* renamed from: b, reason: collision with root package name */
    public String f327984b;

    /* renamed from: c, reason: collision with root package name */
    public final List f327985c;

    /* renamed from: d, reason: collision with root package name */
    public int f327986d;

    /* renamed from: e, reason: collision with root package name */
    public g f327987e;

    /* renamed from: f, reason: collision with root package name */
    public int f327988f;

    public a(int i16, String tabTitle, List feedList, int i17, g gVar, int i18, int i19, i iVar) {
        tabTitle = (i19 & 2) != 0 ? "" : tabTitle;
        feedList = (i19 & 4) != 0 ? new ArrayList() : feedList;
        i17 = (i19 & 8) != 0 ? 0 : i17;
        gVar = (i19 & 16) != 0 ? null : gVar;
        i18 = (i19 & 32) != 0 ? 0 : i18;
        o.g(tabTitle, "tabTitle");
        o.g(feedList, "feedList");
        this.f327983a = i16;
        this.f327984b = tabTitle;
        this.f327985c = feedList;
        this.f327986d = i17;
        this.f327987e = gVar;
        this.f327988f = i18;
    }

    public String toString() {
        return "(tabId=" + this.f327983a + ", tabTitle=" + this.f327984b + ", feedSize=" + this.f327985c.size() + ')';
    }
}
