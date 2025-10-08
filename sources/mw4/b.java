package mw4;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public boolean f307400a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f307401b;

    /* renamed from: c, reason: collision with root package name */
    public final List f307402c;

    /* renamed from: d, reason: collision with root package name */
    public WeakReference f307403d;

    /* renamed from: e, reason: collision with root package name */
    public final List f307404e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f307405f;

    public b(boolean z16, boolean z17, List exitTransitionCoordinator, WeakReference weakReference, List animHelperViews, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        exitTransitionCoordinator = (i16 & 4) != 0 ? new ArrayList() : exitTransitionCoordinator;
        weakReference = (i16 & 8) != 0 ? null : weakReference;
        animHelperViews = (i16 & 16) != 0 ? new ArrayList() : animHelperViews;
        z18 = (i16 & 32) != 0 ? false : z18;
        o.g(exitTransitionCoordinator, "exitTransitionCoordinator");
        o.g(animHelperViews, "animHelperViews");
        this.f307400a = z16;
        this.f307401b = z17;
        this.f307402c = exitTransitionCoordinator;
        this.f307403d = weakReference;
        this.f307404e = animHelperViews;
        this.f307405f = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f307400a == bVar.f307400a && this.f307401b == bVar.f307401b && o.b(this.f307402c, bVar.f307402c) && o.b(this.f307403d, bVar.f307403d) && o.b(this.f307404e, bVar.f307404e) && this.f307405f == bVar.f307405f;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.f307400a) * 31) + Boolean.hashCode(this.f307401b)) * 31) + this.f307402c.hashCode()) * 31;
        WeakReference weakReference = this.f307403d;
        return ((((iHashCode + (weakReference == null ? 0 : weakReference.hashCode())) * 31) + this.f307404e.hashCode()) * 31) + Boolean.hashCode(this.f307405f);
    }

    public String toString() {
        return "ActivityTransitionState(hasSetObserver=" + this.f307400a + ", isCreateByTransition=" + this.f307401b + ", exitTransitionCoordinator=" + this.f307402c + ", exitSharedElementCallback=" + this.f307403d + ", animHelperViews=" + this.f307404e + ", hasEndTransition=" + this.f307405f + ')';
    }
}
